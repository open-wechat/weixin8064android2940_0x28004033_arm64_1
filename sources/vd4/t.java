package vd4;

/* loaded from: classes13.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f381126d;

    public t(c0 c0Var) {
        this.f381126d = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f381126d;
        di5.l lVar = c0Var.f380994l;
        if (lVar != null) {
            lVar.invoke(c0Var);
        }
    }
}
