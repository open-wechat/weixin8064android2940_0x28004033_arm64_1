package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f141405d;

    public z0(v0 v0Var) {
        this.f141405d = v0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v0 v0Var = this.f141405d;
        v0Var.f141365q1.postValue(v0Var.f141363p1);
    }
}
