package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class f2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f66907d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f66908e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d30.l0 f66909f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m2 f66910g;

    public f2(m2 m2Var, String str, String str2, d30.l0 l0Var) {
        this.f66910g = m2Var;
        this.f66907d = str;
        this.f66908e = str2;
        this.f66909f = l0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f66910g.d(this.f66907d, this.f66908e, this.f66909f);
    }
}
