package u21;

/* loaded from: classes8.dex */
public class e0 implements tn5.b {
    public e0(i0 i0Var) {
    }

    @Override // tn5.b
    public void call(Object obj) {
        Throwable th6 = (Throwable) obj;
        if (th6 == null || th6.getMessage() == null) {
            int i16 = i0.f369134h;
            r21.b.a("i0", "action send fail");
        } else {
            int i17 = i0.f369134h;
            r21.b.a("i0", "action send fail:" + th6.getMessage());
        }
    }
}
