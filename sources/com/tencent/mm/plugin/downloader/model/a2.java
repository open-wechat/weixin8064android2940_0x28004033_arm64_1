package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class a2 implements ts1.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f91617a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91618b;

    public a2(PBool pBool, hx.z1 z1Var) {
        this.f91617a = pBool;
        this.f91618b = z1Var;
    }

    @Override // ts1.q
    public void a() {
        if (this.f91617a.value) {
            return;
        }
        this.f91618b.a("cancel", null);
    }
}
