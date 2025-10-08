package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class j6 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189048a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f189049b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189050c;

    public j6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189050c = imageGalleryUI;
        this.f189048a = i8Var;
        this.f189049b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f189050c, this.f189048a, this.f189049b, 1, true);
    }
}
