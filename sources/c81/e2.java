package c81;

/* loaded from: classes6.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20685e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f20686f;

    public e2(h2 h2Var, String str, int i16) {
        this.f20686f = h2Var;
        this.f20684d = str;
        this.f20685e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20686f.f20709e;
        if (mVar != null) {
            mVar.r0(this.f20684d, this.f20685e);
        }
    }
}
