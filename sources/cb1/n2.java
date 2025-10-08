package cb1;

/* loaded from: classes8.dex */
public class n2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CharSequence f21632d;

    /* renamed from: e */
    public final /* synthetic */ l2 f21633e;

    public n2(l2 l2Var, CharSequence charSequence) {
        this.f21633e = l2Var;
        this.f21632d = charSequence;
    }

    @Override // java.lang.Runnable
    public void run() {
        l2 l2Var = this.f21633e;
        CharSequence charSequence = this.f21632d;
        l2Var.f21598e = charSequence;
        if (l2Var.a()) {
            g gVar = (g) l2Var.f21605o;
            if (gVar.p()) {
                return;
            }
            gVar.f21541f.b(charSequence);
        }
    }
}
