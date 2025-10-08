package rl0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public long f346839a;

    /* renamed from: b, reason: collision with root package name */
    public long f346840b;

    /* renamed from: c, reason: collision with root package name */
    public final String f346841c;

    /* renamed from: d, reason: collision with root package name */
    public long f346842d;

    public d(long j16, long j17, long j18, String str, long j19, int i16, i iVar) {
        j19 = (i16 & 16) != 0 ? 0L : j19;
        this.f346839a = j16;
        this.f346840b = j17;
        this.f346841c = str;
        this.f346842d = j19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f346839a == dVar.f346839a && this.f346840b == dVar.f346840b && o.b(this.f346841c, dVar.f346841c) && this.f346842d == dVar.f346842d;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.f346839a) * 31) + Long.hashCode(this.f346840b)) * 31) + Long.hashCode(1000L)) * 31;
        String str = this.f346841c;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.f346842d);
    }

    public String toString() {
        return "CameraAnalyseStruct(startTime=" + this.f346839a + ", count=" + this.f346840b + ", interval=1000, tag=" + this.f346841c + ", average=" + this.f346842d + ')';
    }
}
