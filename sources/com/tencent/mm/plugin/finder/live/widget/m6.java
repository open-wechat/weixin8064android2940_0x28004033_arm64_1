package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes3.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f112486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f112487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f112488f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(v6 v6Var, boolean z16, View view) {
        super(0);
        this.f112486d = v6Var;
        this.f112487e = z16;
        this.f112488f = view;
    }

    @Override // di5.a
    public Object invoke() {
        v6 v6Var = this.f112486d;
        androidx.lifecycle.j0 j0Var = ((zd2.e6) v6Var.H.a(zd2.e6.class)).f443754i;
        boolean z16 = !this.f112487e;
        j0Var.postValue(Boolean.valueOf(z16));
        MMSwitchBtn mMSwitchBtn = v6Var.P;
        if (mMSwitchBtn != null) {
            mMSwitchBtn.setCheck(z16);
        }
        v6Var.I.Q3(z16);
        View view = this.f112488f;
        tw4.u7.g(view.getContext(), view.getContext().getResources().getString(R.string.ef9));
        return oh5.f0.f319900a;
    }
}
