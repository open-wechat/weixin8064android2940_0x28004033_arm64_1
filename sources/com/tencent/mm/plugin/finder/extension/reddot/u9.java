package com.tencent.mm.plugin.finder.extension.reddot;

import android.util.ArrayMap;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.storage.oc0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Pattern;
import wq4.c56;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class u9 {

    /* renamed from: a, reason: collision with root package name */
    public final pp2.z8 f100163a;

    /* renamed from: b, reason: collision with root package name */
    public final String f100164b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f100165c;

    public u9(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f100163a = redDotManager;
        this.f100164b = "Finder.RedDotSwipeDownRevokeHandler";
        this.f100165c = oh5.h.a(t9.f100141d);
    }

    public final void a(RecyclerView swipeView, int i16) {
        HashMap map;
        c56 c56Var;
        Object next;
        int i17;
        kotlin.jvm.internal.o.g(swipeView, "swipeView");
        RecyclerView.LayoutManager layoutManager = swipeView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iX = linearLayoutManager.x();
        ArrayMap arrayMap = (ArrayMap) ((oh5.n) this.f100165c).getValue();
        r9 r9Var = new r9(i16, iX);
        Pattern pattern = ah0.v.f3296a;
        kotlin.jvm.internal.o.g(arrayMap, "<this>");
        synchronized (arrayMap) {
            Iterator it = arrayMap.entrySet().iterator();
            map = null;
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Boolean) r9Var.invoke(entry.getValue())).booleanValue()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(entry.getKey(), entry.getValue());
                    it.remove();
                }
            }
        }
        if (map == null) {
            return;
        }
        String str = this.f100164b;
        StringBuilder sb6 = new StringBuilder("checkSwipeDownRevoke curTabType=");
        sb6.append(i16);
        sb6.append(",curFocusItemPos=");
        sb6.append(iX);
        sb6.append(",find revoke config:");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry2 : map.entrySet()) {
            StringBuilder sb7 = new StringBuilder("path=");
            sb7.append((String) entry2.getKey());
            sb7.append(",config=");
            Object value = entry2.getValue();
            kotlin.jvm.internal.o.f(value, "<get-value>(...)");
            Iterable iterable = (Iterable) value;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(iterable, 10));
            Iterator it5 = iterable.iterator();
            while (it5.hasNext()) {
                arrayList2.add(ah0.b0.g((c56) it5.next()));
            }
            sb7.append(arrayList2);
            arrayList.add(sb7.toString());
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        Iterator it6 = map.entrySet().iterator();
        while (it6.hasNext()) {
            String str2 = (String) ((Map.Entry) it6.next()).getKey();
            pp2.z8 z8Var = this.f100163a;
            kotlin.jvm.internal.o.d(str2);
            kr2 kr2VarG0 = z8Var.G0(str2);
            LinkedList<c56> linkedList = kr2VarG0 != null ? kr2VarG0.D : null;
            if (linkedList != null) {
                Iterator it7 = linkedList.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it7.next();
                    c56 c56Var2 = (c56) next;
                    if (c56Var2.f396179d && c56Var2.f396180e == i16 && (i17 = c56Var2.f396181f) >= 0 && iX >= i17) {
                        break;
                    }
                }
                c56Var = (c56) next;
            } else {
                c56Var = null;
            }
            if (c56Var != null) {
                String str3 = this.f100164b;
                StringBuilder sb8 = new StringBuilder("checkSwipeDownRevoke revoke showInfo:");
                sb8.append(j42.s0.b(kr2VarG0, 0));
                sb8.append("; config:");
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList, 10));
                for (c56 c56Var3 : linkedList) {
                    kotlin.jvm.internal.o.d(c56Var3);
                    arrayList3.add(ah0.b0.g(c56Var3));
                }
                sb8.append(arrayList3);
                com.tencent.mm.sdk.platformtools.m2.j(str3, sb8.toString(), null);
                this.f100163a.Q(str2);
            }
        }
    }

    public final void b(ra localCtrlInfo) {
        kotlin.jvm.internal.o.g(localCtrlInfo, "localCtrlInfo");
        if (oc0.f120146a.A() == 1) {
            LinkedList<kr2> show_infos = localCtrlInfo.field_ctrInfo.f404137g;
            kotlin.jvm.internal.o.f(show_infos, "show_infos");
            for (kr2 kr2Var : show_infos) {
                LinkedList swipe_down_revoke_config = kr2Var.D;
                kotlin.jvm.internal.o.f(swipe_down_revoke_config, "swipe_down_revoke_config");
                if (!swipe_down_revoke_config.isEmpty()) {
                    synchronized (((ArrayMap) ((oh5.n) this.f100165c).getValue())) {
                        ArrayMap arrayMap = (ArrayMap) ((oh5.n) this.f100165c).getValue();
                        String str = kr2Var.f403377i;
                        LinkedList swipe_down_revoke_config2 = kr2Var.D;
                        kotlin.jvm.internal.o.f(swipe_down_revoke_config2, "swipe_down_revoke_config");
                        ArrayList arrayList = new ArrayList();
                        Iterator it = swipe_down_revoke_config2.iterator();
                        while (true) {
                            boolean z16 = false;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            c56 c56Var = (c56) next;
                            if (c56Var.f396179d && c56Var.f396181f >= 0) {
                                z16 = true;
                            }
                            if (z16) {
                                arrayList.add(next);
                            }
                        }
                        arrayMap.put(str, ph5.n0.T0(arrayList));
                        String str2 = this.f100164b;
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append("saveSwipeDownRevokeConfig showInfo:");
                        sb6.append(j42.s0.b(kr2Var, 0));
                        sb6.append("; config:");
                        LinkedList<c56> swipe_down_revoke_config3 = kr2Var.D;
                        kotlin.jvm.internal.o.f(swipe_down_revoke_config3, "swipe_down_revoke_config");
                        ArrayList arrayList2 = new ArrayList(ph5.d0.q(swipe_down_revoke_config3, 10));
                        for (c56 c56Var2 : swipe_down_revoke_config3) {
                            kotlin.jvm.internal.o.d(c56Var2);
                            arrayList2.add(ah0.b0.g(c56Var2));
                        }
                        sb6.append(arrayList2);
                        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
                    }
                }
            }
        }
    }
}
