package bh3;

/* loaded from: classes6.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f16134d;

    /* renamed from: e */
    public final /* synthetic */ w2 f16135e;

    public v2(w2 w2Var, String str) {
        this.f16135e = w2Var;
        this.f16134d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f16135e.f16141a, this.f16134d, 0).show();
    }
}
