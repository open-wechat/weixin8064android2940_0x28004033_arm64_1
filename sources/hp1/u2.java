package hp1;

/* loaded from: classes10.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f264101d;

    public u2(v2 v2Var) {
        this.f264101d = v2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v2 v2Var = this.f264101d;
        v2Var.f264110d.hideVKB();
        v2Var.f264110d.showNormalStWcKb();
    }
}
