package p43;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.davemorrissey.labs.subscaleview.view.ImageSource;
import com.tencent.mm.plugin.media.image.SwitchableImageContainer;
import com.tencent.mm.ui.base.WxImageView;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes3.dex */
public final class r extends q43.m {

    /* renamed from: a */
    public final /* synthetic */ SwitchableImageContainer f324385a;

    /* renamed from: b */
    public final /* synthetic */ q43.f f324386b;

    public r(SwitchableImageContainer switchableImageContainer, q43.f fVar) {
        this.f324385a = switchableImageContainer;
        this.f324386b = fVar;
    }

    @Override // q43.i
    public void a(q43.f param, q43.h result) {
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(param, "param");
        kotlin.jvm.internal.o.g(result, "result");
        SwitchableImageContainer switchableImageContainer = this.f324385a;
        if (result.f333069a == null) {
            int i16 = SwitchableImageContainer.f139785i;
            switchableImageContainer.h("onLoadFinish but bmp null", new Object[0]);
            return;
        }
        q43.f fVar = this.f324386b;
        String imgPath = fVar.c();
        switchableImageContainer.getClass();
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        try {
            Result.Companion companion = Result.INSTANCE;
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(imgPath, options);
            if (bitmapD != null) {
                bitmapD.recycle();
            }
            objM311constructorimpl = Result.m311constructorimpl(options);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        BitmapFactory.Options options2 = (BitmapFactory.Options) objM311constructorimpl;
        if (options2 == null) {
            switchableImageContainer.h("options null", new Object[0]);
            return;
        }
        ImageSource imageSourceUri = ImageSource.uri(fVar.b(q43.l.f333087i, q43.l.f333086h).c());
        switchableImageContainer.h("loadSampleInternal loadFile: ".concat(imgPath), new Object[0]);
        WxImageView sampleImageView = switchableImageContainer.getSampleImageView();
        WxImageView wxImageView = sampleImageView instanceof WxImageView ? sampleImageView : null;
        if (wxImageView != null) {
            wxImageView.setOrientation(com.tencent.mm.sdk.platformtools.l.a(imgPath));
            int i17 = options2.outWidth;
            int i18 = options2.outHeight;
            wxImageView.f64221h = i17;
            wxImageView.f64222i = i18;
            o oVar = switchableImageContainer.getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String();
            if (oVar != null) {
                oVar.q(options2.outWidth, options2.outHeight);
            }
            wxImageView.i();
            wxImageView.t(imgPath, imageSourceUri);
        }
    }
}
