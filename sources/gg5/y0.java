package gg5;

/* loaded from: classes6.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f247092d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f247093e;

    public y0(v0 v0Var, Object[] objArr) {
        this.f247093e = v0Var;
        this.f247092d = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f247093e.i(this.f247092d);
    }
}
