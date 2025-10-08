package pt2;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330633d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Intent f330634e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f330635f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(ImageCropUI imageCropUI, Intent intent, kotlin.jvm.internal.h0 h0Var) {
        super(0);
        this.f330633d = imageCropUI;
        this.f330634e = intent;
        this.f330635f = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ImageCropUI imageCropUI = this.f330633d;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        String str = imageCropUI.P6() + ((String) this.f330635f.f292782d);
        Intent intent = this.f330634e;
        intent.putExtra("CropImage_OutputPath", str);
        imageCropUI.setResult(-1, intent);
        m2.j("MicroMsg.AvatarCropUI", "finish emoji crop", null);
        imageCropUI.finish();
        return oh5.f0.f319900a;
    }
}
