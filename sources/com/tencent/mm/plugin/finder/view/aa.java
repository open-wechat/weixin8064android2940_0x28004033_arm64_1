package com.tencent.mm.plugin.finder.view;

import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public final class aa implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderGridGalleryView f123791d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f123792e;

    public aa(FinderGridGalleryView finderGridGalleryView, LinkedList linkedList) {
        this.f123791d = finderGridGalleryView;
        this.f123792e = linkedList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderGridGalleryView finderGridGalleryView = this.f123791d;
        qt2.g2 g2Var = finderGridGalleryView.f123334m;
        if (g2Var == null) {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
        ((qt2.a) g2Var).f339700f.clear();
        qt2.g2 g2Var2 = finderGridGalleryView.f123334m;
        if (g2Var2 == null) {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
        qt2.a aVar = (qt2.a) g2Var2;
        ArrayList arrayList = aVar.f339700f;
        arrayList.clear();
        arrayList.addAll(this.f123792e);
        aVar.notifyDataSetChanged();
        qt2.g2 g2Var3 = finderGridGalleryView.f123334m;
        if (g2Var3 != null) {
            g2Var3.notifyDataSetChanged();
        } else {
            kotlin.jvm.internal.o.o("albumAdapter");
            throw null;
        }
    }
}
