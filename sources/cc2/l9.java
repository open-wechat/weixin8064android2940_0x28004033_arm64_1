package cc2;

import java.util.LinkedList;
import nt0.kc;
import wq4.gf1;
import wq4.jf1;
import wq4.ms0;

/* loaded from: classes.dex */
public final class l9 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m9 f22430a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p8 f22431b;

    public l9(m9 m9Var, p8 p8Var) {
        this.f22430a = m9Var;
        this.f22431b = p8Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("VisitorP2PSwitchOption", "p2p switch check=" + z16, null);
        gf1 gf1Var = new gf1();
        gf1Var.set(1, g32.i4.f235504a.a(8652));
        gf1Var.set(2, 1);
        LinkedList list = gf1Var.getList(3);
        ms0 ms0Var = new ms0();
        ms0Var.set(0, 1);
        jf1 jf1Var = new jf1();
        jf1Var.set(0, Boolean.valueOf(!z16));
        jf1Var.set(1, Integer.valueOf(kc.e()));
        m9 m9Var = this.f22430a;
        jf1Var.set(2, Long.valueOf(((zd2.x0) m9Var.f209953a.c(zd2.x0.class)).f444313m));
        ms0Var.set(1, com.tencent.mm.protobuf.g.b(jf1Var.toByteArray()));
        list.add(ms0Var);
        ma5.g gVarJ = gf1Var.d().j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        ah0.v.S(gVarJ, new k9(this.f22431b, m9Var, z16));
        dc2.e.e(m9Var, false, 1, null);
    }
}
