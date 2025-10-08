package c6;

/* loaded from: classes11.dex */
public class c0 extends e5.w {
    public c0(g0 g0Var, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
    }
}
