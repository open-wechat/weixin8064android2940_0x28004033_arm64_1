package com.tencent.mm.ui.chatting.presenter;

import com.tencent.mm.ui.chatting.gallery.FinderFeedHistoryListUI;
import java.util.List;

/* loaded from: classes7.dex */
public final class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f189919d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f189920e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f189921f;

    public h0(k0 k0Var, List list, boolean z16) {
        this.f189919d = k0Var;
        this.f189920e = list;
        this.f189921f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k0 k0Var = this.f189919d;
        List list = this.f189920e;
        k0Var.f189944f = list;
        k0Var.f189945g = list;
        ox4.b bVar = k0Var.f189946h;
        if (bVar != null) {
            ((FinderFeedHistoryListUI) bVar).L6(this.f189921f, list);
        }
    }
}
