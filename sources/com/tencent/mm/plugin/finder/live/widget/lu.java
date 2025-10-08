package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.view.MMPAGView;
import org.json.JSONException;
import wq4.sq1;

/* loaded from: classes9.dex */
public final class lu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wu f112444d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sq1 f112445e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu(wu wuVar, sq1 sq1Var) {
        super(1);
        this.f112444d = wuVar;
        this.f112445e = sq1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        if (((Boolean) obj).booleanValue()) {
            wu wuVar = this.f112444d;
            MMPAGView mMPAGView = wuVar.f113565f;
            if (mMPAGView != null) {
                MMPAGView mMPAGView2 = mMPAGView.f() ? null : mMPAGView;
                if (mMPAGView2 != null) {
                    mMPAGView2.g();
                }
            }
            sq1 sq1Var = this.f112445e;
            sq1Var.f410099n = !sq1Var.f410099n;
            wuVar.d(sq1Var);
            tw4.u7.h(wuVar.b(), wuVar.b().getString(R.string.gyo));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveRequestSingingSongWidget", "pause song failed", null);
        }
        return oh5.f0.f319900a;
    }
}
