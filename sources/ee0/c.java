package ee0;

import android.graphics.Bitmap;
import com.davemorrissey.labs.subscaleview.decoder.ImageDecodeResult;
import com.tencent.mm.graphics.ui.WxBaseImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c implements be0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ be0.b f220584a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxBaseImageView f220585b;

    public c(WxBaseImageView wxBaseImageView, be0.b bVar) {
        this.f220585b = wxBaseImageView;
        this.f220584a = bVar;
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoadError(ImageDecodeResult imageDecodeResult) {
        WxBaseImageView wxBaseImageView = this.f220585b;
        if (wxBaseImageView.f64227q != null) {
            wxBaseImageView.q(imageDecodeResult.errCode);
            wxBaseImageView.f64231u = true;
            wxBaseImageView.u();
        }
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onImageLoadError(imageDecodeResult);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onImageLoaded(Bitmap bitmap) {
        WxBaseImageView wxBaseImageView = this.f220585b;
        if (wxBaseImageView.f64219f != null && wxBaseImageView.f64227q != null && wxBaseImageView.f64229s) {
            wxBaseImageView.q(0);
            wxBaseImageView.f64231u = true;
            wxBaseImageView.u();
        }
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onImageLoaded(bitmap);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoadError(ImageDecodeResult imageDecodeResult) {
        WxBaseImageView wxBaseImageView = this.f220585b;
        if (wxBaseImageView.f64226p != null) {
            wxBaseImageView.s(imageDecodeResult.errCode);
            wxBaseImageView.f64230t = true;
            wxBaseImageView.u();
        }
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onPreviewLoadError(imageDecodeResult);
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewLoaded() {
        WxBaseImageView wxBaseImageView = this.f220585b;
        if (wxBaseImageView.f64219f != null && wxBaseImageView.f64226p != null && wxBaseImageView.f64228r) {
            wxBaseImageView.s(0);
            wxBaseImageView.f64226p.f210304h = 0;
            wxBaseImageView.f64230t = true;
            wxBaseImageView.u();
        }
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onPreviewLoaded();
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onPreviewReleased() {
        m2.j("MicroMsg.WxBaseImageView", "onPreviewReleased", null);
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onPreviewReleased();
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onReady() {
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onReady();
        }
    }

    @Override // com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView.OnImageEventListener
    public void onTileLoadError(ImageDecodeResult imageDecodeResult) {
        WxBaseImageView wxBaseImageView = this.f220585b;
        if (wxBaseImageView.f64227q != null) {
            wxBaseImageView.q(imageDecodeResult.errCode);
            wxBaseImageView.f64231u = true;
            wxBaseImageView.u();
        }
        be0.b bVar = this.f220584a;
        if (bVar != null) {
            bVar.onTileLoadError(imageDecodeResult);
        }
    }
}
