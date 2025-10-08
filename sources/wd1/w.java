package wd1;

/* loaded from: classes10.dex */
public class w implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f390766d;

    public w(c0 c0Var) {
        this.f390766d = c0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        c0 c0Var = this.f390766d;
        c0Var.setBackgroundColor(0);
        c0Var.removeAllViews();
        c0Var.setVisibility(4);
    }
}
