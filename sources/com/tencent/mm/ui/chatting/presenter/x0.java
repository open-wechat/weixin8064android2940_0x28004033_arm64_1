package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes3.dex */
public class x0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f190042d;

    public x0(y0 y0Var) {
        this.f190042d = y0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ox4.d dVar = this.f190042d.f190046e.f190015d;
        if (dVar != null) {
            ((MediaHistoryGalleryUI) dVar).M6();
        }
    }
}
