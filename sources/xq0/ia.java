package xq0;

import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;

/* loaded from: classes6.dex */
public final class ia extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ma f426442d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ia(ma maVar) {
        super(0);
        this.f426442d = maVar;
    }

    @Override // di5.a
    public Object invoke() {
        int iSa;
        int i16 = ((ShootComposingPluginLayout) this.f426442d.f426559f).F1;
        if (60 == i16 || 61 == i16) {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_maas_record_template_red_packet_preload_limit, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "redPacketPreloadLimit:" + iSa, null);
        } else if (com.tencent.mm.sdk.platformtools.w4.z(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_maas_record_template_preload_wifi_limit, 2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "wifiPreloadLimit: " + iSa, null);
        } else {
            iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_maas_record_template_preload_mobile_limit, 1);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveFinderRecordTemplateUIPlugin", "4gPreloadLimit: " + iSa, null);
        }
        return Integer.valueOf(iSa);
    }
}
