package j7;

/* loaded from: classes14.dex */
public abstract class l2 extends u1 {
    @Override // j7.u1, j7.w1
    public void i(a2 a2Var) throws g3 {
        if (a2Var instanceof k2) {
            this.f277989i.add(a2Var);
            return;
        }
        throw new g3("Text content elements cannot contain " + a2Var + " elements.");
    }
}
