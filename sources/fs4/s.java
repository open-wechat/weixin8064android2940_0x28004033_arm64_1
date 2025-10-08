package fs4;

/* loaded from: classes14.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233292d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f233293e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f233294f;

    public s(String str, int i16, int i17) {
        this.f233292d = str;
        this.f233293e = i16;
        this.f233294f = i17;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233292d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar != null) {
            qVar.f233280b = System.currentTimeMillis();
        }
        if (qVar != null) {
            qVar.f233286h = this.f233293e;
        }
        if (qVar == null) {
            return;
        }
        qVar.f233287i = this.f233294f;
    }
}
