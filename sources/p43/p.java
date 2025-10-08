package p43;

import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;

/* loaded from: classes3.dex */
public final class p implements be0.b {

    /* renamed from: a */
    public final /* synthetic */ SwitchableImageContainer f324380a;

    /* renamed from: b */
    public final /* synthetic */ String f324381b;

    /* renamed from: c */
    public final /* synthetic */ q43.f f324382c;

    /* renamed from: d */
    public final /* synthetic */ q43.f f324383d;

    public p(SwitchableImageContainer switchableImageContainer, String str, q43.f fVar, q43.f fVar2) {
        this.f324380a = switchableImageContainer;
        this.f324381b = str;
        this.f324382c = fVar;
        this.f324383d = fVar2;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult result) {
        q43.f fVar = this.f324382c;
        kotlin.jvm.internal.o.g(result, "result");
        Integer numValueOf = Integer.valueOf(result.errCode);
        String errMsg = result.errMsg;
        kotlin.jvm.internal.o.f(errMsg, "errMsg");
        Object[] objArr = {numValueOf, errMsg};
        int i16 = SwitchableImageContainer.f139785i;
        SwitchableImageContainer switchableImageContainer = this.f324380a;
        switchableImageContainer.h("onImageLoadError errCode: %d, errMsg: %s", objArr);
        oa5.b.a(result.errCode);
        try {
            switchableImageContainer.i("tryLoadBitmap after big image load error, default imgPath: " + fVar.c(), new Object[0]);
            q43.c cVar = switchableImageContainer.innerLoader;
            if (cVar != null) {
                cVar.a(fVar, new q(switchableImageContainer));
            }
        } catch (Exception e16) {
            switchableImageContainer.h("tryLoadBitmap exception", e16);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        Object[] objArr = {this.f324381b};
        int i16 = SwitchableImageContainer.f139785i;
        SwitchableImageContainer switchableImageContainer = this.f324380a;
        switchableImageContainer.i("onImageLoaded cache bitmap, cacheImagePath: %s", objArr);
        switchableImageContainer.j(true, false);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(ImageDecodeResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        Integer numValueOf = Integer.valueOf(result.errCode);
        String errMsg = result.errMsg;
        kotlin.jvm.internal.o.f(errMsg, "errMsg");
        Object[] objArr = {numValueOf, errMsg};
        int i16 = SwitchableImageContainer.f139785i;
        this.f324380a.h("onPreviewLoadError errCode: %d, errMsg: %s", objArr);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoaded() {
        int i16 = SwitchableImageContainer.f139785i;
        this.f324380a.i("onPreviewLoaded", new Object[0]);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewReleased() {
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onReady() {
        int i16 = SwitchableImageContainer.f139785i;
        SwitchableImageContainer switchableImageContainer = this.f324380a;
        switchableImageContainer.i("onReady", new Object[0]);
        switchableImageContainer.j(true, false);
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(ImageDecodeResult result) {
        kotlin.jvm.internal.o.g(result, "result");
        Integer numValueOf = Integer.valueOf(result.errCode);
        String errMsg = result.errMsg;
        kotlin.jvm.internal.o.f(errMsg, "errMsg");
        Object[] objArr = {numValueOf, errMsg};
        int i16 = SwitchableImageContainer.f139785i;
        SwitchableImageContainer switchableImageContainer = this.f324380a;
        switchableImageContainer.h("onTileLoadError errCode: %d, errMsg: %s", objArr);
        o oVar = switchableImageContainer.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
        if (oVar != null) {
            oVar.r(this.f324383d);
        }
    }
}
