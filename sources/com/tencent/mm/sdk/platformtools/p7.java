package com.tencent.mm.sdk.platformtools;

/* loaded from: classes8.dex */
public class p7 {

    /* renamed from: a, reason: collision with root package name */
    public String f182425a;

    /* renamed from: b, reason: collision with root package name */
    public String f182426b;

    /* renamed from: c, reason: collision with root package name */
    public String f182427c;

    /* renamed from: d, reason: collision with root package name */
    public long f182428d;

    /* renamed from: e, reason: collision with root package name */
    public long f182429e;

    /* renamed from: f, reason: collision with root package name */
    public long f182430f;

    /* renamed from: g, reason: collision with root package name */
    public long f182431g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f182432h;

    public boolean equals(Object obj) {
        p7 p7Var = (p7) obj;
        if (this.f182431g != p7Var.f182431g) {
            return false;
        }
        long j16 = this.f182428d - p7Var.f182428d;
        long j17 = this.f182429e - p7Var.f182429e;
        long j18 = this.f182430f - p7Var.f182430f;
        return Math.abs(j16 - j17) <= 4 && Math.abs(j16 - j18) <= 4 && Math.abs(j17 - j18) <= 4;
    }

    public String toString() {
        return "{DevName=" + this.f182425a + ", MountDir=" + this.f182426b + ", FileSystem=" + this.f182427c + ", TotalBlocks=" + this.f182428d + ", FreeBlocks=" + this.f182429e + ", AvailableBlocks=" + this.f182430f + ", BlockSize=" + this.f182431g + ", Shared=false}";
    }
}
