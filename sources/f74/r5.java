package f74;

import gf5.jx;

/* loaded from: classes9.dex */
public final class r5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b6 f226939d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f226940e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx f226941f;

    public r5(b6 b6Var, int i16, jx jxVar) {
        this.f226939d = b6Var;
        this.f226940e = i16;
        this.f226941f = jxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f226939d.aa(this.f226940e, null, null, this.f226941f);
    }
}
