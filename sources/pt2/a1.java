package pt2;

import android.graphics.RectF;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxMediaCropLayout f330615d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f330616e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f330617f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(WxMediaCropLayout wxMediaCropLayout, t0 t0Var, long j16, String str) {
        super(2);
        this.f330615d = wxMediaCropLayout;
        this.f330616e = j16;
        this.f330617f = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        WxMediaCropLayout wxMediaCropLayout = this.f330615d;
        wxMediaCropLayout.getMediaWH()[0] = iIntValue;
        wxMediaCropLayout.getMediaWH()[1] = iIntValue2;
        return WxMediaCropLayout.d(wxMediaCropLayout, wxMediaCropLayout.getImageView(), iIntValue, iIntValue2, new RectF(wxMediaCropLayout.f130112i), this.f330616e, this.f330617f, 2);
    }
}
