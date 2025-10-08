package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import tw4.u7;

/* loaded from: classes9.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f149093d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f149094e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1 f149095f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(r3 r3Var, boolean z16, k1 k1Var) {
        super(0);
        this.f149093d = r3Var;
        this.f149094e = z16;
        this.f149095f = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        r3 r3Var = this.f149093d;
        if (r3Var != null) {
            r3Var.hide();
        }
        boolean z16 = this.f149094e;
        k1 k1Var = this.f149095f;
        if (z16) {
            u7.h(k1Var.getActivity(), k1Var.getActivity().getResources().getString(R.string.f48640i34));
            k1Var.f149107d.setValue(tl3.i0.f());
        } else {
            u7.g(k1Var.getActivity(), k1Var.getActivity().getResources().getString(R.string.i2o));
        }
        return oh5.f0.f319900a;
    }
}
