package pt2;

import android.graphics.Matrix;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f330629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f330630e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WxMediaCropLayout f330631f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(Matrix matrix, s0 s0Var, WxMediaCropLayout wxMediaCropLayout) {
        super(1);
        this.f330629d = matrix;
        this.f330630e = s0Var;
        this.f330631f = wxMediaCropLayout;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        Matrix it = (Matrix) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Matrix matrix = this.f330629d;
        boolean zIsIdentity = matrix.isIdentity();
        WxMediaCropLayout wxMediaCropLayout = this.f330631f;
        s0 s0Var = this.f330630e;
        if (zIsIdentity) {
            m2.j("WxMediaCropLayout", "previousMatrix isIdentity", null);
            s0Var.f330688e.set(it);
            s0Var.f330690g.set(wxMediaCropLayout.getLayout().getContentCenterRect());
            s0Var.f330691h.set(wxMediaCropLayout.getLayout().getContentOriginalRect());
            z16 = false;
            float f16 = wxMediaCropLayout.getLayout().getContentViewScale()[0];
            s0Var.f330693j = wxMediaCropLayout.getLayout().getMaxScaleValue();
            s0Var.f330694k = wxMediaCropLayout.getLayout().getMinScaleValue();
        } else {
            m2.j("WxMediaCropLayout", "set previousMatrix", null);
            it.set(matrix);
            wxMediaCropLayout.getLayout().setMaxScaleValue(s0Var.f330693j);
            wxMediaCropLayout.getLayout().setMinScaleValue(s0Var.f330694k);
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
