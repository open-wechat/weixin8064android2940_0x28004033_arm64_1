package pt2;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.gallery.picker.view.ImageCropUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f330645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageCropUI f330646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.gif.b f330647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.p f330648g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(ImageView imageView, ImageCropUI imageCropUI, com.tencent.mm.plugin.gif.b bVar, di5.p pVar) {
        super(0);
        this.f330645d = imageView;
        this.f330646e = imageCropUI;
        this.f330647f = bVar;
        this.f330648g = pVar;
    }

    @Override // di5.a
    public Object invoke() {
        ImageCropUI imageCropUI = this.f330646e;
        r3 r3Var = imageCropUI.f130089t;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        imageCropUI.A = true;
        com.tencent.mm.plugin.gif.b bVar = this.f330647f;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(bVar.getIntrinsicWidth(), bVar.getIntrinsicHeight());
        ImageView imageView = this.f330645d;
        imageView.setLayoutParams(layoutParams);
        imageView.setImageDrawable(bVar);
        this.f330648g.invoke(Integer.valueOf(bVar.getIntrinsicWidth()), Integer.valueOf(bVar.getIntrinsicHeight()));
        return oh5.f0.f319900a;
    }
}
