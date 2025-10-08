package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import wq4.e14;

/* loaded from: classes3.dex */
public final class un extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ no f108585d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public un(no noVar) {
        super(0);
        this.f108585d = noVar;
    }

    @Override // di5.a
    public Object invoke() {
        e14 e14Var = new e14();
        e14Var.set(0, "");
        e14Var.set(1, Boolean.FALSE);
        no noVar = this.f108585d;
        e14Var.set(2, noVar.f3734d.getContext().getString(R.string.f47467dj5));
        ((zd2.k2) noVar.P0(zd2.k2.class)).f443873p.postValue(e14Var);
        return oh5.f0.f319900a;
    }
}
