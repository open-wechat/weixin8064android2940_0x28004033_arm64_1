package com.tencent.mm.plugin.fav.ui.gallery;

import java.util.List;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public class j implements o4 {

    /* renamed from: d */
    public final /* synthetic */ List f95393d;

    /* renamed from: e */
    public final /* synthetic */ List f95394e;

    public j(FavMediaGalleryUI favMediaGalleryUI, List list, List list2) {
        this.f95393d = list;
        this.f95394e = list2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        g4Var.clear();
        g4Var.setHeaderTitle("");
        int i16 = 0;
        while (true) {
            List list = this.f95393d;
            if (i16 >= list.size()) {
                return;
            }
            g4Var.f(((Integer) list.get(i16)).intValue(), (CharSequence) this.f95394e.get(i16));
            i16++;
        }
    }
}
