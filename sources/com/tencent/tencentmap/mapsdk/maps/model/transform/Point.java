package com.tencent.tencentmap.mapsdk.maps.model.transform;

/* loaded from: classes11.dex */
public class Point {

    /* renamed from: x, reason: collision with root package name */
    public final double f201983x;

    /* renamed from: y, reason: collision with root package name */
    public final double f201984y;

    public Point(double d16, double d17) {
        this.f201983x = d16;
        this.f201984y = d17;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Point)) {
            return false;
        }
        Point point = (Point) obj;
        return this.f201983x == point.f201983x && this.f201984y == point.f201984y;
    }

    public String toString() {
        return "Point{x=" + this.f201983x + ", y=" + this.f201984y + '}';
    }
}
