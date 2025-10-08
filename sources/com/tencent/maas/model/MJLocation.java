package com.tencent.maas.model;

import java.util.Objects;

/* loaded from: classes11.dex */
public class MJLocation {

    /* renamed from: a, reason: collision with root package name */
    public final float f29715a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29716b;

    public MJLocation(float f16, float f17) {
        this.f29715a = f16;
        this.f29716b = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MJLocation mJLocation = (MJLocation) obj;
        return Float.compare(mJLocation.f29715a, this.f29715a) == 0 && Float.compare(mJLocation.f29716b, this.f29716b) == 0;
    }

    public float getLatitude() {
        return this.f29716b;
    }

    public float getLongitude() {
        return this.f29715a;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf((int) (this.f29715a * 100.0f)), Integer.valueOf((int) (this.f29716b * 10.0f)));
    }
}
