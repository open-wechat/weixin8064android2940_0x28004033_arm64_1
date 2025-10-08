package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes3.dex */
public class p1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ u1 f189972d;

    public p1(u1 u1Var) {
        this.f189972d = u1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ox4.d dVar = this.f189972d.f190015d;
        if (dVar != null) {
            ((MediaHistoryGalleryUI) dVar).L6(R.string.fjx);
        }
    }
}
