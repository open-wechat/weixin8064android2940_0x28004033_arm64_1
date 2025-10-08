package hu0;

/* loaded from: classes7.dex */
public class p1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w1 f265052d;

    public p1(w1 w1Var) {
        this.f265052d = w1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f265052d.j(true);
    }

    public String toString() {
        return super.toString() + "|onSceneEnd";
    }
}
