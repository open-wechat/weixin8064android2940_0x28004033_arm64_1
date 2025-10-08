package com.tencent.mm.plugin.luckymoney.story;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import s65.k3;

/* loaded from: classes10.dex */
public class u implements k3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137225d;

    public u(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137225d = envelopeAppBarLayout;
    }

    @Override // s65.k3
    public void a(int i16, boolean z16, boolean z17) {
        boolean z18;
        String str;
        m2.j("MicroMsg.EnvelopeAppBarLayout", "on page change: %s, %s", Integer.valueOf(i16), Boolean.valueOf(z16));
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137225d;
        if (z16) {
            if (envelopeAppBarLayout.f137093t1 == i16) {
                return;
            }
            envelopeAppBarLayout.j(false);
            envelopeAppBarLayout.f137093t1 = i16;
            envelopeAppBarLayout.f137098w.setCurrentPosition(i16);
            c75.s0 s0Var = (c75.s0) envelopeAppBarLayout.f137098w.o0(i16);
            if (s0Var != null) {
                boolean zG1 = envelopeAppBarLayout.f137098w.g1(envelopeAppBarLayout.f137093t1);
                m2.j("MicroMsg.EnvelopeAppBarLayout", "[isVideoItem] onpage change: %s, %s", Integer.valueOf(i16), Boolean.valueOf(zG1));
                h0 h0Var = (h0) s0Var.f20435i;
                if (zG1) {
                    if (envelopeAppBarLayout.H1) {
                        envelopeAppBarLayout.f137098w.h1(2);
                    }
                    h0Var.a();
                } else {
                    if (envelopeAppBarLayout.H1) {
                        envelopeAppBarLayout.f137098w.h1(1);
                    }
                    g1.f137175e++;
                }
                if (EnvelopeStoryVideoManager.c(h0Var.f137189g, h0Var.f137191i)) {
                    str = h0Var.f137191i;
                    z18 = true;
                } else {
                    z18 = false;
                    str = h0Var.f137186d.f408646e;
                }
                envelopeAppBarLayout.f137099w1.h(envelopeAppBarLayout.getContext(), (FrameLayout) s0Var.n(R.id.j0c), (ImageView) s0Var.n(R.id.j09), (ProgressBar) s0Var.n(R.id.j0a), str, h0Var.f137186d.f408647f, h0Var.f137187e, h0Var.f137188f, i16, zG1, z18, false);
                i13.i.a(6);
            }
            g1.f137172b++;
        }
        envelopeAppBarLayout.A.setCurrentIndex(i16);
    }
}
