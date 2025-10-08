package g11;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f235064d;

    /* renamed from: e */
    public final /* synthetic */ q f235065e;

    public m(q qVar, String str) {
        this.f235065e = qVar;
        this.f235064d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f235065e;
        p pVar = qVar.f235072h;
        if (pVar != null) {
            pVar.a(this.f235064d);
        }
        qVar.setVisibility(8);
    }
}
