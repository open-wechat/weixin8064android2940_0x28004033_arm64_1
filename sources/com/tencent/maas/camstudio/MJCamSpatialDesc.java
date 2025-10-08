package com.tencent.maas.camstudio;

import com.tencent.maas.base.Vec2;

/* loaded from: classes12.dex */
public class MJCamSpatialDesc {

    /* renamed from: a, reason: collision with root package name */
    public final Vec2 f29411a;

    /* renamed from: b, reason: collision with root package name */
    public com.tencent.maas.moviecomposing.d f29412b;

    /* renamed from: c, reason: collision with root package name */
    public zf.b f29413c;

    /* renamed from: d, reason: collision with root package name */
    public zf.a f29414d;

    /* renamed from: e, reason: collision with root package name */
    public float f29415e;

    /* renamed from: f, reason: collision with root package name */
    public Vec2 f29416f;

    public MJCamSpatialDesc(Vec2 vec2, com.tencent.maas.moviecomposing.d dVar, zf.b bVar, zf.a aVar, float f16, Vec2 vec22) {
        this.f29411a = vec2;
        this.f29412b = dVar;
        this.f29413c = bVar;
        this.f29414d = aVar;
        this.f29415e = f16;
        this.f29416f = vec22;
    }

    public zf.a getFlipMode() {
        return this.f29414d;
    }

    public int getFlipModeValue() {
        return this.f29414d.f444473d;
    }

    public Vec2 getPosition() {
        return this.f29416f;
    }

    public zf.b getRotationMode() {
        return this.f29413c;
    }

    public int getRotationModeValue() {
        return this.f29413c.f444479d;
    }

    public float getScale() {
        return this.f29415e;
    }

    public com.tencent.maas.moviecomposing.d getScaleMode() {
        return this.f29412b;
    }

    public int getScaleModeValue() {
        return this.f29412b.f29930d;
    }

    public Vec2 getViewPointSize() {
        return this.f29411a;
    }

    public String toString() {
        return "MJCamSpatialDesc{viewPointSize=" + this.f29411a + ", scaleMode=" + this.f29412b + ", rotationMode=" + this.f29413c + ", flipMode=" + this.f29414d + ", scale=" + this.f29415e + ", position=" + this.f29416f + '}';
    }

    public MJCamSpatialDesc(Vec2 vec2, int i16, int i17, int i18, float f16, Vec2 vec22) {
        com.tencent.maas.moviecomposing.d dVar;
        zf.b bVar;
        zf.a aVar;
        this.f29411a = vec2;
        com.tencent.maas.moviecomposing.d[] dVarArrValues = com.tencent.maas.moviecomposing.d.values();
        int length = dVarArrValues.length;
        int i19 = 0;
        int i26 = 0;
        while (true) {
            if (i26 < length) {
                dVar = dVarArrValues[i26];
                if (dVar.f29930d == i16) {
                    break;
                } else {
                    i26++;
                }
            } else {
                dVar = com.tencent.maas.moviecomposing.d.None;
                break;
            }
        }
        this.f29412b = dVar;
        zf.b[] bVarArrValues = zf.b.values();
        int length2 = bVarArrValues.length;
        int i27 = 0;
        while (true) {
            if (i27 < length2) {
                bVar = bVarArrValues[i27];
                if (bVar.f444479d == i17) {
                    break;
                } else {
                    i27++;
                }
            } else {
                bVar = zf.b.None;
                break;
            }
        }
        this.f29413c = bVar;
        zf.a[] aVarArrValues = zf.a.values();
        int length3 = aVarArrValues.length;
        while (true) {
            if (i19 < length3) {
                aVar = aVarArrValues[i19];
                if (aVar.f444473d == i18) {
                    break;
                } else {
                    i19++;
                }
            } else {
                aVar = zf.a.None;
                break;
            }
        }
        this.f29414d = aVar;
        this.f29415e = f16;
        this.f29416f = vec22;
    }
}
