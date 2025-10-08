package com.tencent.mm.plugin.fav.ui;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes13.dex */
public class b5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f94951d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f94952e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f94953f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c5 f94954g;

    public b5(c5 c5Var, List list, List list2, List list3) {
        this.f94954g = c5Var;
        this.f94951d = list;
        this.f94952e = list2;
        this.f94953f = list3;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list = this.f94951d;
        boolean zIsEmpty = list.isEmpty();
        List list2 = this.f94952e;
        c5 c5Var = this.f94954g;
        if (zIsEmpty && list2.isEmpty()) {
            FavSearchUI favSearchUI = c5Var.f94976a;
            int i16 = FavSearchUI.P;
            if (favSearchUI.U6()) {
                FavSearchUI favSearchUI2 = c5Var.f94976a;
                FavSearchUI.L6(favSearchUI2, false);
                FavSearchUI.M6(favSearchUI2, list, list2);
                return;
            }
        }
        FavSearchUI.M6(c5Var.f94976a, list, list2);
        FavSearchUI favSearchUI3 = c5Var.f94976a;
        favSearchUI3.f94865y = list;
        favSearchUI3.f94866z = list2;
        List list3 = this.f94953f;
        favSearchUI3.f94864x = list3;
        Set set = favSearchUI3.f94856p.f94935g;
        ((HashSet) set).clear();
        if (list2 != null) {
            set.addAll(list2);
        }
        favSearchUI3.f94855o.d(list3, list, list2);
        FavSearchUI.N6(favSearchUI3, false);
    }
}
