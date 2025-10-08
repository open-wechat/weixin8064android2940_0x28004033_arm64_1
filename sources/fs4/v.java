package fs4;

/* loaded from: classes14.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233298d;

    /* renamed from: e */
    public final /* synthetic */ int f233299e;

    public v(String str, int i16) {
        this.f233298d = str;
        this.f233299e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233298d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar != null) {
            qVar.f233288j = this.f233299e;
        }
        if (qVar == null) {
            return;
        }
        qVar.f233280b = System.currentTimeMillis();
    }
}
