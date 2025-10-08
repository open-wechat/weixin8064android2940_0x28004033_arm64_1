package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes3.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f190053d;

    public z0(b1 b1Var) {
        this.f190053d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ox4.d dVar = this.f190053d.f189867b.f190015d;
        if (dVar != null) {
            ((MediaHistoryGalleryUI) dVar).M6();
        }
    }
}
