package dr2;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.Map;
import kotlin.jvm.internal.o;
import q90.z3;
import r90.a4;

/* loaded from: classes10.dex */
public final class a implements PlatformView, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public final MethodChannel f215667d;

    /* renamed from: e, reason: collision with root package name */
    public final View f215668e;

    /* renamed from: f, reason: collision with root package name */
    public final a4 f215669f;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(android.content.Context r11, int r12, java.util.Map r13, io.flutter.plugin.common.MethodChannel r14) {
        /*
            r10 = this;
            r10.<init>()
            r10.f215667d = r14
            java.lang.Class<r90.a4> r0 = r90.a4.class
            bv4.m r0 = bv4.n0.c(r0)
            r90.a4 r0 = (r90.a4) r0
            r10.f215669f = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "the PlatformPanoramaView is initing, "
            r1.<init>(r2)
            r1.append(r10)
            java.lang.String r1 = r1.toString()
            r2 = 0
            java.lang.String r3 = "SnsAd.PlatformPanoramaView"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r2)
            if (r0 == 0) goto L35
            r90.a r6 = r90.a.f343445d
            r9 = 0
            r4 = r0
            q90.z3 r4 = (q90.z3) r4
            r5 = r11
            r7 = r12
            r8 = r13
            android.view.View r11 = r4.aa(r5, r6, r7, r8, r9)
            if (r11 != 0) goto L3c
        L35:
            android.view.View r11 = new android.view.View
            android.content.Context r12 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r11.<init>(r12)
        L3c:
            r10.f215668e = r11
            android.view.ViewGroup$LayoutParams r12 = new android.view.ViewGroup$LayoutParams
            r13 = -1
            r12.<init>(r13, r13)
            r11.setLayoutParams(r12)
            if (r14 == 0) goto L4c
            r14.setMethodCallHandler(r10)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dr2.a.<init>(android.content.Context, int, java.util.Map, io.flutter.plugin.common.MethodChannel):void");
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        m2.j("SnsAd.PlatformPanoramaView", "the PlatformPanoramaView dispose is called " + this, null);
        a4 a4Var = this.f215669f;
        if (a4Var != null) {
            ((z3) a4Var).fa(this.f215668e, r90.a.f343445d);
        }
        MethodChannel methodChannel = this.f215667d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f215668e;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        o.g(methodCall, "methodCall");
        o.g(result, "result");
        String str = methodCall.method;
        if (str == null) {
            str = "";
        }
        if (o.b("sendJSEvent", str)) {
            Object obj = methodCall.arguments;
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map == null || map.isEmpty()) {
                m2.e("SnsAd.PlatformPanoramaView", "the methodCall params is null or empty!", null);
                return;
            }
            Object obj2 = map.get("event");
            if (!(obj2 instanceof String)) {
                m2.e("SnsAd.PlatformPanoramaView", "the methodCall event is not string type!", null);
                return;
            }
            m2.j("SnsAd.PlatformPanoramaView", "the methodCall event is " + obj2, null);
            boolean zB = o.b("startMonitoring", obj2);
            a4 a4Var = this.f215669f;
            if (zB) {
                if (a4Var != null) {
                    ((z3) a4Var).da(this.f215668e, r90.a.f343445d, "startMonitoring", null, null);
                }
            } else {
                if (!o.b("stopMonitoring", obj2) || a4Var == null) {
                    return;
                }
                ((z3) a4Var).da(this.f215668e, r90.a.f343445d, "stopMonitoring", null, null);
            }
        }
    }
}
