package pt2;

import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330622d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(ImageCropUI imageCropUI) {
        super(0);
        this.f330622d = imageCropUI;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("ImageCropReport", "inc: 8", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1361L, 8, 1L);
        ImageCropUI imageCropUI = this.f330622d;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        imageCropUI.setResult(-2);
        imageCropUI.finish();
        return oh5.f0.f319900a;
    }
}
