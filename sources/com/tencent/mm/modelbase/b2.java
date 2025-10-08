package com.tencent.mm.modelbase;

/* loaded from: classes10.dex */
public class b2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f66484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f66485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f66486f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f66487g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1 f66488h;

    public b2(s1 s1Var, n1 n1Var, int i16, int i17, int i18) {
        this.f66488h = s1Var;
        this.f66484d = n1Var;
        this.f66485e = i16;
        this.f66486f = i17;
        this.f66487g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        n1 n1Var = this.f66484d;
        n1Var.trackState().g(220);
        this.f66488h.j(n1Var, this.f66485e, this.f66486f, this.f66487g);
    }

    public String toString() {
        return super.toString() + "|doSceneImp_" + this.f66484d + "_type=" + this.f66485e;
    }
}
