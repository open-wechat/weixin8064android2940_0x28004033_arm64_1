package com.tencent.mm.plugin.finder.lottery.history;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ d f113920d;

    public c(d dVar) {
        this.f113920d = dVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f113920d.getActivity().finish();
        return true;
    }
}
