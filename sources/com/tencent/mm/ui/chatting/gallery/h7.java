package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class h7 implements h1 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188992a;

    /* renamed from: b */
    public final /* synthetic */ ImageGalleryUI f188993b;

    public h7(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var) {
        this.f188993b = imageGalleryUI;
        this.f188992a = i8Var;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.h1
    public void a() {
        this.f188993b.runOnUiThread(new g7(this));
    }
}
