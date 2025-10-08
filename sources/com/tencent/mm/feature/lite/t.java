package com.tencent.mm.feature.lite;

/* loaded from: classes12.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f63319e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i f63320f;

    public t(i iVar, i40.f0 f0Var, boolean z16) {
        this.f63320f = iVar;
        this.f63318d = f0Var;
        this.f63319e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        i.da(this.f63320f, this.f63318d, this.f63319e);
    }
}
