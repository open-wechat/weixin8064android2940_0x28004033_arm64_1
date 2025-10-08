package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class f6 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188906a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f188907b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188908c;

    public f6(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f188908c = imageGalleryUI;
        this.f188906a = i8Var;
        this.f188907b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f188908c, this.f188906a, this.f188907b, 1, true);
    }
}
