package fs4;

/* loaded from: classes14.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233297d;

    public u(String str) {
        this.f233297d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233297d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar == null) {
            return;
        }
        qVar.f233284f = System.currentTimeMillis();
    }
}
