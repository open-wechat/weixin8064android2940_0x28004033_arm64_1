package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;
import java.util.Iterator;
import wq4.il0;
import wq4.tl0;

/* loaded from: classes7.dex */
public class va implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ double f95817d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ double f95818e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f95819f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f95820g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ CharSequence f95821h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f95822i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f95823m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95824n;

    public va(FavoriteIndexUI favoriteIndexUI, double d16, double d17, int i16, String str, CharSequence charSequence, String str2, ArrayList arrayList) {
        this.f95824n = favoriteIndexUI;
        this.f95817d = d16;
        this.f95818e = d17;
        this.f95819f = i16;
        this.f95820g = str;
        this.f95821h = charSequence;
        this.f95822i = str2;
        this.f95823m = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() {
        il0 il0Var;
        FavoriteIndexUI favoriteIndexUI = this.f95824n;
        favoriteIndexUI.f94729f = true;
        il0 il0Var2 = new il0();
        il0Var2.w(this.f95820g);
        il0Var2.x(this.f95817d);
        il0Var2.y(this.f95818e);
        il0Var2.G(this.f95819f);
        il0Var2.E(this.f95822i);
        vz1.d2 d2Var = new vz1.d2();
        d2Var.field_type = 6;
        d2Var.field_sourceType = 6;
        d2Var.field_favProto.i(il0Var2);
        CharSequence charSequence = this.f95821h;
        if (charSequence != null && !com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString())) {
            tl0 tl0Var = d2Var.field_favProto;
            tl0Var.f410844o = charSequence.toString();
            tl0Var.f410845p = true;
            tl0 tl0Var2 = d2Var.field_favProto;
            tl0Var2.f410850u = System.currentTimeMillis();
            tl0Var2.f410851v = true;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10873, 6);
        }
        w3.e(d2Var);
        ArrayList<String> arrayList = this.f95823m;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (String str : arrayList) {
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    Iterator it = d2Var.field_tagProto.f402530e.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (str.equals((String) it.next())) {
                                break;
                            }
                        } else {
                            d2Var.field_tagProto.f402530e.add(str);
                            break;
                        }
                    }
                }
            }
        }
        a0.a(d2Var);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10648, 3, 0);
        long j16 = d2Var.field_localId;
        vz1.o1.f387408c = j16;
        vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(j16);
        if (d2VarV == null || (il0Var = d2VarV.field_favProto.f410840h) == null) {
            return;
        }
        vz1.o1.E0(j16, d2VarV, il0Var, "", "", new ArrayList(), favoriteIndexUI.getContext(), true, true);
    }
}
