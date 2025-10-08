package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class tu implements ol {

    /* renamed from: a, reason: collision with root package name */
    private oq f33665a;

    /* renamed from: b, reason: collision with root package name */
    private tz f33666b;

    /* renamed from: c, reason: collision with root package name */
    private om f33667c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f33668d;

    public tu(tr trVar, String str) {
        this.f33666b = trVar;
        this.f33665a = new tx(trVar.I(), str);
        this.f33667c = new tv(trVar.I(), str);
    }

    @Override // com.tencent.mapsdk.internal.ol
    public final boolean a() {
        return this.f33668d;
    }

    @Override // com.tencent.mapsdk.internal.ol
    public final void b() {
        this.f33668d = true;
    }

    @Override // com.tencent.mapsdk.internal.ol
    public final oq c() {
        return this.f33665a;
    }

    @Override // com.tencent.mapsdk.internal.ol
    public final lu d() {
        return new tt(this.f33666b);
    }

    @Override // com.tencent.mapsdk.internal.ol
    public final om e() {
        return this.f33667c;
    }
}
