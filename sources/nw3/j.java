package nw3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f314893d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f314894e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(l lVar, Bitmap bitmap) {
        super(0);
        this.f314893d = lVar;
        this.f314894e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImagePath$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImagePath$2$1");
        l lVar = this.f314893d;
        lVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getSourceDecodeCallback", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        di5.l lVar2 = lVar.f314898b;
        SnsMethodCalculate.markEndTimeMs("getSourceDecodeCallback", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate");
        if (lVar2 != null) {
            lVar2.invoke(this.f314894e);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImagePath$2$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImagePath$2$1");
        return f0Var;
    }
}
