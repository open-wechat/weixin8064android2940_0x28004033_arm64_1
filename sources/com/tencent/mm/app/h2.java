package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class h2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f50831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j2 f50832e;

    public h2(j2 j2Var, String str) {
        this.f50832e = j2Var;
        this.f50831d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f50832e.f50871d.onAppForeground(this.f50831d);
    }
}
