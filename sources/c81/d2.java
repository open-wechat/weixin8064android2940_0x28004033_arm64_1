package c81;

/* loaded from: classes6.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f20680f;

    public d2(h2 h2Var, String str, int i16) {
        this.f20680f = h2Var;
        this.f20678d = str;
        this.f20679e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20680f.f20709e;
        if (mVar != null) {
            mVar.N(this.f20678d, this.f20679e);
        }
    }
}
