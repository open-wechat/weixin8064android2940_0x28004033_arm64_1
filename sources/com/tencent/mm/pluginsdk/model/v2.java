package com.tencent.mm.pluginsdk.model;

/* loaded from: classes11.dex */
public class v2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object[] f179170d;

    /* renamed from: e */
    public final /* synthetic */ x2 f179171e;

    public v2(x2 x2Var, Object[] objArr) {
        this.f179171e = x2Var;
        this.f179170d = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = this.f179170d;
        x2 x2Var = this.f179171e;
        x2Var.f179179b.post(new u2(this, x2Var.a(objArr)));
    }
}
