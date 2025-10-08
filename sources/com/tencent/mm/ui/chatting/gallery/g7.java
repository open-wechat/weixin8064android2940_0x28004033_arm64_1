package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f188947d;

    public g7(h7 h7Var) {
        this.f188947d = h7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h7 h7Var = this.f188947d;
        ImageGalleryUI imageGalleryUI = h7Var.f188993b;
        int i16 = ImageGalleryUI.f188615m4;
        imageGalleryUI.r9();
        h7Var.f188993b.T8();
        h7Var.f188993b.e9(false);
        ImageGalleryUI imageGalleryUI2 = h7Var.f188993b;
        imageGalleryUI2.K7();
        imageGalleryUI2.f188712z1.setVisibility(8);
        if (h7Var.f188992a != null) {
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            String strV0 = h7Var.f188992a.V0();
            long msgId = h7Var.f188992a.getMsgId();
            v40.a[] aVarArr = v40.a.f378199d;
            ((u40.u) wVar).Ca(strV0, msgId, 1);
        }
    }
}
