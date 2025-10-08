package d6;

import t5.x0;

/* loaded from: classes11.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final u5.w f208253d;

    /* renamed from: e, reason: collision with root package name */
    public final String f208254e;

    /* renamed from: f, reason: collision with root package name */
    public final x0 f208255f;

    public m(u5.w wVar, String str, x0 x0Var) {
        this.f208253d = wVar;
        this.f208254e = str;
        this.f208255f = x0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f208253d.f369969f.f(this.f208254e, this.f208255f);
    }
}
