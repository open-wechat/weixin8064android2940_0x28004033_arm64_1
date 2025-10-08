package fs4;

/* loaded from: classes14.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233300d;

    /* renamed from: e */
    public final /* synthetic */ int f233301e;

    public w(String str, int i16) {
        this.f233300d = str;
        this.f233301e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233300d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar != null) {
            qVar.f233283e = System.currentTimeMillis() - qVar.f233282d;
            qVar.f233289k = this.f233301e;
        }
    }
}
