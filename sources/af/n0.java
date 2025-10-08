package af;

/* loaded from: classes8.dex */
public abstract class n0 {
    public static void a(int i16, m0 m0Var) {
        switch (i16) {
            case 0:
                m0Var.i();
                break;
            case 1:
                m0Var.l();
                break;
            case 2:
                m0Var.l();
                m0Var.d(true);
                break;
            case 3:
                m0Var.l();
                m0Var.d(false);
                break;
            case 4:
                m0Var.onPause();
                break;
            case 5:
                m0Var.a();
                break;
            case 6:
                m0Var.onStop();
                break;
            case 7:
                m0Var.f();
                break;
        }
    }
}
