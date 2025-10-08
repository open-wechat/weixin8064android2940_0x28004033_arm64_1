package nw3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ l f314883d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f314884e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, Bitmap bitmap) {
        super(1);
        this.f314883d = lVar;
        this.f314884e = bitmap;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1");
        ah0.v.V(new f((Bitmap) obj, this.f314883d, this.f314884e));
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1");
        return f0Var;
    }
}
