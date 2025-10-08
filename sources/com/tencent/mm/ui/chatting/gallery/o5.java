package com.tencent.mm.ui.chatting.gallery;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public class o5 implements com.tencent.mm.ui.widget.dialog.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189213a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f189214b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f189215c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189216d;

    public o5(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16, ArrayList arrayList) {
        this.f189216d = imageGalleryUI;
        this.f189213a = i8Var;
        this.f189214b = i16;
        this.f189215c = arrayList;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public void onShow() {
        com.tencent.mm.storage.i8 i8Var = this.f189213a;
        if (i8Var.isVideo() || i8Var.L2()) {
            v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
            ImageGalleryUI imageGalleryUI = this.f189216d;
            ((u40.s) vVar).Fa(imageGalleryUI, this.f189213a, imageGalleryUI.R3, 1, this.f189214b, this.f189215c);
        }
        int i16 = ImageGalleryUI.f188615m4;
        ImageGalleryUI imageGalleryUI2 = this.f189216d;
        imageGalleryUI2.s8(true);
        if ((!i8Var.L2() || imageGalleryUI2.Z2) && (!i8Var.isVideo() || imageGalleryUI2.f188618a3)) {
            return;
        }
        ((x60.g) ((bs.x) bv4.n0.c(bs.x.class))).ga(imageGalleryUI2.f188621b3);
    }
}
