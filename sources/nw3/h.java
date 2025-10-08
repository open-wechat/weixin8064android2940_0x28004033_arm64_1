package nw3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f314885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f314886e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(l lVar, Bitmap bitmap) {
        super(0);
        this.f314885d = lVar;
        this.f314886e = bitmap;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImageBitmapWithFade$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImageBitmapWithFade$1");
        this.f314885d.b().setImageBitmap(this.f314886e);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImageBitmapWithFade$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$setImageBitmapWithFade$1");
        return f0Var;
    }
}
