package rs4;

/* loaded from: classes11.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f349252d;

    /* renamed from: e */
    public final /* synthetic */ e0 f349253e;

    public d0(e0 e0Var, int i16) {
        this.f349253e = e0Var;
        this.f349252d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f349253e;
        f0 f0Var = e0Var.f349257f;
        int i16 = f0Var.f349260b;
        int i17 = f0Var.f349259a;
        if (i16 <= i17) {
            f0Var.f349261c.a(i17, i16);
        }
        e0Var.f349257f.f349261c.c(this.f349252d);
    }
}
