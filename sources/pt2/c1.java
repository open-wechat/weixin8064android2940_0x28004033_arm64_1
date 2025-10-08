package pt2;

import android.graphics.RectF;
import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class c1 implements cj3.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxMediaCropLayout f330623a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f330624b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s0 f330625c;

    public c1(WxMediaCropLayout wxMediaCropLayout, long j16, s0 s0Var) {
        this.f330623a = wxMediaCropLayout;
        this.f330624b = j16;
        this.f330625c = s0Var;
    }

    @Override // cj3.n
    public void b(RectF rectF) {
        kotlin.jvm.internal.o.g(rectF, "rectF");
        int i16 = WxMediaCropLayout.f130106u;
        WxMediaCropLayout wxMediaCropLayout = this.f330623a;
        long j16 = wxMediaCropLayout.lockCropMediaId;
        if (j16 == this.f330624b || j16 == 0) {
            wxMediaCropLayout.f130112i.set(rectF);
        }
        rectF.round(this.f330625c.f330689f);
        wxMediaCropLayout.getLayout().x(rectF, false);
    }

    @Override // cj3.n
    public void c(boolean z16) {
    }
}
