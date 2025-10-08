package com.tencent.mm.pluginsdk.model;

/* loaded from: classes11.dex */
public class u2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f179163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v2 f179164e;

    public u2(v2 v2Var, Object obj) {
        this.f179164e = v2Var;
        this.f179163d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f179164e.f179171e.c(this.f179163d);
    }
}
