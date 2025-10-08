package dz0;

import android.os.Process;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes11.dex */
public final class ga implements MethodChannel.MethodCallHandler {

    /* renamed from: d */
    public final /* synthetic */ ha f217199d;

    public ga(ha haVar) {
        this.f217199d = haVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        boolean z16;
        kotlin.jvm.internal.o.g(methodCall, "methodCall");
        kotlin.jvm.internal.o.g(result, "result");
        ha haVar = this.f217199d;
        haVar.getClass();
        if (kotlin.jvm.internal.o.b(methodCall.method, "crash_report")) {
            try {
                Map map = (Map) methodCall.argument("crashInfo");
                if (map != null) {
                    Object obj = map.get("killSelf");
                    Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                    boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                    Object obj2 = map.get("error");
                    String str = obj2 instanceof String ? (String) obj2 : null;
                    String str2 = (String) map.get("stackTrace");
                    String str3 = (String) map.get("pageName");
                    if (str3 == null || str3.length() == 0) {
                        str3 = haVar.f217210e;
                    }
                    String str4 = str3;
                    String str5 = (String) map.get("widgetInformation");
                    String str6 = (String) map.get("lastBuildWidget");
                    String str7 = (String) map.get("lastSetStateStack");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterFoundationCrashPlugin", "handleMethodCall: FlutterCrash error:" + str + ", killSelf:" + zBooleanValue + ", stack:" + str2, null);
                    fa faVar = ha.f217208g;
                    if (zBooleanValue) {
                        faVar.b(zBooleanValue, str, str2, str4, haVar.f217211f, str5, str6, str7);
                    } else {
                        faVar.c(zBooleanValue, str, str2, str4, haVar.f217211f, str5, str6, str7);
                    }
                    if (zBooleanValue) {
                        z16 = zBooleanValue;
                        haVar.a(map, zBooleanValue, str, str2, str4);
                    } else {
                        z16 = zBooleanValue;
                    }
                    com.tencent.mm.sdk.platformtools.m2.c();
                    String str8 = com.tencent.mm.sdk.platformtools.z.f182616a;
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.a();
                        int iMyPid = Process.myPid();
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(iMyPid));
                        Object obj3 = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj3, arrayList.toArray(), "com/tencent/mm/plugin/FlutterFoundationCrashPlugin", "handleMethodCall", "(Lio/flutter/plugin/common/MethodCall;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                        Process.killProcess(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(obj3, "com/tencent/mm/plugin/FlutterFoundationCrashPlugin", "handleMethodCall", "(Lio/flutter/plugin/common/MethodCall;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(0);
                        Object obj4 = new Object();
                        Collections.reverse(arrayList2);
                        ie0.a.d(obj4, arrayList2.toArray(), "com/tencent/mm/plugin/FlutterFoundationCrashPlugin", "handleMethodCall", "(Lio/flutter/plugin/common/MethodCall;)V", "java/lang/System_EXEC_", "exit", "(I)V");
                        System.exit(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(obj4, "com/tencent/mm/plugin/FlutterFoundationCrashPlugin", "handleMethodCall", "(Lio/flutter/plugin/common/MethodCall;)V", "java/lang/System_EXEC_", "exit", "(I)V");
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FlutterFoundationCrashPlugin", e16, "handle crash_report error:" + e16.getMessage(), new Object[0]);
            }
        }
        result.success(Boolean.TRUE);
    }
}
