package c6;

/* loaded from: classes11.dex */
public class e0 extends e5.w {
    public e0(g0 g0Var, e5.q qVar) {
        super(qVar);
    }

    @Override // e5.w
    public String b() {
        return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
    }
}
