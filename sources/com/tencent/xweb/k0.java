package com.tencent.xweb;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.app.k4;
import com.tencent.mm.plugin.webview.model.c5;
import com.tencent.mm.plugin.webview.model.d5;
import com.tencent.mm.plugin.webview.model.e5;
import com.tencent.xweb.remotedebug.XWebRemoteDebugService;
import gg5.w3;
import gg5.x3;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class k0 implements ValueCallback {
    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Object objValueOf;
        Object objF;
        if (!(obj instanceof Object[])) {
            w3.g("RuntimeToSdkChannel", "RuntimeToSdkChannel, invalid args");
            return;
        }
        Object[] objArr = (Object[]) obj;
        if (objArr.length < 3) {
            w3.g("RuntimeToSdkChannel", "RuntimeToSdkChannel, invalid args length");
            return;
        }
        boolean z16 = false;
        Object obj2 = objArr[0];
        if (!(obj2 instanceof String)) {
            w3.g("RuntimeToSdkChannel", "RuntimeToSdkChannel, invalid args[0]");
            return;
        }
        String str = (String) obj2;
        Object obj3 = objArr[1];
        if ("GET_CONFIG_CMD".equals(str)) {
            objF = "";
            if (obj3 instanceof String[]) {
                String[] strArr = (String[]) obj3;
                if (strArr.length < 2) {
                    w3.g("RuntimeToSdkChannel", "handleGetConfigCmd, invalid args length");
                } else {
                    objF = TextUtils.isEmpty(strArr[1]) ? b.m().f(strArr[0]) : b.m().g(strArr[0], strArr[1]);
                }
            } else {
                w3.g("RuntimeToSdkChannel", "handleGetConfigCmd, invalid args");
            }
        } else if ("GET_CONFIG_CMD_EXTEND".equals(str)) {
            objF = "";
            if (obj3 instanceof String[]) {
                String[] strArr2 = (String[]) obj3;
                if (strArr2.length < 2) {
                    w3.g("RuntimeToSdkChannel", "handleGetConfigCmdExtend, invalid args length");
                } else {
                    objValueOf = TextUtils.isEmpty(strArr2[1]) ? c.z().f(strArr2[0]) : c.z().g(strArr2[0], strArr2[1]);
                    objF = objValueOf;
                }
            } else {
                w3.g("RuntimeToSdkChannel", "handleGetConfigCmdExtend, invalid args");
            }
        } else {
            Object objInvoke = null;
            if ("INVOKE_INSTANCE_METHOD".equals(str)) {
                if (obj3 instanceof Object[]) {
                    Object[] objArr2 = (Object[]) obj3;
                    if (objArr2 == null || objArr2.length < 2) {
                        w3.g("RuntimeToSdkChannel", "handleInvokeMethod, invalid args length");
                    } else {
                        Object objNewInstance = objArr2[0];
                        if (!(objNewInstance instanceof Object)) {
                            w3.g("RuntimeToSdkChannel", "handleInvokeMethod, invalid args[0]");
                        } else if (objArr2[1] instanceof String) {
                            if (objNewInstance instanceof String) {
                                String str2 = (String) objNewInstance;
                                if (TextUtils.isEmpty(str2)) {
                                    objNewInstance = null;
                                } else {
                                    try {
                                        objNewInstance = Class.forName(str2).newInstance();
                                    } catch (Throwable th6) {
                                        w3.d("ReflectionUtils", "instanceFromName, error", th6);
                                    }
                                }
                            }
                            if (objNewInstance == null) {
                                w3.g("RuntimeToSdkChannel", "handleInvokeMethod, instance is null");
                            } else {
                                String str3 = (String) objArr2[1];
                                if (2 != objArr2.length && 4 == objArr2.length) {
                                    Object obj4 = objArr2[2];
                                    if (obj4 instanceof Class[]) {
                                        Object obj5 = objArr2[3];
                                        objValueOf = !(obj5 instanceof Object[]) ? gg5.k0.b(objNewInstance, str3) : gg5.k0.c(objNewInstance, str3, (Class[]) obj4, (Object[]) obj5);
                                    } else {
                                        objValueOf = gg5.k0.b(objNewInstance, str3);
                                    }
                                } else {
                                    objValueOf = gg5.k0.b(objNewInstance, str3);
                                }
                                objF = objValueOf;
                            }
                        } else {
                            w3.g("RuntimeToSdkChannel", "handleInvokeMethod, invalid args[1]");
                        }
                    }
                } else {
                    w3.g("RuntimeToSdkChannel", "handleInvokeMethod, invalid args");
                }
                objF = objInvoke;
            } else if ("INVOKE_STATIC_METHOD".equals(str)) {
                if (obj3 instanceof Object[]) {
                    Object[] objArr3 = (Object[]) obj3;
                    if (objArr3 == null || objArr3.length < 2) {
                        w3.g("RuntimeToSdkChannel", "handleStaticMethod, invalid args length");
                    } else {
                        Object obj6 = objArr3[0];
                        if (obj6 instanceof String) {
                            Object obj7 = objArr3[1];
                            if (obj7 instanceof String) {
                                String str4 = (String) obj6;
                                String str5 = (String) obj7;
                                if (2 == objArr3.length) {
                                    objValueOf = gg5.k0.d(str4, str5);
                                } else if (4 == objArr3.length) {
                                    Object obj8 = objArr3[2];
                                    if (obj8 instanceof Class[]) {
                                        Object obj9 = objArr3[3];
                                        if (obj9 instanceof Object[]) {
                                            Object[] objArr4 = (Object[]) obj9;
                                            try {
                                                Method method = Class.forName(str4).getMethod(str5, (Class[]) obj8);
                                                method.setAccessible(true);
                                                objInvoke = method.invoke(null, objArr4);
                                            } catch (Throwable th7) {
                                                w3.d("ReflectionUtils", "invokeStatic, error", th7);
                                            }
                                        } else {
                                            objValueOf = gg5.k0.d(str4, str5);
                                        }
                                    } else {
                                        objValueOf = gg5.k0.d(str4, str5);
                                    }
                                } else {
                                    objValueOf = gg5.k0.b(str4, str5);
                                }
                                objF = objValueOf;
                            } else {
                                w3.g("RuntimeToSdkChannel", "handleStaticMethod, invalid args[1]");
                            }
                        } else {
                            w3.g("RuntimeToSdkChannel", "handleStaticMethod, invalid args[0]");
                        }
                    }
                } else {
                    w3.g("RuntimeToSdkChannel", "handleStaticMethod, invalid args");
                }
                objF = objInvoke;
            } else {
                if ("KEY_XPROFILE_RESULT_FORWARD_TO_SDK".equals(str) || "KEY_XPROFILE_TRACING_FRAME_COST_RESULT".equals(str)) {
                    s2 s2Var = r2.f204530a;
                    s2Var.getClass();
                    if (obj3 instanceof Object[]) {
                        Object[] objArr5 = (Object[]) obj3;
                        Object obj10 = objArr5[0];
                        if ((obj10 instanceof String) && objArr5.length >= 2) {
                            s.e.a(((ConcurrentHashMap) s2Var.f204533b).get((String) obj10));
                        }
                    }
                } else if ("KEY_CREATE_JAVA_CRASH_DUMP_FILE".equals(str)) {
                    if (obj3 instanceof String) {
                        String str6 = (String) obj3;
                        if (!TextUtils.isEmpty(str6) && bg5.l0.f15789a != null) {
                            w3.f("RuntimeToSdkChannel", "handleCreateJavaCrashDumpFile, serviceName:" + str6);
                            if (str6.contains("SandboxedProcessService")) {
                                ((com.tencent.mm.legacy.app.x0) bg5.l0.f15789a).getClass();
                                objValueOf = k4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.app.z.f51272c, "xweb_sandbox_crash");
                            } else if (str6.contains("PrivilegedProcessService")) {
                                ((com.tencent.mm.legacy.app.x0) bg5.l0.f15789a).getClass();
                                objValueOf = k4.c(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.app.z.f51272c, "xweb_gpu_crash");
                            }
                            objF = objValueOf;
                        }
                    } else {
                        w3.g("RuntimeToSdkChannel", "handleCreateJavaCrashDumpFile, invalid args");
                    }
                } else if ("KEY_CREATE_NATIVE_CRASH_DUMP_FILE".equals(str)) {
                    if (obj3 instanceof String) {
                        String str7 = (String) obj3;
                        if (!TextUtils.isEmpty(str7) && bg5.l0.f15789a != null) {
                            w3.f("RuntimeToSdkChannel", "handleCreateNativeCrashDumpFile, serviceName:" + str7);
                            if (str7.contains("SandboxedProcessService")) {
                                ((com.tencent.mm.legacy.app.x0) bg5.l0.f15789a).getClass();
                                objValueOf = k4.d(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.app.z.f51272c, "xweb_sandbox_crash");
                            } else if (str7.contains("PrivilegedProcessService")) {
                                ((com.tencent.mm.legacy.app.x0) bg5.l0.f15789a).getClass();
                                objValueOf = k4.d(com.tencent.mm.sdk.platformtools.a3.f181960a, com.tencent.mm.app.z.f51272c, "xweb_gpu_crash");
                            }
                            objF = objValueOf;
                        }
                    } else {
                        w3.g("RuntimeToSdkChannel", "handleCreateNativeCrashDumpFile, invalid args");
                    }
                } else if ("KEY_X_MEMORY_DUMP".equals(str)) {
                    if (obj3 instanceof Bundle) {
                        Bundle bundle = (Bundle) obj3;
                        if (!bundle.containsKey("json") || !bundle.containsKey("map")) {
                            w3.g("RuntimeToSdkChannel", "handleMemoryDump, invalid args, Bundle not containsKey");
                        }
                    } else {
                        w3.g("RuntimeToSdkChannel", "handleMemoryDump, invalid args");
                    }
                } else if ("KEY_REPORT_REQUEST_IP".equals(str)) {
                    if (obj3 instanceof Bundle) {
                        Bundle bundle2 = (Bundle) obj3;
                        u2 u2Var = w2.f204608a;
                        if (u2Var != null) {
                            e5 e5Var = ((d5) u2Var).f172803a;
                            kotlin.jvm.internal.o.d(bundle2);
                            e5Var.getClass();
                            ((rd5.t0) rd5.t0.f344539d).h(new c5(bundle2, e5Var), "WebViewReportIp");
                        }
                    } else {
                        w3.g("RuntimeToSdkChannel", "handleReportRequestIP, invalid args");
                    }
                } else if ("KEY_INCREASE_CHILD_PROCESS_CRASH_COUNT".equals(str)) {
                    t1.h();
                } else if ("KEY_DECREASE_CHILD_PROCESS_CRASH_COUNT".equals(str)) {
                    synchronized (t1.class) {
                        SharedPreferences sharedPreferencesD = x3.d();
                        if (sharedPreferencesD != null) {
                            int iMax = Math.max(sharedPreferencesD.getInt(t1.e(), 0) - 1, 0);
                            w3.f("XWebChildProcessMonitor", "decreaseCrashCount, new crash count:" + iMax);
                            sharedPreferencesD.edit().putInt(t1.e(), iMax).apply();
                        }
                    }
                } else if ("KEY_MULTI_PROCESS_DOWNGRADE_SYS".equals(str)) {
                    if (obj3 instanceof String) {
                        t1.m(true, (String) obj3);
                    } else {
                        t1.m(true, null);
                    }
                } else if ("KEY_MULTI_PROCESS_DOWNGRADE_CRASH".equals(str)) {
                    if (obj3 instanceof String) {
                        t1.j((String) obj3);
                    } else {
                        t1.j(null);
                    }
                } else if ("KEY_GET_LOCATION_START".equals(str)) {
                    if (obj3 instanceof Boolean) {
                        ((Boolean) obj3).booleanValue();
                        ag5.a aVar = ag5.b.a().f3207a;
                        if (aVar != null) {
                            com.tencent.mm.xwebutil.q0 q0Var = (com.tencent.mm.xwebutil.q0) aVar;
                            if (!q0Var.f201493a) {
                                ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a).e(q0Var.f201494b, com.tencent.mm.sdk.platformtools.a3.f181960a, 0, Looper.getMainLooper());
                                q0Var.f201493a = true;
                            }
                            z16 = true;
                        }
                        objValueOf = Boolean.valueOf(z16);
                        objF = objValueOf;
                    }
                } else if ("KEY_GET_LOCATION_STOP".equals(str)) {
                    ag5.a aVar2 = ag5.b.a().f3207a;
                    if (aVar2 != null) {
                        com.tencent.mm.xwebutil.q0 q0Var2 = (com.tencent.mm.xwebutil.q0) aVar2;
                        ru0.u uVarA = ru0.u.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                        ru0.s sVar = q0Var2.f201494b;
                        uVarA.getClass();
                        uVarA.f349638a.post(new ru0.x(uVarA, sVar));
                        q0Var2.f201493a = false;
                    }
                } else if ("KEY_START_REMOTE_DEBUG".equals(str)) {
                    w3.f("RuntimeToSdkChannel", "handleStartRemoteDebug, process:" + XWalkEnvironment.getProcessName());
                    if (obj3 instanceof String) {
                        String str8 = (String) obj3;
                        if (gg5.b1.c()) {
                            u0 u0Var = t0.f204586a;
                            u0Var.m(str8);
                            u0Var.l(true);
                            XWalkEnvironment.f321769c.startService(new Intent(XWalkEnvironment.f321769c, (Class<?>) XWebRemoteDebugService.class));
                            boolean z17 = cg5.e.f23716a;
                            Intent intent = new Intent();
                            intent.setAction("com.tencent.xweb.remotedebug");
                            intent.putExtra("extra_action", 1);
                            intent.putExtra(ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, str8);
                            intent.putExtra("package_name", XWalkEnvironment.l());
                            intent.setPackage(XWalkEnvironment.l());
                            w3.f("XWebRemoteDebugBroadcastManager", "broadcastRemoteDebugStarted");
                            XWalkEnvironment.f321769c.sendBroadcast(intent);
                        }
                    } else {
                        w3.g("RuntimeToSdkChannel", "handleStartRemoteDebug, not support args");
                    }
                } else if ("KEY_STOP_REMOTE_DEBUG".equals(str)) {
                    w3.f("RuntimeToSdkChannel", "handleStopRemoteDebug, process:" + XWalkEnvironment.getProcessName());
                    if (gg5.b1.c()) {
                        u0 u0Var2 = t0.f204586a;
                        u0Var2.m(null);
                        u0Var2.l(false);
                        XWalkEnvironment.f321769c.stopService(new Intent(XWalkEnvironment.f321769c, (Class<?>) XWebRemoteDebugService.class));
                        boolean z18 = cg5.e.f23716a;
                        Intent intent2 = new Intent();
                        intent2.setAction("com.tencent.xweb.remotedebug");
                        intent2.putExtra("extra_action", 2);
                        intent2.putExtra("package_name", XWalkEnvironment.l());
                        intent2.setPackage(XWalkEnvironment.l());
                        w3.f("XWebRemoteDebugBroadcastManager", "broadcastRemoteDebugStopped");
                        XWalkEnvironment.f321769c.sendBroadcast(intent2);
                    }
                }
                objF = objInvoke;
            }
        }
        objArr[2] = objF;
    }
}
