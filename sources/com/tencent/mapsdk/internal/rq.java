package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class rq implements Comparable<rq> {

    /* renamed from: a, reason: collision with root package name */
    public final int f32682a;

    /* renamed from: b, reason: collision with root package name */
    public final int f32683b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32684c;

    public rq(int i16, int i17, int i18) {
        this.f32682a = i16;
        this.f32683b = i17;
        this.f32684c = i18;
    }

    private int a(rq rqVar) {
        return this.f32682a - rqVar.f32682a;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(rq rqVar) {
        return this.f32682a - rqVar.f32682a;
    }
}
