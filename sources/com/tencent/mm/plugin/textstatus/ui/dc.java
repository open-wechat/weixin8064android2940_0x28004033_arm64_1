package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public final class dc implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusLikeListFragment f163883d;

    public dc(TextStatusLikeListFragment textStatusLikeListFragment) {
        this.f163883d = textStatusLikeListFragment;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        TextStatusLikeListFragment textStatusLikeListFragment = this.f163883d;
        tw4.e1.t(textStatusLikeListFragment.getContext(), textStatusLikeListFragment.getString(R.string.jcq), "", new cc(textStatusLikeListFragment), null);
        return true;
    }
}
