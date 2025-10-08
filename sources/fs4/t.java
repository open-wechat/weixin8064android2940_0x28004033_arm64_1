package fs4;

/* loaded from: classes14.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233295d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f233296e;

    public t(String str, int i16) {
        this.f233295d = str;
        this.f233296e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233295d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar != null) {
            qVar.f233285g = System.currentTimeMillis() - qVar.f233284f;
            qVar.f233290l = this.f233296e;
        }
    }
}
