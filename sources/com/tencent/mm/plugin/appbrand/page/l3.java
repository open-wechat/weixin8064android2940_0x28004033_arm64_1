package com.tencent.mm.plugin.appbrand.page;

import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class l3 implements Callable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f81726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qd f81727e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g3 f81728f;

    public l3(g3 g3Var, String str, qd qdVar) {
        this.f81728f = g3Var;
        this.f81726d = str;
        this.f81727e = qdVar;
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        return this.f81728f.j(this.f81726d, this.f81727e);
    }
}
