package i61;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.xwebplugin.live.AppBrandBackgroundRunningOperationEvent;
import com.tencent.mm.plugin.cloudvoip.cloudvoice.service.o2;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class m1 {
    public static void a(String str) {
        if (TextUtils.isEmpty(str)) {
            m2.j("MicroMsg.OpenVoice.VoIpLogicHandler", "closeFloatBall, appId is empty", null);
            return;
        }
        m2.j("MicroMsg.OpenVoice.VoIpLogicHandler", "hy:closeFloatBall, appId:%s", str);
        AppBrandBackgroundRunningOperationEvent appBrandBackgroundRunningOperationEvent = new AppBrandBackgroundRunningOperationEvent();
        l81.a aVar = appBrandBackgroundRunningOperationEvent.f79004g;
        aVar.f296564a = str;
        aVar.f296565b = 16;
        aVar.f296566c = 2;
        appBrandBackgroundRunningOperationEvent.e();
    }

    public static boolean b() {
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        m2.j("MicroMsg.OpenVoice.VoIpLogicHandler", "hy:handUpVoIPTalking, is1v1:%s", Boolean.valueOf(o2Var.T));
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        if (!o2Var.S) {
            m2.j("MicroMsg.OpenVoice.VoIpLogicHandler", "hy:handUpVoIPTalking, voip is stopped", null);
            return false;
        }
        m2.j("MicroMsg.OpenVoice.VoIpLogicHandler", "hy:handUpVoIPTalking, stop voip talking", null);
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2Var.j(new l1(), vw.g.ReasonWeappStopFromPassiveFloatBall);
        return true;
    }

    public static void c(String str) {
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        o2 o2Var = o2.INSTANCE;
        m2.j("MicroMsg.OpenVoice.VoIpLogicHandler", "hy:showFloatBall, appId:%s, is1v1:%s", str, Boolean.valueOf(o2Var.T));
        ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).getClass();
        if (o2Var.S || ((uw.e) ((vw.e) bv4.n0.c(vw.e.class))).aa()) {
            AppBrandBackgroundRunningOperationEvent appBrandBackgroundRunningOperationEvent = new AppBrandBackgroundRunningOperationEvent();
            l81.a aVar = appBrandBackgroundRunningOperationEvent.f79004g;
            aVar.f296564a = str;
            aVar.f296565b = 16;
            aVar.f296566c = 1;
            appBrandBackgroundRunningOperationEvent.e();
        }
    }
}
