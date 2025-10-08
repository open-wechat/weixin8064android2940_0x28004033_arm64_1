package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class zy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f105474d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gz f105475e;

    public zy(RecyclerView recyclerView, gz gzVar) {
        this.f105474d = recyclerView;
        this.f105475e = gzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        androidx.recyclerview.widget.k2 itemAnimator;
        RecyclerView recyclerView = this.f105474d;
        int childCount = recyclerView.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            recyclerView.getChildAt(i16).setTranslationY(0.0f);
        }
        this.f105475e.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.TimelineViewCallback", "checkResetItemAnimator: " + recyclerView.getItemAnimator() + ' ', null);
        if ((recyclerView.getItemAnimator() instanceof w32.h) && (itemAnimator = recyclerView.getItemAnimator()) != null) {
            itemAnimator.k();
        }
        recyclerView.setItemAnimator(new androidx.recyclerview.widget.z());
    }
}
