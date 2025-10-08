package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.R;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.modelmulti.WxaInfo;

/* loaded from: classes3.dex */
public class i5 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f189021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189022b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f189023c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f189024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189025e;

    public i5(ImageGalleryUI imageGalleryUI, String str, com.tencent.mm.storage.i8 i8Var, String str2, int i16) {
        this.f189025e = imageGalleryUI;
        this.f189021a = str;
        this.f189022b = i8Var;
        this.f189023c = str2;
        this.f189024d = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        if (z16) {
            lq4.b.f299301a.a(this.f189021a, str, 0);
            d30.o0 o0Var = new d30.o0();
            o0Var.f207679a = 4;
            int i17 = ImageGalleryUI.f188615m4;
            ImageGalleryUI imageGalleryUI = this.f189025e;
            WxaInfo wxaInfoM8 = imageGalleryUI.M8();
            if (wxaInfoM8 != null) {
                o0Var.f207689k = wxaInfoM8.c();
            }
            SourceImgInfo sourceImgInfoK8 = imageGalleryUI.K8();
            if (sourceImgInfoK8 != null) {
                o0Var.f207690l = sourceImgInfoK8.b();
            }
            nt0.u6 u6Var = new nt0.u6();
            com.tencent.mm.storage.i8 i8Var = this.f189022b;
            u6Var.f314487b = i8Var.getMsgId();
            u6Var.f314488c = i8Var.V0();
            o0Var.f207693o = u6Var;
            b45.q0.a(this.f189021a, this.f189023c, this.f189024d, o0Var, u6Var, null, null, null);
            com.tencent.mm.ui.widget.snackbar.j.b(imageGalleryUI.getContext().getString(R.string.fw6), null, imageGalleryUI.getContext(), null, null);
        }
    }
}
