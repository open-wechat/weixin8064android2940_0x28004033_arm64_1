package fk;

/* loaded from: classes8.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f229941d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f229942e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f229943f;

    public a1(q0 q0Var, String str, String str2) {
        this.f229943f = q0Var;
        this.f229941d = str;
        this.f229942e = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f229943f.e().executeDebugScript(this.f229941d, this.f229942e);
    }
}
