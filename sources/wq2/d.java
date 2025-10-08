package wq2;

import android.os.Process;
import bv4.n0;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import i40.g0;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.o;
import qq2.h;

/* loaded from: classes11.dex */
public class d implements FlutterPlugin, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public MethodChannel f394297d;

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        m2.j("MicroMsg.Flutter.FlutterCrashReportPlugin", "onAttachedToEngine FlutterCrashReportPlugin CHANNEL%s", "com.tencent.mm.flutter.crashreport");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.getBinaryMessenger(), "com.tencent.mm.flutter.crashreport");
        this.f394297d = methodChannel;
        methodChannel.setMethodCallHandler(this);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        this.f394297d.setMethodCallHandler(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Object obj;
        r4 r4VarG;
        String string;
        Object obj2;
        String str = methodCall.method;
        str.getClass();
        if (str.equals("crash_report")) {
            Map map = (Map) methodCall.argument("crashInfo");
            String str2 = (String) methodCall.argument("sessionId");
            boolean zBooleanValue = ((Boolean) methodCall.argument("killSelf")).booleanValue();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\n#deviceParameters=" + map.get("deviceParameters"));
            stringBuffer.append("\n#customParameters=" + map.get("customParameters"));
            stringBuffer.append("\n#applicationParameters=" + map.get("applicationParameters"));
            stringBuffer.append("\n#dateTime=" + map.get("dateTime"));
            stringBuffer.append("\n#context=" + map.get("context"));
            stringBuffer.append("\n#library=" + map.get("library"));
            ((i) ((g0) n0.c(g0.class))).getClass();
            stringBuffer.append("\n".concat(sc.d.f354658b.a().b()));
            stringBuffer.append("\n" + h.a());
            Map map2 = (Map) map.get("customParameters");
            o.d(map2);
            if (!map2.containsKey("WxaLiteApp") || (string = (r4VarG = r4.G()).getString("wxa_lite_app_game_center_version", "")) == null) {
                obj = "error";
            } else {
                if (zBooleanValue) {
                    int i16 = r4VarG.getInt("count_".concat(string), 0);
                    obj2 = "error";
                    long j16 = r4VarG.getLong("time_".concat(string), 0L);
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis - j16 > 3600000) {
                        r4VarG.putInt("count_".concat(string), 1);
                    } else {
                        r4VarG.putInt("count_".concat(string), i16 + 1);
                    }
                    r4VarG.putLong("time_".concat(string), jCurrentTimeMillis);
                    m2.j("MicroMsg.WxaLiteAppCrashReportHandler", "WxaLiteApp handle crash. version:%s count%d time:%s now:%s", string, Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(jCurrentTimeMillis));
                } else {
                    obj2 = "error";
                    m2.j("MicroMsg.WxaLiteAppCrashReportHandler", "WxaLiteApp handle state error . version:%s", string);
                }
                obj = obj2;
                Object obj3 = map.get(obj);
                o.e(obj3, "null cannot be cast to non-null type kotlin.String");
                String strSubstring = (String) obj3;
                if (strSubstring.length() >= 10) {
                    strSubstring = strSubstring.substring(0, 10);
                    o.f(strSubstring, "substring(...)");
                }
                if (zBooleanValue) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 103L, 1L);
                } else {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1293L, 104L, 1L);
                }
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                Object[] objArr = new Object[3];
                objArr[0] = string;
                objArr[1] = zBooleanValue ? AppMeasurement.CRASH_ORIGIN : "bad state only";
                objArr[2] = strSubstring;
                g0Var.c(20315, objArr);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            m2.j("MicroMsg.Flutter.FlutterReportLogic", "reportFlutterActionAction %s %s", "FlutterCrash", str2);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.c(17326, Long.valueOf(jCurrentTimeMillis2), "FlutterCrash", str2);
            fVar.idkeyStat(1053L, 2, 1L, false);
            String string2 = stringBuffer.toString();
            String str3 = (String) map.get(obj);
            String str4 = (String) map.get("stackTrace");
            vs4.d dVar = vs4.c.f385907c;
            if (dVar != null) {
                dVar.a(string2, "", zBooleanValue, str3, str4);
            }
            m2.c();
            String str5 = z.f182616a;
            if (zBooleanValue) {
                m2.a();
                int iMyPid = Process.myPid();
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(iMyPid));
                Object obj4 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj4, arrayList.toArray(), "com/tencent/mm/plugin/flutter/model/FlutterCrashReportPlugin", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                Process.killProcess(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(obj4, "com/tencent/mm/plugin/flutter/model/FlutterCrashReportPlugin", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Object obj5 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj5, arrayList2.toArray(), "com/tencent/mm/plugin/flutter/model/FlutterCrashReportPlugin", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "java/lang/System_EXEC_", "exit", "(I)V");
                System.exit(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(obj5, "com/tencent/mm/plugin/flutter/model/FlutterCrashReportPlugin", "onMethodCall", "(Lio/flutter/plugin/common/MethodCall;Lio/flutter/plugin/common/MethodChannel$Result;)V", "java/lang/System_EXEC_", "exit", "(I)V");
            }
        }
    }
}
