package fk;

/* loaded from: classes8.dex */
public final /* synthetic */ class q0$$a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f230080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f230081e;

    public /* synthetic */ q0$$a(q0 q0Var, String str) {
        this.f230080d = q0Var;
        this.f230081e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q0 q0Var = this.f230080d;
        if (q0Var.f230078h != null) {
            com.tencent.mm.sdk.platformtools.m2.j(q0Var.f230071a, "hangOriginConsoleOnKey, restore Inspector console", null);
            q0Var.e().getGlobalObject().add(this.f230081e, q0Var.f230078h);
        }
    }
}
