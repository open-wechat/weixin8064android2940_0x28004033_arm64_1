package com.tencent.mm.plugin.luckymoney.story;

import com.tencent.mm.view.MMPAGView;
import s65.v1;

/* loaded from: classes10.dex */
public class o implements v1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnvelopeAppBarLayout f137209d;

    public o(EnvelopeAppBarLayout envelopeAppBarLayout) {
        this.f137209d = envelopeAppBarLayout;
    }

    @Override // s65.v1
    public void a(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void b(MMPAGView mMPAGView) {
        EnvelopeAppBarLayout envelopeAppBarLayout = this.f137209d;
        if (envelopeAppBarLayout.D1 != 2) {
            envelopeAppBarLayout.f137092t.setVisibility(0);
        }
    }

    @Override // s65.v1
    public void c(MMPAGView mMPAGView) {
    }

    @Override // s65.v1
    public void e(MMPAGView mMPAGView) {
    }
}
