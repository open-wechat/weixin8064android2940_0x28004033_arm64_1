package we3;

import bv4.n0;

/* loaded from: classes7.dex */
public class w extends kf3.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f391512d;

    /* renamed from: e, reason: collision with root package name */
    public final int f391513e;

    public w(x xVar, String str, int i16) {
        this.f391512d = str;
        this.f391513e = i16;
    }

    @Override // kf3.a
    public String a() {
        return "Priority.C2CMsgConsumeTask";
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        if (nVar.f391487x != null) {
            n nVar2 = (n) n0.c(n.class);
            nVar2.requireAccountInitialized();
            df3.b bVar = nVar2.f391487x;
            bVar.getClass();
            n nVar3 = (n) n0.c(n.class);
            nVar3.requireAccountInitialized();
            nVar3.f391484u.a(new df3.a(bVar, this.f391512d, 2, this.f391513e));
        }
    }
}
