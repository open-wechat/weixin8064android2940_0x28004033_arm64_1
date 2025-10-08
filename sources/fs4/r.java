package fs4;

/* loaded from: classes14.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233291d;

    public r(String str) {
        this.f233291d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233291d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar != null) {
            qVar.f233281c = System.currentTimeMillis() - qVar.f233280b;
        }
    }
}
