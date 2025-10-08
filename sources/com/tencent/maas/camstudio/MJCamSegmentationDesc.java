package com.tencent.maas.camstudio;

import com.tencent.maas.instamovie.base.asset.MJAssetInfo;

/* loaded from: classes6.dex */
public class MJCamSegmentationDesc {

    /* renamed from: a, reason: collision with root package name */
    public final u0 f29406a;

    /* renamed from: b, reason: collision with root package name */
    public final float f29407b;

    /* renamed from: c, reason: collision with root package name */
    public final MJAssetInfo f29408c;

    public MJCamSegmentationDesc(float f16) {
        this.f29406a = u0.BlurredContent;
        this.f29407b = f16;
        this.f29408c = null;
    }

    public MJAssetInfo getAssetInfo() {
        return this.f29408c;
    }

    public int getBackgroundTypeValue() {
        return this.f29406a.f29496d;
    }

    public float getBlurIntensity() {
        return this.f29407b;
    }

    public MJCamSegmentationDesc(MJAssetInfo mJAssetInfo) {
        this.f29406a = u0.Asset;
        this.f29407b = 3.0f;
        this.f29408c = mJAssetInfo;
    }

    public MJCamSegmentationDesc() {
        this.f29406a = u0.None;
        this.f29407b = 3.0f;
        this.f29408c = null;
    }
}
