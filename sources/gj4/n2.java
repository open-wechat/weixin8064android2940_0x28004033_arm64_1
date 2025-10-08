package gj4;

/* loaded from: classes6.dex */
public class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f247475d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f247476e;

    public n2(m mVar, y2 y2Var) {
        this.f247476e = mVar;
        this.f247475d = y2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f247476e.c(this.f247475d.f247558c, "system:access_denied", null);
    }
}
