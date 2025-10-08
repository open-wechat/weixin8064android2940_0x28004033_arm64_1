package r11;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f341439d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f341440e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f341441f;

    public s(f0 f0Var, u uVar, Object obj) {
        this.f341441f = f0Var;
        this.f341439d = uVar;
        this.f341440e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f341441f.t(this.f341439d, this.f341440e);
    }
}
