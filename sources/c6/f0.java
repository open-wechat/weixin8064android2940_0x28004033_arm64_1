package c6;

/* loaded from: classes11.dex */
public class f0 extends e5.w {
    public f0(g0 g0Var, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
    }
}
