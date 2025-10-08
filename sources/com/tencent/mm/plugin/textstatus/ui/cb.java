package com.tencent.mm.plugin.textstatus.ui;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class cb extends UIComponent {

    /* renamed from: d */
    public final String f163851d;

    /* renamed from: e */
    public final ArrayList f163852e;

    /* renamed from: f */
    public androidx.recyclerview.widget.c2 f163853f;

    /* renamed from: g */
    public String f163854g;

    /* renamed from: h */
    public ArrayList f163855h;

    /* renamed from: i */
    public i64.e f163856i;

    /* renamed from: m */
    public ArrayList f163857m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f163851d = "MicroMsg.TextStatusGroupPageDataUIC";
        this.f163852e = new ArrayList();
        this.f163855h = new ArrayList();
        this.f163857m = new ArrayList();
    }

    public final void B3(boolean z16) {
        androidx.recyclerview.widget.c2 c2Var;
        List listN = r44.f0.f341985a.N();
        if (listN.isEmpty()) {
            return;
        }
        int size = this.f163855h.size();
        boolean zD3 = (this.f163855h.isEmpty() || !(ph5.n0.V(this.f163855h) instanceof y54.b)) ? D3(this.f163855h, listN) : D3(this.f163855h, listN);
        com.tencent.mm.sdk.platformtools.m2.j(this.f163851d, "dealCardActivityDataForMultiplePublish:needUpdate=" + zD3 + ", selfStatusListSize=" + listN.size() + ", oldSize=" + size + ", newSize=" + this.f163855h.size(), null);
        if (zD3 && z16 && (c2Var = this.f163853f) != null) {
            c2Var.notifyDataSetChanged();
        }
    }

    public final void C3(String statusId) {
        kotlin.jvm.internal.o.g(statusId, "statusId");
        com.tencent.mm.sdk.platformtools.m2.j(this.f163851d, "deleteStatusById: ".concat(statusId), null);
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        t1 t1VarB3 = ((TextStatusCardFeedUIC) zVar.a((AppCompatActivity) context).a(TextStatusCardFeedUIC.class)).B3();
        ab abVar = new ab(statusId);
        if (t1VarB3 != null) {
            t1VarB3.d(abVar, new za(this, t1VarB3));
        }
    }

    public final boolean D3(ArrayList arrayList, List list) {
        int i16;
        long j16;
        p64.y1 y1Var;
        List list2;
        b64.f fVar;
        List<b64.f> listD0 = ph5.n0.D0(list, new bb());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof y54.b) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (true ^ ((y54.b) obj2).f430100d.isEmpty()) {
                arrayList3.add(obj2);
            }
        }
        int iC = ph5.b1.c(ph5.d0.q(arrayList3, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = arrayList3.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = 2;
            j16 = 1000;
            y1Var = p64.y1.f325515a;
            if (!zHasNext) {
                break;
            }
            linkedHashMap.put(p64.y1.b(y1Var, y1Var.a(((b64.f) ((y54.b) r4).f430100d.get(0)).field_CreateTime * 1000), null, 2, null), it.next());
        }
        Map mapR = ph5.c1.r(linkedHashMap);
        ArrayList arrayList4 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (obj3 instanceof y54.b) {
                arrayList4.add(obj3);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : arrayList4) {
            if (!((y54.b) obj4).f430100d.isEmpty()) {
                arrayList5.add(obj4);
            }
        }
        int iC2 = ph5.b1.c(ph5.d0.q(arrayList5, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC2 >= 16 ? iC2 : 16);
        for (Object obj5 : arrayList5) {
            List list3 = ((y54.b) obj5).f430100d;
            ArrayList arrayList6 = new ArrayList(ph5.d0.q(list3, 10));
            Iterator it5 = list3.iterator();
            while (it5.hasNext()) {
                arrayList6.add(((b64.f) it5.next()).field_StatusID);
            }
            linkedHashMap2.put(obj5, ph5.n0.O0(arrayList6));
        }
        Map mapR2 = ph5.c1.r(linkedHashMap2);
        boolean z16 = false;
        for (b64.f fVar2 : listD0) {
            String strB = p64.y1.b(y1Var, y1Var.a(fVar2.field_CreateTime * j16), null, i16, null);
            y54.b bVar = (y54.b) ((LinkedHashMap) mapR).get(strB);
            int i17 = -1;
            if (bVar != null) {
                Object obj6 = ((LinkedHashMap) mapR2).get(bVar);
                kotlin.jvm.internal.o.d(obj6);
                HashSet hashSet = (HashSet) obj6;
                if (!hashSet.contains(fVar2.field_StatusID)) {
                    List list4 = bVar.f430100d;
                    Iterator it6 = list4.iterator();
                    int i18 = 0;
                    while (true) {
                        if (!it6.hasNext()) {
                            break;
                        }
                        if (((b64.f) it6.next()).field_CreateTime < fVar2.field_CreateTime) {
                            i17 = i18;
                            break;
                        }
                        i18++;
                    }
                    if (i17 < 0) {
                        list4.add(fVar2);
                    } else {
                        list4.add(i17, fVar2);
                    }
                    hashSet.add(fVar2.field_StatusID);
                }
            } else {
                y54.b bVar2 = new y54.b(ph5.c0.k(fVar2));
                Iterator it7 = arrayList.iterator();
                int i19 = 0;
                while (true) {
                    if (!it7.hasNext()) {
                        break;
                    }
                    c75.c cVar = (c75.c) it7.next();
                    y54.b bVar3 = cVar instanceof y54.b ? (y54.b) cVar : null;
                    if (((bVar3 == null || (list2 = bVar3.f430100d) == null || (fVar = (b64.f) list2.get(0)) == null) ? 0 : fVar.field_CreateTime) < fVar2.field_CreateTime) {
                        i17 = i19;
                        break;
                    }
                    i19++;
                }
                if (i17 < 0) {
                    arrayList.add(bVar2);
                } else {
                    arrayList.add(i17, bVar2);
                }
                mapR.put(strB, bVar2);
                mapR2.put(bVar2, ph5.p1.b(fVar2.field_StatusID));
            }
            z16 = true;
            i16 = 2;
            j16 = 1000;
        }
        return z16;
    }
}
