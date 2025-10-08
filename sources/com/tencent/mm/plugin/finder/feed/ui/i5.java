package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.ny2;
import wq4.rj6;
import wq4.zw2;

/* loaded from: classes6.dex */
public final class i5 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderGameSelectUI f104391d;

    public i5(FinderGameSelectUI finderGameSelectUI) {
        this.f104391d = finderGameSelectUI;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        ny2 ny2Var;
        String string;
        ny2 ny2Var2;
        ny2 ny2Var3;
        zw2 zw2Var;
        String string2;
        ny2 ny2Var4;
        zw2 zw2Var2;
        ny2 ny2Var5;
        zw2 zw2Var3;
        ny2 ny2Var6;
        zw2 zw2Var4;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int i17 = FinderGameSelectUI.C;
        FinderGameSelectUI finderGameSelectUI = this.f104391d;
        finderGameSelectUI.getClass();
        StringBuilder sb6 = new StringBuilder("selectPosition ");
        sb6.append(i16);
        sb6.append(", game:");
        ArrayList arrayList = finderGameSelectUI.f103477u;
        qd2.m mVar = (qd2.m) ph5.n0.Y(arrayList, i16);
        sb6.append((mVar == null || (ny2Var6 = mVar.f335603d) == null || (zw2Var4 = (zw2) ny2Var6.getCustom(1)) == null) ? null : zw2Var4.getString(1));
        sb6.append(", ");
        qd2.m mVar2 = (qd2.m) ph5.n0.Y(arrayList, i16);
        sb6.append((mVar2 == null || (ny2Var5 = mVar2.f335603d) == null || (zw2Var3 = (zw2) ny2Var5.getCustom(1)) == null) ? null : zw2Var3.getString(0));
        String string3 = sb6.toString();
        String str = finderGameSelectUI.f103476t;
        com.tencent.mm.sdk.platformtools.m2.j(str, string3, null);
        if (i16 >= 0 && i16 < arrayList.size()) {
            Iterator it = arrayList.iterator();
            int i18 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i18 = -1;
                    break;
                } else if (((qd2.m) it.next()).f335604e) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i18 != i16) {
                qd2.m mVar3 = finderGameSelectUI.f103478v;
                if (mVar3 != null) {
                    mVar3.f335604e = false;
                }
                qd2.m mVar4 = (qd2.m) arrayList.get(i16);
                finderGameSelectUI.f103478v = mVar4;
                if (mVar4 != null) {
                    mVar4.f335604e = true;
                }
                androidx.recyclerview.widget.c2 adapter2 = finderGameSelectUI.W6().getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyItemChanged(i16, 1);
                }
                androidx.recyclerview.widget.c2 adapter3 = finderGameSelectUI.W6().getAdapter();
                if (adapter3 != null) {
                    adapter3.notifyItemChanged(i18, 1);
                }
                com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
                com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LIVE_GAME_SELECT_APPID_STRING_SYNC;
                qd2.m mVar5 = finderGameSelectUI.f103478v;
                if (mVar5 == null || (ny2Var4 = mVar5.f335603d) == null || (zw2Var2 = (zw2) ny2Var4.getCustom(1)) == null || (string2 = zw2Var2.getString(0)) == null) {
                    string2 = "";
                }
                r2VarD.x(y2Var, string2);
            }
        }
        qd2.m mVar6 = finderGameSelectUI.f103478v;
        boolean z16 = (mVar6 == null || (ny2Var3 = mVar6.f335603d) == null || (zw2Var = (zw2) ny2Var3.getCustom(1)) == null || zw2Var.getInteger(13) != 1) ? false : true;
        com.tencent.mm.plugin.finder.assist.x2 x2Var = com.tencent.mm.plugin.finder.assist.x2.f97169a;
        if (z16) {
            zw2 zw2Var5 = (zw2) mVar6.f335603d.getCustom(1);
            x2Var.g(2, zw2Var5 != null ? zw2Var5.getString(0) : null);
        } else if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 18) {
            x2Var.b(3);
        }
        StringBuilder sb7 = new StringBuilder("Finder_Game_Select_Hardcode :");
        x52.c2 c2Var = x52.c2.f420104a;
        oh5.g gVar = x52.c2.f420113j;
        sb7.append(((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
        int iIntValue = ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue();
        if (iIntValue == 1) {
            rj6 rj6Var = (mVar6 == null || (ny2Var = mVar6.f335603d) == null) ? null : (rj6) ny2Var.getCustom(0);
            if (rj6Var != null) {
                rj6Var.set(1, 1);
            }
        } else if (iIntValue == 2) {
            rj6 rj6Var2 = (mVar6 == null || (ny2Var2 = mVar6.f335603d) == null) ? null : (rj6) ny2Var2.getCustom(0);
            if (rj6Var2 != null) {
                rj6Var2.set(2, 1);
            }
        }
        if (mVar6 != null) {
            ny2 ny2Var7 = mVar6.f335603d;
            zw2 zw2Var6 = (zw2) ny2Var7.getCustom(1);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(zw2Var6 != null ? zw2Var6.getString(0) : null) && ((zw2) ny2Var7.getCustom(1)) != null) {
                rj6 rj6Var3 = (rj6) ny2Var7.getCustom(0);
                if (!(rj6Var3 != null && rj6Var3.getInteger(1) == 1)) {
                    rj6 rj6Var4 = (rj6) ny2Var7.getCustom(0);
                    if (!(rj6Var4 != null && rj6Var4.getInteger(2) == 1)) {
                        zw2 zw2Var7 = (zw2) ny2Var7.getCustom(1);
                        i62.v vVar = new i62.v((zw2Var7 == null || (string = zw2Var7.getString(0)) == null) ? "" : string, 0, false, null, false, null, 60, null);
                        vVar.q(finderGameSelectUI, finderGameSelectUI.getResources().getString(R.string.f9y), 500L);
                        ma5.g gVarJ = vVar.j();
                        gVarJ.m(finderGameSelectUI);
                        gVarJ.K(new o5(finderGameSelectUI, mVar6));
                        return;
                    }
                }
                rj6 rj6Var5 = (rj6) ny2Var7.getCustom(0);
                String string4 = rj6Var5 != null && rj6Var5.getInteger(1) == 1 ? finderGameSelectUI.getContext().getString(R.string.l4z) : finderGameSelectUI.getContext().getString(R.string.f49384l50);
                kotlin.jvm.internal.o.d(string4);
                tw4.e1.z(finderGameSelectUI.getContext(), string4, "", finderGameSelectUI.getContext().getString(R.string.f46478x1), "", m5.f104529d, n5.f104556d);
                return;
            }
        }
        tw4.u7.makeText(finderGameSelectUI.getContext(), R.string.f47447dh1, 0).show();
    }
}
