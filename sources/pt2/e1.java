package pt2;

import com.tencent.mm.plugin.gallery.picker.view.WxMediaCropLayout;

/* loaded from: classes3.dex */
public final class e1 implements j55.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s0 f330636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WxMediaCropLayout f330637b;

    public e1(s0 s0Var, WxMediaCropLayout wxMediaCropLayout) {
        this.f330636a = s0Var;
        this.f330637b = wxMediaCropLayout;
    }

    @Override // j55.h
    public void onChange() {
        this.f330636a.f330692i.set(this.f330637b.getLayout().getContentRect());
    }
}
