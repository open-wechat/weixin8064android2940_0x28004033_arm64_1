package com.tencent.maas.camstudio;

/* loaded from: classes6.dex */
public class MJCamFilterDesc {

    /* renamed from: a, reason: collision with root package name */
    public final String f29386a;

    /* renamed from: b, reason: collision with root package name */
    public String f29387b;

    /* renamed from: c, reason: collision with root package name */
    public float f29388c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f29389d;

    public MJCamFilterDesc() {
        this.f29389d = false;
    }

    public String getFilterID() {
        return this.f29386a;
    }

    public float getIntensity() {
        return this.f29388c;
    }

    public String getLutImageFilePath() {
        return this.f29387b;
    }

    public boolean isFilterEnabled() {
        return this.f29389d;
    }

    public MJCamFilterDesc(String str, float f16) {
        this.f29389d = true;
        this.f29386a = str;
        this.f29388c = f16;
    }

    public MJCamFilterDesc(String str, float f16, boolean z16) {
        this.f29386a = str;
        this.f29388c = f16;
        this.f29389d = z16;
    }

    public MJCamFilterDesc(String str, String str2, float f16, boolean z16) {
        this.f29386a = str;
        this.f29387b = str2;
        this.f29388c = f16;
        this.f29389d = z16;
    }
}
