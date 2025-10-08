package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes9.dex */
public final class vu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f113471d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu(wu wuVar) {
        super(1);
        this.f113471d = wuVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            wu wuVar = this.f113471d;
            MMPAGView mMPAGView = wuVar.f113565f;
            if (mMPAGView != null) {
                MMPAGView mMPAGView2 = mMPAGView.f() ? mMPAGView : null;
                if (mMPAGView2 != null) {
                    mMPAGView2.n();
                }
            }
            Context contextB = wuVar.b();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(contextB);
            b4Var.f198353c = wuVar.b().getString(R.string.mnc);
            b4Var.c();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRequestSingingSongWidget", "stop play song failed", null);
        }
        return oh5.f0.f319900a;
    }
}
