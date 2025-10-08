package r62;

/* loaded from: classes3.dex */
public abstract class q implements v {
    @Override // r62.v
    public boolean a(c cgiResp) {
        kotlin.jvm.internal.o.g(cgiResp, "cgiResp");
        b bVar = cgiResp.f342819c;
        if (bVar == null) {
            return false;
        }
        b(bVar);
        return true;
    }

    public abstract boolean b(b bVar);

    public void c() {
    }
}
