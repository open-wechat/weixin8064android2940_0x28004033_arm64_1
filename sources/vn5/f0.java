package vn5;

/* loaded from: classes14.dex */
public class f0 implements tn5.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rn5.p f385121a;

    public f0(l0 l0Var, rn5.p pVar) {
        this.f385121a = pVar;
    }

    @Override // tn5.e
    public Object call(Object obj) {
        try {
            return new rn5.h(new e0(this, (k0) obj));
        } catch (NullPointerException e16) {
            throw e16;
        } catch (Throwable th6) {
            zn5.m.a(th6);
            int i16 = rn5.h.f347591b;
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't pass out an exception otherwise...");
            nullPointerException.initCause(th6);
            throw nullPointerException;
        }
    }
}
