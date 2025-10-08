package com.tencent.maas.camstudio;

/* loaded from: classes5.dex */
public class MJAIGCRequestAsset {

    /* renamed from: a, reason: collision with root package name */
    public final MJAIGCServiceMediaFile f29353a;

    /* renamed from: b, reason: collision with root package name */
    public final MJAIGCAssetAnalysisResult f29354b;

    public MJAIGCRequestAsset(MJAIGCServiceMediaFile mJAIGCServiceMediaFile, MJAIGCAssetAnalysisResult mJAIGCAssetAnalysisResult) {
        this.f29353a = mJAIGCServiceMediaFile;
        this.f29354b = mJAIGCAssetAnalysisResult;
    }

    public String toString() {
        return "MJAIGCRequestAsset{mediaFile=" + this.f29353a + ", analysisResult=" + this.f29354b + '}';
    }
}
