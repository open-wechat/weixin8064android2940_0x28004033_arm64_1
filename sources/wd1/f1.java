package wd1;

/* loaded from: classes8.dex */
public class f1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f390640d;

    /* renamed from: e */
    public final /* synthetic */ g1 f390641e;

    public f1(g1 g1Var, int i16) {
        this.f390641e = g1Var;
        this.f390640d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f390641e.setProgress(this.f390640d);
    }
}
