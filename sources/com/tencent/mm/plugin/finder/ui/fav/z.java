package com.tencent.mm.plugin.finder.ui.fav;

import wq4.fx0;
import wq4.q61;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class z extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f121546d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(long j16) {
        super(1);
        this.f121546d = j16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ss0 ss0Var;
        fx0 it = (fx0) obj;
        kotlin.jvm.internal.o.g(it, "it");
        q61 q61Var = (q61) it.getCustom(10);
        boolean z16 = false;
        if (q61Var != null && (ss0Var = (ss0) q61Var.getCustom(2)) != null && ss0Var.getLong(0) == this.f121546d) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
