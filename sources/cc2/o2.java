package cc2;

import wq4.cr1;
import wq4.hg2;

/* loaded from: classes.dex */
public final class o2 implements rb2.j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p8 f22480a;

    public o2(p8 p8Var) {
        this.f22480a = p8Var;
    }

    @Override // rb2.j1
    public void a(int i16, int i17, String str, hg2 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        p8 p8Var = this.f22480a;
        if (i16 != 0 || i17 != 0) {
            ah0.v.V(new n2(p8Var));
            return;
        }
        zd2.v0 v0Var = (zd2.v0) p8Var.c(zd2.v0.class);
        cr1 cr1Var = new cr1();
        cr1Var.set(0, 2);
        cr1Var.set(2, 0);
        v0Var.V6(cr1Var, false, new m2(p8Var));
    }
}
