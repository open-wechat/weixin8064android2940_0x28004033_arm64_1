package com.tencent.mm.plugin.finder.live.viewmodel;

import com.tencent.mm.plugin.finder.live.widget.nc;
import wq4.ch1;
import wq4.ms0;

/* loaded from: classes.dex */
public final class g5 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i5 f110664d;

    /* renamed from: e */
    public final /* synthetic */ int f110665e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(i5 i5Var, int i16) {
        super(1);
        this.f110664d = i5Var;
        this.f110665e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        nc editResult = (nc) obj;
        kotlin.jvm.internal.o.g(editResult, "editResult");
        i5 i5Var = this.f110664d;
        String anchorFinderUsername = np2.c.e(i5Var.B3());
        String title = editResult.f112604b;
        kotlin.jvm.internal.o.g(title, "title");
        String desc = editResult.f112605c;
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(anchorFinderUsername, "anchorFinderUsername");
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 19);
        ch1 ch1Var = new ch1();
        ch1Var.set(0, title);
        ch1Var.set(1, anchorFinderUsername);
        ch1Var.set(2, desc);
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(ch1Var.toByteArray()));
        rb2.f1 f1Var = new rb2.f1(0L, 0L, 9, ms0Var);
        qp2.j.r(f1Var, i5Var.B3(), null, 0L, 6, null);
        f1Var.j().s(new f5(i5Var, editResult, this.f110665e));
        return oh5.f0.f319900a;
    }
}
