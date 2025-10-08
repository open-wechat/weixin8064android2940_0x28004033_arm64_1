package com.tencent.mm.plugin.vlog.model;

import com.tencent.tav.codec.MediaCodecAnalyse;
import com.tencent.tav.core.AssetParallelExportSession;

/* loaded from: classes13.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f165596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f165597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f165598f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f165599g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(kotlin.jvm.internal.h0 h0Var, n nVar, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        super(1);
        this.f165596d = h0Var;
        this.f165597e = nVar;
        this.f165598f = f0Var;
        this.f165599g = f0Var2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        AssetParallelExportSession assetParallelExportSession = (AssetParallelExportSession) this.f165596d.f292782d;
        if (assetParallelExportSession != null) {
            kotlin.jvm.internal.f0 f0Var = this.f165598f;
            int i16 = f0Var.f292775d;
            int iParallelSize = assetParallelExportSession.parallelSize();
            if (i16 < iParallelSize) {
                i16 = iParallelSize;
            }
            f0Var.f292775d = i16;
            kotlin.jvm.internal.f0 f0Var2 = this.f165599g;
            int i17 = f0Var2.f292775d;
            int iInstanceCount = MediaCodecAnalyse.INSTANCE.instanceCount();
            if (i17 < iInstanceCount) {
                i17 = iInstanceCount;
            }
            f0Var2.f292775d = i17;
        }
        di5.l lVar = this.f165597e.f165621k;
        if (lVar != null) {
            lVar.invoke(Float.valueOf(fFloatValue));
        }
        return oh5.f0.f319900a;
    }
}
