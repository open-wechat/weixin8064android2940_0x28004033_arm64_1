package r51;

/* loaded from: classes11.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f342184d;

    /* renamed from: e */
    public final /* synthetic */ o2 f342185e;

    /* renamed from: f */
    public final /* synthetic */ l21.d f342186f;

    /* renamed from: g */
    public final /* synthetic */ n1 f342187g;

    public n(n1 n1Var, String str, o2 o2Var, l21.d dVar) {
        this.f342187g = n1Var;
        this.f342184d = str;
        this.f342185e = o2Var;
        this.f342186f = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f342187g.c(this.f342184d, this.f342185e, this.f342186f);
    }
}
