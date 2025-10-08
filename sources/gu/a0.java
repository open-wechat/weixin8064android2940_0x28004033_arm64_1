package gu;

/* loaded from: classes7.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final a0 f255859d = new a0();

    @Override // java.lang.Runnable
    public final void run() {
        ku.h hVar = ku.h.f294039a;
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        com.tencent.mm.storage.p3 p3VarP = q3VarGa.p("service_officialaccounts");
        if (p3VarP != null) {
            p3VarP.b2(0);
            q3VarGa.a0(p3VarP, p3VarP.l1(), true, true);
        }
    }
}
