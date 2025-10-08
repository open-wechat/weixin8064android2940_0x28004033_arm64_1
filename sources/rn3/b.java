package rn3;

import android.graphics.PointF;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import tw4.f0;

/* loaded from: classes14.dex */
public abstract class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public View f347572a;

    /* renamed from: b, reason: collision with root package name */
    public c f347573b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rn3.e
    public void e(c animationInfo) {
        o.g(animationInfo, "animationInfo");
        this.f347573b = animationInfo;
        View view = animationInfo.f347574a;
        this.f347572a = view;
        if (view instanceof f0) {
            o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            f0 f0Var = (f0) view;
            PointF imageViewMatrixScale = f0Var.getImageViewMatrixScale();
            PointF imageViewMatrixTranslation = f0Var.getImageViewMatrixTranslation();
            d dVar = animationInfo.f347578e;
            dVar.f347580a.set(imageViewMatrixScale != null ? imageViewMatrixScale.x : 1.0f, imageViewMatrixScale != null ? imageViewMatrixScale.y : 1.0f);
            dVar.f347581b.set(imageViewMatrixTranslation != null ? imageViewMatrixTranslation.x : 0.0f, imageViewMatrixTranslation != null ? imageViewMatrixTranslation.y : 0.0f);
            m2.j("MicroMsg.BaseOCRImageAnimator", "onShowStart start scale: %s, translation: %s", dVar.f347580a, dVar.f347581b);
            int imageWidth = f0Var.getImageWidth();
            int imageHeight = f0Var.getImageHeight();
            PointF pointF = animationInfo.f347577d;
            float f16 = pointF.x;
            float f17 = pointF.y;
            float f18 = imageWidth;
            float f19 = imageHeight;
            float f26 = (f18 * 1.0f) / f19;
            float f27 = f16 * 1.0f;
            float f28 = f27 / f17;
            d dVar2 = animationInfo.f347579f;
            if (f26 > f28) {
                animationInfo.f347575b = false;
                PointF pointF2 = dVar2.f347580a;
                float f29 = f27 / f18;
                pointF2.x = f29;
                pointF2.y = f29;
                PointF pointF3 = dVar2.f347581b;
                pointF3.x = 0.0f;
                pointF3.y = (f17 - (f29 * f19)) / 2.0f;
            } else {
                animationInfo.f347575b = true;
                PointF pointF4 = dVar2.f347580a;
                float f36 = (f17 * 1.0f) / f19;
                pointF4.x = f36;
                pointF4.y = f36;
                PointF pointF5 = dVar2.f347581b;
                pointF5.x = (f16 - (f36 * f18)) / 2.0f;
                pointF5.y = 0.0f;
            }
            m2.j("MicroMsg.BaseOCRImageAnimator", "onShowStart target scale: %s, translation: %s, isLongImage: %b", dVar2.f347580a, dVar2.f347581b, Boolean.valueOf(animationInfo.f347575b));
        }
    }
}
