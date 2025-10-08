package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137169d;

    public g(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137169d = envelopeAppBarLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.EnvelopeAppBarLayout", "tryStartShowEnvelopStory", null);
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137169d;
        if (envelopeAppBarLayout.D1 != 2) {
            m2.e("MicroMsg.EnvelopeAppBarLayout", "do not have story, dont show ", null);
            return;
        }
        boolean z16 = true;
        if (!envelopeAppBarLayout.f137098w.g1(envelopeAppBarLayout.f137093t1)) {
            if (((c75.s0) envelopeAppBarLayout.f137098w.o0(envelopeAppBarLayout.f137093t1)) != null) {
                envelopeAppBarLayout.f137098w.h1(1);
                return;
            }
            return;
        }
        envelopeAppBarLayout.getClass();
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Pay_LuckyMoneyEnvelopePreviewVideo_Int, 0);
        if (i16 != 1 && (i16 == 2 || ((Integer) j1.u().d().m(y2.USERINFO_LUCKY_MONEY_STORY_DISABLE_AUTO_PLAY_INT_SYNC, 0)).intValue() != 0)) {
            z16 = false;
        }
        if (z16) {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "tryStartPreviewVideo", null);
            envelopeAppBarLayout.postDelayed(new h(envelopeAppBarLayout), 10L);
        } else {
            m2.j("MicroMsg.EnvelopeAppBarLayout", "disable auto play", null);
        }
        envelopeAppBarLayout.f137098w.h1(2);
    }
}
