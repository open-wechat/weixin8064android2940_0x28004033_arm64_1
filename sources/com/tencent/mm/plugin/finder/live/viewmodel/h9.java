package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.R;
import wq4.k91;

/* loaded from: classes.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f110686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o9 f110687e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(int i16, o9 o9Var) {
        super(0);
        this.f110686d = i16;
        this.f110687e = o9Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = this.f110686d;
        o9 o9Var = this.f110687e;
        if (i16 == -200067) {
            o9Var.E3();
            k91 k91Var = (k91) ph5.n0.X(o9Var.f110857r);
            if (k91Var != null) {
                o9Var.f110858s = k91Var.getInteger(2);
            }
            o9Var.D3(o9Var.f110858s);
        } else {
            tw4.u7.makeText(o9Var.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eig), 0).show();
        }
        return oh5.f0.f319900a;
    }
}
