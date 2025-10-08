package com.tencent.mm.pluginsdk.ui;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b1 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f179615a;

    public b1(c1 c1Var) {
        this.f179615a = c1Var;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        c1 c1Var = this.f179615a;
        mt4.c.f(str2, c1Var.f179622a.f180369a.getContext());
        co.a.makeText(c1Var.f179622a.f180369a.getContext(), c1Var.f179622a.f180369a.getContext().getString(R.string.frx, mt4.c.d()), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        c1 c1Var = this.f179615a;
        co.a.makeText(c1Var.f179622a.f180369a.getContext(), c1Var.f179622a.f180369a.getContext().getString(R.string.i87), 1).show();
    }
}
