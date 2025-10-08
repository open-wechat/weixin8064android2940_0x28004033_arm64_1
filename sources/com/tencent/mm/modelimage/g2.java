package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class g2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f66922d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d30.l0 f66923e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f66924f;

    public g2(m2 m2Var, String str, d30.l0 l0Var) {
        this.f66924f = m2Var;
        this.f66922d = str;
        this.f66923e = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66924f.b(this.f66922d, this.f66923e);
    }
}
