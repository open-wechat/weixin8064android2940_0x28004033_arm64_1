package c81;

/* loaded from: classes6.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f20672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20673e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f20674f;

    public c2(h2 h2Var, String str, int i16) {
        this.f20674f = h2Var;
        this.f20672d = str;
        this.f20673e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f20674f.f20709e;
        if (mVar != null) {
            mVar.O(this.f20672d, this.f20673e);
        }
    }
}
