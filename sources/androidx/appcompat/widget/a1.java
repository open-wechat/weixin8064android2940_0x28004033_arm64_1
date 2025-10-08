package androidx.appcompat.widget;

/* loaded from: classes12.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f5368d;

    public a1(b1 b1Var) {
        this.f5368d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b1 b1Var = this.f5368d;
        b1Var.f5391s = null;
        b1Var.drawableStateChanged();
    }
}
