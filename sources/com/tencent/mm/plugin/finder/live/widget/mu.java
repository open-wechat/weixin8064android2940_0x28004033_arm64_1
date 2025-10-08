package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class mu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f112534d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f112535e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu(wu wuVar, sq1 sq1Var) {
        super(1);
        this.f112534d = wuVar;
        this.f112535e = sq1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            wu wuVar = this.f112534d;
            MMPAGView mMPAGView = wuVar.f113565f;
            if (mMPAGView != null) {
                if (!mMPAGView.f()) {
                    mMPAGView = null;
                }
                if (mMPAGView != null) {
                    mMPAGView.n();
                }
            }
            this.f112535e.f410099n = !r1.f410099n;
            k72.r0 r0Var = wuVar.f113561b;
            ke2.k0 k0Var = r0Var.f286874n;
            if (k0Var != null) {
                d0.h(k0Var, false, 1, null);
            }
            r0Var.f286874n = null;
            tw4.u7.h(wuVar.b(), wuVar.b().getString(R.string.mng));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRequestSingingSongWidget", "pause song failed", null);
        }
        return oh5.f0.f319900a;
    }
}
