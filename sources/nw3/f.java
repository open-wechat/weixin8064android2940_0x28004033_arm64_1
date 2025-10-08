package nw3;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f314880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f314881e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f314882f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Bitmap bitmap, l lVar, Bitmap bitmap2) {
        super(0);
        this.f314880d = bitmap;
        this.f314881e = lVar;
        this.f314882f = bitmap2;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1$1");
        l lVar = this.f314881e;
        Bitmap bitmap = this.f314880d;
        if (bitmap != null) {
            lVar.b().setImageBitmap(bitmap);
        } else {
            lVar.b().setImageBitmap(this.f314882f);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1$1");
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.cover.preview.SnsCoverFadeDelegate$blurBitmap$1$1");
        return f0Var;
    }
}
