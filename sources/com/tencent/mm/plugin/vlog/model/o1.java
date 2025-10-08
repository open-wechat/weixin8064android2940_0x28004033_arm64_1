package com.tencent.mm.plugin.vlog.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.decoder.logger.Logger;
import com.tencent.tav.extractor.AssetExtractorConfig;
import com.tencent.tav.extractor.ExtractorDelegateFactory;
import wm4.b5;
import wm4.d5;
import wm4.f2;
import wm4.g2;

/* loaded from: classes13.dex */
public abstract class o1 {

    /* renamed from: a */
    public static final /* synthetic */ int f165629a = 0;

    static {
        boolean z16 = d5.f393737a;
        boolean z17 = qa5.k.f334117a;
        qa5.k.f334118b = b5.f393710d;
        Logger.setLogProxy(new f2());
        Logger.setLevel(2);
        r65.b.f342889a = new g2();
        d1.f165506a.a();
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_tavkit_vlog_asset_extractor, 0) == 1 || vs4.c.a()) {
            m2.j("MicroMsg.VideoCompositionUtil", "use custom extractor", null);
            AssetExtractorConfig.DOWNGRADING = true;
            ExtractorDelegateFactory.setExtractorDelegateCreator(new g1());
            return;
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_edit_use_system_extractor_api_level, 28);
        if (iSa <= 0 || !eo.h.c(iSa)) {
            AssetExtractorConfig.DOWNGRADING = false;
            return;
        }
        m2.j("MicroMsg.VideoCompositionUtil", "extractor config: " + iSa, null);
        AssetExtractorConfig.DOWNGRADING = true;
    }
}
