package com.tencent.mm.plugin.finder.live.view;

import android.view.View;

/* loaded from: classes3.dex */
public final class h2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i2 f109984d;

    /* renamed from: e */
    public final /* synthetic */ tb2.e f109985e;

    /* renamed from: f */
    public final /* synthetic */ n92.c f109986f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(i2 i2Var, tb2.e eVar, n92.c cVar) {
        super(0);
        this.f109984d = i2Var;
        this.f109985e = eVar;
        this.f109986f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        i2 i2Var = this.f109984d;
        View view = i2Var.f110009m;
        if (view != null) {
            return new va2.p(view, this.f109985e, new f2(this.f109986f), null, new g2(i2Var));
        }
        kotlin.jvm.internal.o.o("inviteListLayout");
        throw null;
    }
}
