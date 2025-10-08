package com.tencent.mm.plugin.vlog.model;

/* loaded from: classes13.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public boolean f165721a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f165722b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f165723c;

    /* renamed from: d, reason: collision with root package name */
    public int f165724d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f165725e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f165726f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f165727g;

    public z(boolean z16, boolean z17, boolean z18, int i16, boolean z19, boolean z26, boolean z27, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 1) != 0 ? true : z16;
        z17 = (i17 & 2) != 0 ? true : z17;
        z18 = (i17 & 4) != 0 ? false : z18;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        z19 = (i17 & 16) != 0 ? false : z19;
        z26 = (i17 & 32) != 0 ? false : z26;
        z27 = (i17 & 64) != 0 ? false : z27;
        this.f165721a = z16;
        this.f165722b = z17;
        this.f165723c = z18;
        this.f165724d = i16;
        this.f165725e = z19;
        this.f165726f = z26;
        this.f165727g = z27;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f165721a == zVar.f165721a && this.f165722b == zVar.f165722b && this.f165723c == zVar.f165723c && this.f165724d == zVar.f165724d && this.f165725e == zVar.f165725e && this.f165726f == zVar.f165726f && this.f165727g == zVar.f165727g;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.f165721a) * 31) + Boolean.hashCode(this.f165722b)) * 31) + Boolean.hashCode(this.f165723c)) * 31) + Integer.hashCode(this.f165724d)) * 31) + Boolean.hashCode(this.f165725e)) * 31) + Boolean.hashCode(this.f165726f)) * 31) + Boolean.hashCode(this.f165727g);
    }

    public String toString() {
        return "ExportResult(success=" + this.f165721a + ", canRetry=" + this.f165722b + ", isCancel=" + this.f165723c + ", result=" + this.f165724d + ", videoSoft=" + this.f165725e + ", audioSoft=" + this.f165726f + ", parallelExport=" + this.f165727g + ')';
    }
}
