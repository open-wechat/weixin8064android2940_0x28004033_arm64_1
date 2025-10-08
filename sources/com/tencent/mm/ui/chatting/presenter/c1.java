package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes3.dex */
public class c1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e1 f189876d;

    public c1(e1 e1Var) {
        this.f189876d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ox4.d dVar = this.f189876d.f189890b.f190015d;
        if (dVar != null) {
            ((MediaHistoryGalleryUI) dVar).M6();
        }
    }
}
