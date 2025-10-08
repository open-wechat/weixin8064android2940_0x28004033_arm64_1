package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes3.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f189857d;

    public a1(b1 b1Var) {
        this.f189857d = b1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ox4.d dVar = this.f189857d.f189867b.f190015d;
        if (dVar != null) {
            ((MediaHistoryGalleryUI) dVar).L6(R.string.fjx);
        }
    }
}
