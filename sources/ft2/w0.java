package ft2;

/* loaded from: classes10.dex */
public class w0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h f233536d;

    /* renamed from: e */
    public final /* synthetic */ x0 f233537e;

    public w0(x0 x0Var, h hVar) {
        this.f233537e = x0Var;
        this.f233536d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f233537e.a().post(new v0(this, this.f233536d.a()));
    }
}
