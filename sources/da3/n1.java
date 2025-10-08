package da3;

/* loaded from: classes9.dex */
public class n1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ia3.a f209487d;

    /* renamed from: e */
    public final /* synthetic */ int[] f209488e;

    /* renamed from: f */
    public final /* synthetic */ o1 f209489f;

    public n1(o1 o1Var, ia3.a aVar, int[] iArr) {
        this.f209489f = o1Var;
        this.f209487d = aVar;
        this.f209488e = iArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        p1 p1Var = this.f209489f.f209493a.f209513b;
        ((com.tencent.mm.plugin.music.ui.w) p1Var).d(this.f209487d, this.f209488e);
    }
}
