package qp4;

/* loaded from: classes15.dex */
public abstract class k1 extends ThreadLocal implements l1 {
    public k1(d0 d0Var) {
        m1.f338814a.add(this);
    }

    @Override // qp4.l1
    public void reset() {
        set(initialValue());
    }
}
