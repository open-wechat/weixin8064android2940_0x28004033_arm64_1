package cr2;

import android.view.View;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import q90.z3;
import r90.a4;
import r90.e4;

/* loaded from: classes10.dex */
public final class a implements PlatformView, MethodChannel.MethodCallHandler, e4 {

    /* renamed from: d, reason: collision with root package name */
    public final MethodChannel f205536d;

    /* renamed from: e, reason: collision with root package name */
    public final View f205537e;

    /* JADX WARN: Removed duplicated region for block: B:6:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public a(android.content.Context r8, int r9, java.util.Map r10, io.flutter.plugin.common.MethodChannel r11) {
        /*
            r7 = this;
            r7.<init>()
            r7.f205536d = r11
            java.lang.Class<r90.a4> r0 = r90.a4.class
            bv4.m r0 = bv4.n0.c(r0)
            r90.a4 r0 = (r90.a4) r0
            if (r0 == 0) goto L1e
            r90.a r3 = r90.a.f343446e
            r1 = r0
            q90.z3 r1 = (q90.z3) r1
            r2 = r8
            r4 = r9
            r5 = r10
            r6 = r7
            android.view.View r8 = r1.aa(r2, r3, r4, r5, r6)
            if (r8 != 0) goto L25
        L1e:
            android.view.View r8 = new android.view.View
            android.content.Context r9 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r8.<init>(r9)
        L25:
            r7.f205537e = r8
            android.view.ViewGroup$LayoutParams r9 = new android.view.ViewGroup$LayoutParams
            r10 = -1
            r9.<init>(r10, r10)
            r8.setLayoutParams(r9)
            if (r11 == 0) goto L35
            r11.setMethodCallHandler(r7)
        L35:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cr2.a.<init>(android.content.Context, int, java.util.Map, io.flutter.plugin.common.MethodChannel):void");
    }

    @Override // r90.e4
    public void a(Map params) {
        o.g(params, "params");
        try {
            m2.j("SnsAd.PlatformForm", "the onPlatFormViewEvent is called, params is " + params, null);
            HashMap map = new HashMap(params);
            MethodChannel methodChannel = this.f205536d;
            if (methodChannel != null) {
                methodChannel.invokeMethod("platformViewEvent", map);
            }
        } catch (Throwable th6) {
            m2.e("SnsAd.PlatformForm", "the onPlatFormViewEvent exception: " + th6.getMessage(), null);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        m2.j("SnsAd.PlatformForm", "the PlatformFormWebView is dispose!!!", null);
        a4 a4Var = (a4) n0.c(a4.class);
        if (a4Var != null) {
            ((z3) a4Var).fa(this.f205537e, r90.a.f343446e);
        }
        MethodChannel methodChannel = this.f205536d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f205537e;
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
                m2.e("SnsAd.PlatformForm", "the methodCall params is null or empty!", null);
                return;
            }
            br2.a aVar = br2.a.f17499a;
            Map mapA = aVar.a(map);
            Object obj2 = mapA.get("event");
            if (!(obj2 instanceof String)) {
                m2.e("SnsAd.PlatformForm", "the methodCall event is not string type!", null);
                return;
            }
            m2.j("SnsAd.PlatformForm", "the methodCall event is " + obj2, null);
            Object obj3 = mapA.get("params");
            Map mapA2 = aVar.a(obj3 instanceof Map ? (Map) obj3 : null);
            a4 a4Var = (a4) n0.c(a4.class);
            if (a4Var == null) {
                return;
            }
            ((z3) a4Var).da(this.f205537e, r90.a.f343446e, (String) obj2, mapA2, null);
        }
    }
}
