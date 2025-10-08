package wt0;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f416992d;

    public a0(b0 b0Var) {
        this.f416992d = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f416992d.f417000d;
        c0Var.f417014p = false;
        c0Var.c();
    }
}
