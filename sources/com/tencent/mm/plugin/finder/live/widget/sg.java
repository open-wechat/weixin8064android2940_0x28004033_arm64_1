package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.Map;
import wq4.ba1;
import wq4.e70;

/* loaded from: classes3.dex */
public final class sg implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e70 f113132a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z52.h f113133b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ah f113134c;

    public sg(e70 e70Var, z52.h hVar, ah ahVar) {
        this.f113132a = e70Var;
        this.f113133b = hVar;
        this.f113134c = ahVar;
    }

    @Override // a65.a
    public Object call(Object obj) throws Resources.NotFoundException {
        LinkedList list;
        LinkedList list2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        boolean z16 = true;
        ah ahVar = this.f113134c;
        if (i16 == 0 && fVar.f66521b == 0) {
            zd2.f2 f2Var = (zd2.f2) qb2.nc.f334681a.i(zd2.f2.class);
            if (f2Var != null) {
                e70 customItem = this.f113132a;
                kotlin.jvm.internal.o.g(customItem, "customItem");
                ba1 ba1Var = f2Var.f443772o;
                if (ba1Var != null && (list2 = ba1Var.getList(0)) != null) {
                    ah0.v.c0(list2, new zd2.e2(customItem));
                }
                ba1 ba1Var2 = f2Var.f443772o;
                if (ba1Var2 != null && (list = ba1Var2.getList(0)) != null) {
                    list.add(customItem);
                }
            }
            z52.h hVar = this.f113133b;
            if (hVar != null) {
                qb2.w6 w6Var = qb2.w6.f335063a;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "addOrReplaceGift " + hVar, null);
                String str = hVar.field_rewardProductId;
                if (str != null && str.length() != 0) {
                    z16 = false;
                }
                if (!z16) {
                    Map map = qb2.w6.f335066d;
                    kotlin.jvm.internal.o.d(map);
                    map.put(str, hVar);
                    w6Var.l(hVar, str);
                }
            }
            ahVar.e();
            ahVar.postDelayed(new kg(ahVar), 300L);
            di5.a aVar = ahVar.f111248h;
            if (aVar != null) {
                aVar.invoke();
            }
            ahVar.i();
        } else {
            int i17 = fVar.f66521b;
            if (i17 == -200189) {
                String str2 = fVar.f66522c;
                if (str2 != null && str2.length() != 0) {
                    z16 = false;
                }
                tw4.u7.g(ahVar.getContext(), z16 ? ahVar.getContext().getResources().getString(R.string.de7) : fVar.f66522c);
            } else if (i17 == -200190) {
                String str3 = fVar.f66522c;
                if (str3 != null && str3.length() != 0) {
                    z16 = false;
                }
                tw4.u7.g(ahVar.getContext(), z16 ? ahVar.getContext().getResources().getString(R.string.de6) : fVar.f66522c);
            } else {
                String string = ahVar.getContext().getResources().getString(R.string.de6);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                tw4.u7.g(ahVar.getContext(), string);
            }
        }
        return oh5.f0.f319900a;
    }
}
