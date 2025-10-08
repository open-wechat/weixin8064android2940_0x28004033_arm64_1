package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.pointers.PBool;

/* loaded from: classes9.dex */
public class y1 implements ts1.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PBool f91842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ os1.a f91843b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f91844c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hx.z1 f91845d;

    public y1(PBool pBool, os1.a aVar, boolean z16, hx.z1 z1Var) {
        this.f91842a = pBool;
        this.f91843b = aVar;
        this.f91844c = z16;
        this.f91845d = z1Var;
    }

    @Override // ts1.q
    public void a() {
        this.f91842a.value = true;
        j1.g(this.f91843b, false, this.f91844c, false, this.f91845d);
    }
}
