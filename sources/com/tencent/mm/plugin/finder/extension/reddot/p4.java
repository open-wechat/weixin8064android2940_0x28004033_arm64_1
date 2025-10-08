package com.tencent.mm.plugin.finder.extension.reddot;

import wq4.lk2;
import wq4.v14;

/* loaded from: classes9.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v14 f99983d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p4(v14 v14Var) {
        super(0);
        this.f99983d = v14Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        v14 v14Var = this.f99983d;
        sb6.append(v14Var.getString(2));
        sb6.append(',');
        lk2 lk2Var = (lk2) v14Var.getCustom(3);
        sb6.append(lk2Var != null ? lk2Var.f404151x : null);
        return sb6.toString();
    }
}
