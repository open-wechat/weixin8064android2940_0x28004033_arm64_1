package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class c7 implements com.tencent.mm.ui.widget.dialog.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188845a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f188846b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f188847c;

    public c7(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f188847c = imageGalleryUI;
        this.f188845a = i8Var;
        this.f188846b = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public void a() {
        ((u40.s) ((v40.v) bv4.n0.c(v40.v.class))).Ra(this.f188847c, this.f188845a, this.f188846b, 1, true);
    }
}
