package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class x5 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f189523b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189524c;

    public x5(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189524c = imageGalleryUI;
        this.f189522a = i8Var;
        this.f189523b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f189524c, this.f189522a, this.f189523b, 1, true);
    }
}
