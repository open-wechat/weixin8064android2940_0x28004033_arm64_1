package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.GridLayoutManager;

/* loaded from: classes9.dex */
public final class qb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListUIC f127497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f127498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f127499f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f127500g;

    public qb(FinderEmojiListUIC finderEmojiListUIC, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, int i16) {
        this.f127497d = finderEmojiListUIC;
        this.f127498e = f0Var;
        this.f127499f = f0Var2;
        this.f127500g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f127498e.f292775d;
        int i17 = this.f127499f.f292775d;
        FinderEmojiListUIC finderEmojiListUIC = this.f127497d;
        if (finderEmojiListUIC.f125520y) {
            return;
        }
        nb nbVar = new nb(i17, i16, this.f127500g, finderEmojiListUIC.getContext());
        nbVar.f7684a = i16;
        GridLayoutManager gridLayoutManager = finderEmojiListUIC.A;
        if (gridLayoutManager != null) {
            gridLayoutManager.startSmoothScroll(nbVar);
        }
        finderEmojiListUIC.f125520y = true;
    }
}
