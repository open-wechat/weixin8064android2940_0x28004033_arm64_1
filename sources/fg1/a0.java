package fg1;

/* loaded from: classes14.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f228945d;

    /* renamed from: e */
    public final /* synthetic */ b0 f228946e;

    public a0(b0 b0Var, int i16) {
        this.f228946e = b0Var;
        this.f228945d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        zf1.b bVar = this.f228946e.f228948a.f228961b;
        if (bVar != null) {
            ((jg1.c) bVar).a(this.f228945d);
        }
    }
}
