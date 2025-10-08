package com.tencent.maas.speech;

/* loaded from: classes10.dex */
public class MJAsyncTTSSubmitRequestInfo {

    /* renamed from: a, reason: collision with root package name */
    public final String f29987a;

    /* renamed from: b, reason: collision with root package name */
    public final String f29988b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29989c;

    /* renamed from: d, reason: collision with root package name */
    public final float f29990d;

    /* renamed from: e, reason: collision with root package name */
    public final float f29991e;

    public MJAsyncTTSSubmitRequestInfo(String str, String str2, int i16, float f16, float f17) {
        this.f29987a = str;
        this.f29988b = str2;
        this.f29989c = i16;
        this.f29990d = f16;
        this.f29991e = f17;
    }

    public int getFormat() {
        return this.f29989c;
    }

    public String getModel() {
        return this.f29988b;
    }

    public float getSpeed() {
        return this.f29990d;
    }

    public String getText() {
        return this.f29987a;
    }

    public float getVolume() {
        return this.f29991e;
    }

    public String toString() {
        return "MJAsyncTTSSubmitRequestInfo{text='" + this.f29987a + "', model='" + this.f29988b + "', format=" + this.f29989c + ", speed=" + this.f29990d + ", volume=" + this.f29991e + '}';
    }
}
