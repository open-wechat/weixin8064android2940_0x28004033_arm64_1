package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.gallery.MediaHistoryGalleryUI;

/* loaded from: classes3.dex */
public class d1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e1 f189882d;

    public d1(e1 e1Var) {
        this.f189882d = e1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ox4.d dVar = this.f189882d.f189890b.f190015d;
        if (dVar != null) {
            ((MediaHistoryGalleryUI) dVar).L6(R.string.fjx);
        }
    }
}
