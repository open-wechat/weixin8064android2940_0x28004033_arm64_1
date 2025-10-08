package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.ui.chatting.gallery.FinderFeedHistoryListUI;
import java.util.List;

/* loaded from: classes7.dex */
public final class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f189888d;

    public e0(k0 k0Var) {
        this.f189888d = k0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ox4.b bVar;
        k0 k0Var = this.f189888d;
        List list = k0Var.f189944f;
        if (list == null || (bVar = k0Var.f189946h) == null) {
            return;
        }
        ((FinderFeedHistoryListUI) bVar).L6(false, list);
    }
}
