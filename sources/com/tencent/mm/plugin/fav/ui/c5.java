package com.tencent.mm.plugin.fav.ui;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes13.dex */
public class c5 implements a12.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FavSearchUI f94976a;

    public c5(FavSearchUI favSearchUI) {
        this.f94976a = favSearchUI;
    }

    public void a(List list, List list2, List list3, boolean z16) {
        boolean zIsEmpty = list2.isEmpty();
        FavSearchUI favSearchUI = this.f94976a;
        if (zIsEmpty && list3.isEmpty()) {
            int i16 = FavSearchUI.P;
            if (favSearchUI.U6()) {
                FavSearchUI.L6(favSearchUI, true);
                FavSearchUI.M6(favSearchUI, list2, list3);
                return;
            }
        }
        favSearchUI.f94865y = list2;
        favSearchUI.f94866z = list3;
        favSearchUI.f94864x = list;
        Set set = favSearchUI.f94856p.f94935g;
        ((HashSet) set).clear();
        if (list3 != null) {
            set.addAll(list3);
        }
        if (z16) {
            FavSearchUI.P6(favSearchUI);
            FavSearchUI.M6(favSearchUI, list2, list3);
        } else {
            favSearchUI.f94855o.d(list, list2, list3);
            FavSearchUI.N6(favSearchUI, true);
            FavSearchUI.M6(favSearchUI, list2, list3);
        }
    }
}
