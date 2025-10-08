package com.tencent.maas.moviecomposing.layout;

import java.util.Objects;

/* loaded from: classes12.dex */
public class OffsetRange {

    /* renamed from: a, reason: collision with root package name */
    public final double f29956a;

    /* renamed from: b, reason: collision with root package name */
    public final double f29957b;

    public OffsetRange(double d16, double d17) {
        this.f29956a = d16;
        this.f29957b = d17;
    }

    public static OffsetRange c() {
        return new OffsetRange(0.0d, 0.0d);
    }

    public boolean a() {
        return Double.compare(this.f29956a, 0.0d) == 0 && Double.compare(this.f29957b, 0.0d) == 0;
    }

    public OffsetRange b() {
        double d16 = this.f29956a;
        double d17 = 0.0d;
        if (Double.isNaN(d16)) {
            d16 = 0.0d;
        }
        double d18 = this.f29957b;
        if (!Double.isNaN(d18) && d18 >= 0.0d) {
            d17 = d18;
        }
        return new OffsetRange(d16, d17);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        OffsetRange offsetRange = (OffsetRange) obj;
        return Double.compare(offsetRange.f29956a, this.f29956a) == 0 && Double.compare(offsetRange.f29957b, this.f29957b) == 0;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f29956a), Double.valueOf(this.f29957b));
    }

    public String toString() {
        return "OffsetRange{location=" + this.f29956a + ", length=" + this.f29957b + '}';
    }
}
