package com.tencent.mm.plugin.vlog.model;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.d40;

/* loaded from: classes13.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f165641a = new q();

    public final l65.r a(d40 outputConfig, boolean z16) {
        Size sizeA;
        kotlin.jvm.internal.o.g(outputConfig, "outputConfig");
        Size size = new Size(outputConfig.f397059i, outputConfig.f397060m);
        f fVar = f.f165518a;
        boolean z17 = outputConfig.f397071x;
        if (z16) {
            int width = size.getWidth();
            if (width % 8 != 0) {
                while (width % 8 != 0) {
                    width++;
                }
            }
            int height = size.getHeight();
            if (height % 4 != 0) {
                while (height % 4 != 0) {
                    height++;
                }
            }
            sizeA = new Size(width, height);
        } else {
            sizeA = !mu0.a.a() ? fVar.a(size, 16) : fVar.b(size, z17);
        }
        m2.j("MicroMsg.CompositionOutputConfigCheck", "afterAlign: videoSoft:" + z16 + " renderSize:" + size + " afterAlign:" + sizeA, null);
        if (!z16 && mu0.a.a() && (sizeA.getWidth() != size.getWidth() || sizeA.getHeight() != size.getHeight())) {
            m2.e("MicroMsg.CompositionOutputConfigCheck", "align error, renderSize:" + size + " afterAlign:" + sizeA, null);
            return null;
        }
        outputConfig.f397059i = sizeA.getWidth();
        outputConfig.f397060m = sizeA.getHeight();
        boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_tavkit_encode_high_profile_enable, 1) == 1;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_mediacodec_level_limit, true);
        Size size2 = new Size(outputConfig.f397059i, outputConfig.f397060m);
        boolean zNa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_composition_bsf_enable, false);
        m2.j("MicroMsg.CompositionOutputConfigCheck", "enableBsf:" + zNa2 + " videoSoft:" + z16 + " outputAlignFixResolution:" + outputConfig.B, null);
        l65.r rVar = new l65.r(size2, outputConfig.f397061n, outputConfig.f397062o, outputConfig.f397063p, outputConfig.f397064q, outputConfig.f397065r, outputConfig.f397066s, z18, zNa, false, outputConfig.f397071x, 0, (zNa2 || outputConfig.B) ? size : null, 2048, null);
        rVar.f296239q = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_composition_codec_check, false);
        return rVar;
    }
}
