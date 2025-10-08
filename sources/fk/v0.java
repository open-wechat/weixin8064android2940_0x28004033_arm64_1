package fk;

/* loaded from: classes8.dex */
public class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f230146d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f230147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q0 f230148f;

    public v0(q0 q0Var, String str, q0 q0Var2) {
        this.f230148f = q0Var;
        this.f230146d = str;
        this.f230147e = q0Var2;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f230148f.e().shareObject(this.f230146d, this.f230147e.e());
    }
}
