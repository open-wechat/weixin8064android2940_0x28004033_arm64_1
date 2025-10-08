package fs4;

/* loaded from: classes14.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233302d;

    public x(String str) {
        this.f233302d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233302d;
        d0.c(d0Var, str);
        q qVar = (q) d0.f233202b.get(str);
        if (qVar == null) {
            return;
        }
        qVar.f233282d = System.currentTimeMillis();
    }
}
