package uj5;

/* loaded from: classes14.dex */
public class n0 implements e {

    /* renamed from: d, reason: collision with root package name */
    public final m0 f373497d;

    /* renamed from: e, reason: collision with root package name */
    public e f373498e;

    /* renamed from: f, reason: collision with root package name */
    public int f373499f;

    public n0(o0 o0Var, k0 k0Var) {
        m0 m0Var = new m0(o0Var, null);
        this.f373497d = m0Var;
        this.f373498e = m0Var.next().iterator();
        this.f373499f = o0Var.f373501e;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f373499f > 0;
    }

    @Override // java.util.Iterator
    public Object next() {
        return Byte.valueOf(nextByte());
    }

    @Override // uj5.e
    public byte nextByte() {
        if (!this.f373498e.hasNext()) {
            this.f373498e = this.f373497d.next().iterator();
        }
        this.f373499f--;
        return this.f373498e.nextByte();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
