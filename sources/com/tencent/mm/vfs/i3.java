package com.tencent.mm.vfs;

/* loaded from: classes5.dex */
public final class i3 implements e0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f199678a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f199679b;

    /* renamed from: c, reason: collision with root package name */
    public final long f199680c;

    /* renamed from: d, reason: collision with root package name */
    public long f199681d = 7 * 86400000;

    public i3(long j16, boolean z16) {
        this.f199678a = j16;
        this.f199679b = z16;
        this.f199680c = j16 * 2;
    }

    public final u b() {
        return this.f199679b ? new o3(this.f199678a, this.f199680c, this.f199681d) : new n3(this.f199678a, this.f199680c, this.f199681d);
    }
}
