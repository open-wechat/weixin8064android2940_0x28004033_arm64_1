package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.d47;
import wq4.ol;
import wq4.pk2;
import wq4.sh0;
import wq4.u50;
import wq4.xi;

/* loaded from: classes9.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r4 f99568d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(r4 r4Var) {
        super(0);
        this.f99568d = r4Var;
    }

    @Override // di5.a
    public Object invoke() {
        pk2 pk2Var;
        ArrayList arrayList;
        d47 d47Var;
        LinkedList list;
        pk2 pk2Var2 = new pk2();
        r4 r4Var = this.f99568d;
        try {
            Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_REDDOT_FREQ_CONF_STRING_SYNC, "");
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
            pk2Var2.parseFrom(com.tencent.mm.sdk.platformtools.x8.h((String) objM));
            byte[] bArrA = eo.i0.a(pk2Var2);
            if (bArrA != null) {
                com.tencent.mm.protobuf.f from = ((com.tencent.mm.protobuf.f) pk2.class.newInstance()).parseFrom(bArrA);
                if (from == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderReddotFreqConfig");
                }
                pk2Var = (pk2) from;
            } else {
                pk2Var = null;
            }
            r4Var.f100037n = pk2Var;
            int i16 = 2;
            if (pk2Var != null && (d47Var = (d47) pk2Var.getCustom(3)) != null && (list = d47Var.getList(2)) != null) {
                list.clear();
            }
            Iterator it = pk2Var2.getList(0).iterator();
            kotlin.jvm.internal.o.f(it, "iterator(...)");
            while (it.hasNext()) {
                u50 u50Var = (u50) it.next();
                if (u50Var.getInteger(0) <= 0 || u50Var.getInteger(1) <= 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "initFinderReddotFreqConfig remove invalid item:" + u50Var.getInteger(0) + " - " + u50Var.getInteger(1), null);
                    it.remove();
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("initFinderReddotFreqConfig nm=");
            LinkedList<u50> list2 = pk2Var2.getList(0);
            int i17 = 10;
            if (list2 != null) {
                arrayList = new ArrayList(ph5.d0.q(list2, 10));
                for (u50 u50Var2 : list2) {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(u50Var2.getInteger(0));
                    sb7.append('_');
                    sb7.append(u50Var2.getInteger(1));
                    arrayList.add(sb7.toString());
                }
            } else {
                arrayList = null;
            }
            sb6.append(arrayList);
            sb6.append(",stay_entry_min_duration=");
            sb6.append(pk2Var2.getInteger(1));
            sb6.append(",simul_expose_max_count_limit=");
            sb6.append(pk2Var2.getInteger(2));
            sb6.append(",x_strategy=");
            d47 d47Var2 = (d47) pk2Var2.getCustom(3);
            sb6.append(d47Var2 != null ? d47Var2.getList(1) : null);
            sb6.append(",is_reset_client_record=");
            d47 d47Var3 = (d47) pk2Var2.getCustom(3);
            sb6.append(d47Var3 != null ? Boolean.valueOf(d47Var3.getBoolean(4)) : null);
            sb6.append(",history_record_update_time=");
            d47 d47Var4 = (d47) pk2Var2.getCustom(3);
            sb6.append(d47Var4 != null ? Integer.valueOf(d47Var4.getInteger(3)) : null);
            sb6.append(",biz_x_strategy=");
            ol olVar = (ol) pk2Var2.getCustom(6);
            sb6.append(olVar != null ? olVar.getList(0) : null);
            sb6.append(",biz_control_items=");
            LinkedList<xi> list3 = pk2Var2.getList(4);
            kotlin.jvm.internal.o.f(list3, "getBiz_control_items(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list3, 10));
            for (xi xiVar : list3) {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(xiVar.getInteger(i16));
                sb8.append(",n_m=");
                LinkedList<u50> list4 = xiVar.getList(1);
                kotlin.jvm.internal.o.f(list4, "getControl_items(...)");
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(list4, i17));
                for (u50 u50Var3 : list4) {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(u50Var3.getInteger(0));
                    sb9.append('_');
                    sb9.append(u50Var3.getInteger(1));
                    arrayList3.add(sb9.toString());
                }
                sb8.append(arrayList3);
                arrayList2.add(sb8.toString());
                i16 = 2;
                i17 = 10;
            }
            sb6.append(arrayList2);
            sb6.append(",exempt_strategy=");
            sh0 sh0Var = (sh0) pk2Var2.getCustom(5);
            sb6.append(sh0Var != null ? sh0Var.getList(2) : null);
            sb6.append(",is_count_with_x=");
            sh0 sh0Var2 = (sh0) pk2Var2.getCustom(5);
            sb6.append(sh0Var2 != null ? Boolean.valueOf(sh0Var2.getBoolean(1)) : null);
            sb6.append('!');
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", sb6.toString(), null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.RedDotFreqControlHandler", e16, "", new Object[0]);
        }
        return pk2Var2;
    }
}
