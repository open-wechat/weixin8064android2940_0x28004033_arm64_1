package pt2;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ImageCropUI imageCropUI) {
        super(2);
        this.f330638d = imageCropUI;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        y10.o0 result = (y10.o0) obj2;
        kotlin.jvm.internal.o.g(result, "result");
        ImageCropUI imageCropUI = this.f330638d;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (zBooleanValue) {
            m2.j("ImageCropReport", "inc: 9", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, 9, 1L);
            Intent intent = new Intent();
            intent.putExtra("CropImage_OutputPath", result.f428724b);
            imageCropUI.setResult(-1, intent);
            m2.j("MicroMsg.AvatarCropUI", "finish avatar/cover crop", null);
            imageCropUI.finish();
        } else {
            m2.j("ImageCropReport", "inc: 8", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, 8, 1L);
            imageCropUI.setResult(-1);
            m2.e("MicroMsg.AvatarCropUI", "avatar/cover crop error", null);
            imageCropUI.finish();
        }
        return oh5.f0.f319900a;
    }
}
