package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.plugin.finder.live.widget.iq;

/* loaded from: classes.dex */
public final class t6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f110962d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(w7 w7Var) {
        super(0);
        this.f110962d = w7Var;
    }

    @Override // di5.a
    public Object invoke() {
        w7 w7Var = this.f110962d;
        iq iqVar = new iq(w7Var.getContext());
        iqVar.D = new s6(w7Var);
        return iqVar;
    }
}
