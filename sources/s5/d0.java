package s5;

/* loaded from: classes6.dex */
public class d0 extends d {
    @Override // s5.j
    public boolean b() {
        if (!super.b() || !r5.n.a("MULTI_PROCESS")) {
            return false;
        }
        int i16 = r5.m.f342044a;
        if (e0.f351881e.b()) {
            return g0.f351885a.getStatics().isMultiProcessEnabled();
        }
        throw e0.a();
    }
}
