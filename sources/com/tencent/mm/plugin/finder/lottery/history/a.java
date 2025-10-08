package com.tencent.mm.plugin.finder.lottery.history;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f113918d;

    public a(b bVar) {
        this.f113918d = bVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f113918d.getActivity().finish();
        return true;
    }
}
