package pt2;

import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;

/* loaded from: classes3.dex */
public final class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ImageCropUI f330683d;

    public s(ImageCropUI imageCropUI) {
        this.f330683d = imageCropUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) throws Throwable {
        String strP6;
        kotlin.jvm.internal.o.g(it, "it");
        ImageCropUI imageCropUI = this.f330683d;
        if (!imageCropUI.A) {
            return true;
        }
        int iIntValue = ((Number) ((oh5.n) imageCropUI.f130085p).getValue()).intValue();
        if (iIntValue == 1) {
            ImageCropUI.K6(imageCropUI);
        } else if (iIntValue != 2) {
            if (iIntValue != 3) {
                if (iIntValue == 4) {
                    if (TextUtils.isEmpty(imageCropUI.P6())) {
                        strP6 = imageCropUI.O6();
                    } else {
                        byte[] bArrO = w6.O(imageCropUI.O6(), 0, -1);
                        w6.T(imageCropUI.P6(), bArrO, 0, bArrO.length);
                        strP6 = imageCropUI.P6();
                    }
                    kotlin.jvm.internal.o.d(strP6);
                    Intent intent = new Intent();
                    intent.putExtra("CropImage_Compress_Img", true);
                    intent.putExtra("CropImage_OutputPath", strP6);
                    intent.putExtra("from_source", imageCropUI.getIntent().getIntExtra("from_source", 0));
                    m2.j("ImageCropReport", "inc: 9", null);
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, 9, 1L);
                    imageCropUI.setResult(-1, intent);
                    imageCropUI.finish();
                }
            } else if (!imageCropUI.f130091v) {
                imageCropUI.f130091v = true;
                imageCropUI.S6();
                Intent intent2 = new Intent();
                kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
                h0Var.f292782d = "";
                ah0.v.J(null, new f0(imageCropUI, h0Var, intent2));
            }
        } else if (!imageCropUI.f130091v) {
            imageCropUI.f130091v = true;
            imageCropUI.S6();
            ah0.v.J(null, new c(imageCropUI));
        }
        return true;
    }
}
