package com.tencent.mm.plugin.finder.activity.poi.uic;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class i1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f96246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(m1 m1Var) {
        super(0);
        this.f96246d = m1Var;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f96246d.getContext().getString(R.string.f8u);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return ph5.c0.k(new com.tencent.mm.plugin.finder.activity.uic.i1(string, 0));
    }
}
