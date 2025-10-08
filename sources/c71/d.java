package c71;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes14.dex */
public final class d extends bv4.w implements p1 {
    @Override // c71.p1
    public String getName() {
        return "Factory#AppBrandVideoNonSameLayerStrategy";
    }

    @Override // c71.p1
    public o1 oc(Context context, int i16) {
        m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, playerHint: %d", Integer.valueOf(i16));
        if ((i16 & 1) == 0) {
            int iD = com.tencent.mm.plugin.appbrand.utils.p.d();
            m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, playerType: " + iD, null);
            if (iD == 3) {
                m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, use SystemVideoViewWrapper", null);
                return new v71.c(context);
            }
            if (iD != 5) {
                m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, use AppBrandExoVideoViewWrapper", null);
                return new u71.c(context);
            }
            m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, use AppBrandThumbVideoViewWrapper", null);
            return new hd1.c(context);
        }
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        boolean zNa = true;
        if (e0Var != null) {
            zNa = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_wxa_reward_video_enable_tp2, true);
        }
        m2.j("MicroMsg.SameLayer.AppBrandAVABTests", "canRewardVideoUseThumbPlayer, " + zNa, null);
        m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, canRewardVideoUseThumbPlayer: %b", Boolean.valueOf(zNa));
        if (!zNa) {
            m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, use AppBrandExoVideoViewWrapper", null);
            return new u71.c(context);
        }
        if ((i16 & 2) != 0) {
            m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, use Mp4OnlyThumbVideoViewWrapper", null);
            return new hd1.f(context);
        }
        m2.j("MicroMsg.NonSameLayer.AppBrandVideoNonSameLayerStrategy", "createVideoView, use AppBrandThumbVideoViewWrapper", null);
        return new hd1.c(context);
    }
}
