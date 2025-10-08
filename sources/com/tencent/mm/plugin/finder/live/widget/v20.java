package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hk1;
import wq4.xx2;
import wq4.yx2;

/* loaded from: classes3.dex */
public final class v20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x20 f113369d;

    /* renamed from: e */
    public final /* synthetic */ boolean f113370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v20(x20 x20Var, boolean z16) {
        super(0);
        this.f113369d = x20Var;
        this.f113370e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.plugin.finder.live.plugin.i iVar;
        ArrayList arrayList;
        yx2 yx2Var;
        LinkedList list;
        WxRecyclerAdapter wxRecyclerAdapter;
        ArrayList arrayList2;
        yx2 yx2Var2;
        LinkedList list2;
        x20 x20Var = this.f113369d;
        String str = x20Var.f113595d;
        WxRecyclerAdapter wxRecyclerAdapter2 = x20Var.f113607p;
        ArrayList arrayList3 = x20Var.f113608q;
        boolean z16 = this.f113370e;
        com.tencent.mm.plugin.finder.live.plugin.i iVar2 = x20Var.f113594c;
        if (z16) {
            int i16 = ((zd2.v0) iVar2.P0(zd2.v0.class)).f444247x2;
            hk1 hk1Var = x20Var.f113609r;
            if (hk1Var == null || (yx2Var2 = (yx2) hk1Var.getCustom(0)) == null || (list2 = yx2Var2.getList(0)) == null) {
                wxRecyclerAdapter = wxRecyclerAdapter2;
                arrayList2 = null;
            } else {
                wxRecyclerAdapter = wxRecyclerAdapter2;
                arrayList2 = new ArrayList(ph5.d0.q(list2, 10));
                for (Iterator it = list2.iterator(); it.hasNext(); it = it) {
                    arrayList2.add(new qd2.p(1, (xx2) it.next(), x20Var.f113611t, null, null, null, 56, null));
                }
            }
            boolean zA = x20Var.a();
            StringBuilder sb6 = new StringBuilder("playTogetherInfo: ");
            sb6.append(x20Var.f113609r);
            sb6.append(", gameInfo: ");
            sb6.append(arrayList2 == null);
            sb6.append(", size: ");
            sb6.append(arrayList2 != null ? arrayList2.size() : 0);
            sb6.append(" teamInfo is null : ");
            sb6.append(x20Var.f113610s == null);
            sb6.append(", gamTeamMode: ");
            sb6.append(i16);
            sb6.append(", canShow: ");
            sb6.append(zA);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
            if ((arrayList2 != null ? arrayList2.size() : 0) > 0 || zA) {
                int size = arrayList3.size();
                if ((arrayList2 != null ? arrayList2.size() : 0) != size) {
                    arrayList3.clear();
                    x20Var.c();
                    if (arrayList2 != null) {
                        arrayList3.addAll(arrayList2);
                    }
                    if (((zd2.v0) iVar2.P0(zd2.v0.class)).Q && !x20Var.f113605n) {
                        hk1 hk1Var2 = x20Var.f113609r;
                        arrayList3.add(new qd2.p(0, null, null, null, null, hk1Var2 != null ? hk1Var2.getString(3) : null, 30, null));
                    }
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyDataSetChanged();
                    }
                } else {
                    Iterator it5 = arrayList3.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i17 = -1;
                            break;
                        }
                        if (((qd2.p) it5.next()).f335611d == 1) {
                            break;
                        }
                        i17++;
                    }
                    if (arrayList2 != null) {
                        int i18 = 0;
                        for (Object obj : arrayList2) {
                            int i19 = i18 + 1;
                            if (i18 < 0) {
                                ph5.c0.p();
                                throw null;
                            }
                            qd2.p pVar = (qd2.p) obj;
                            while (((qd2.p) arrayList3.get(i17)).f335611d != 1 && i17 < arrayList3.size() - 1) {
                                i17++;
                            }
                            arrayList3.set(i17, pVar);
                            i17++;
                            i18 = i19;
                        }
                    }
                    if (size > 0 && wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyItemRangeChanged(zA ? 1 : 0, size, "checkDataChange");
                    }
                }
                if ((arrayList2 != null ? arrayList2.size() : 0) == 0) {
                    x20Var.f();
                }
            } else {
                StringBuilder sb7 = new StringBuilder("playTogeInfo is null: ");
                sb7.append(x20Var.f113609r == null);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb7.toString(), null);
                x20Var.e();
            }
        } else {
            int size2 = arrayList3.size();
            arrayList3.clear();
            if (wxRecyclerAdapter2 != null) {
                wxRecyclerAdapter2.notifyItemRangeRemoved(0, size2);
            }
            int i26 = ((zd2.v0) iVar2.P0(zd2.v0.class)).f444247x2;
            boolean zA2 = x20Var.a();
            hk1 hk1Var3 = x20Var.f113609r;
            if (hk1Var3 == null || (yx2Var = (yx2) hk1Var3.getCustom(0)) == null || (list = yx2Var.getList(0)) == null) {
                iVar = iVar2;
                arrayList = null;
            } else {
                iVar = iVar2;
                arrayList = new ArrayList(ph5.d0.q(list, 10));
                for (Iterator it6 = list.iterator(); it6.hasNext(); it6 = it6) {
                    arrayList.add(new qd2.p(1, (xx2) it6.next(), x20Var.f113611t, null, null, null, 56, null));
                }
            }
            StringBuilder sb8 = new StringBuilder("playTogetherInfo: ");
            sb8.append(x20Var.f113609r);
            sb8.append(", gameInfo: ");
            sb8.append(arrayList == null);
            sb8.append(", size: ");
            sb8.append(arrayList != null ? arrayList.size() : 0);
            sb8.append(" teamInfo is null : ");
            sb8.append(x20Var.f113610s == null);
            sb8.append(", gamTeamMode: ");
            sb8.append(i26);
            sb8.append(", canShow: ");
            sb8.append(zA2);
            com.tencent.mm.sdk.platformtools.m2.j(str, sb8.toString(), null);
            if ((arrayList != null ? arrayList.size() : 0) > 0 || zA2) {
                x20Var.c();
                if (arrayList != null) {
                    arrayList3.addAll(arrayList);
                }
                if (((zd2.v0) iVar.P0(zd2.v0.class)).Q && !x20Var.f113605n) {
                    hk1 hk1Var4 = x20Var.f113609r;
                    arrayList3.add(new qd2.p(0, null, null, null, null, hk1Var4 != null ? hk1Var4.getString(3) : null, 30, null));
                }
                if (wxRecyclerAdapter2 != null) {
                    wxRecyclerAdapter2.notifyDataSetChanged();
                }
                if ((arrayList != null ? arrayList.size() : 0) == 0) {
                    x20Var.f();
                }
            } else {
                StringBuilder sb9 = new StringBuilder("playTogeInfo is null: ");
                sb9.append(x20Var.f113609r == null);
                com.tencent.mm.sdk.platformtools.m2.j(str, sb9.toString(), null);
                x20Var.e();
            }
        }
        return oh5.f0.f319900a;
    }
}
