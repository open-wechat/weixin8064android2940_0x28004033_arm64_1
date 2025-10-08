package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public class d7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e7 f188863d;

    public d7(e7 e7Var) {
        this.f188863d = e7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        e7 e7Var = this.f188863d;
        ImageGalleryUI imageGalleryUI = e7Var.f188885a.f188911f;
        int i16 = ImageGalleryUI.f188615m4;
        imageGalleryUI.r9();
        e7Var.f188885a.f188911f.T8();
        e7Var.f188885a.f188911f.e9(false);
        ImageGalleryUI imageGalleryUI2 = e7Var.f188885a.f188911f;
        imageGalleryUI2.K7();
        imageGalleryUI2.f188712z1.setVisibility(8);
        if (e7Var.f188885a.f188909d != null) {
            v40.w wVar = (v40.w) bv4.n0.c(v40.w.class);
            String strV0 = e7Var.f188885a.f188909d.V0();
            long msgId = e7Var.f188885a.f188909d.getMsgId();
            v40.a[] aVarArr = v40.a.f378199d;
            ((u40.u) wVar).Ca(strV0, msgId, 1);
        }
    }
}
