package rg2;

import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.p4;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import dz0.w6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import md2.j4;
import oe2.z3;
import sf2.j5;
import wq4.al2;
import wq4.br2;
import wq4.nk2;
import wq4.o22;
import wq4.oz1;
import wq4.p22;
import wq4.q04;
import wq4.vc2;
import wq4.x22;
import wq4.y22;
import wq4.z81;

/* loaded from: classes2.dex */
public final class v2 {

    /* renamed from: a, reason: collision with root package name */
    public static final v2 f345840a = new v2();

    /* renamed from: b, reason: collision with root package name */
    public static nk2 f345841b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f345842c;

    public final ArrayList a(p22 container, boolean z16, al2 contextObj) {
        br2 br2Var;
        String str;
        vc2 vc2Var;
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        ArrayList arrayList = new ArrayList();
        LinkedList<o22> card_list = container.f407000h;
        kotlin.jvm.internal.o.f(card_list, "card_list");
        for (o22 o22Var : card_list) {
            FinderObject finderObject = (FinderObject) o22Var.getCustom(2);
            com.tencent.mm.plugin.finder.feed.model.internal.r0 vVar = null;
            FinderItem finderItem = finderObject != null ? (FinderItem) ph5.n0.X(dl2.t.f214868a.j(ph5.b0.c(finderObject), j42.y.d(0), contextObj)) : null;
            int integer = o22Var.getInteger(1);
            if (integer != 4) {
                if (integer != 6) {
                    if (integer == 11) {
                        z81 z81Var = (z81) o22Var.getCustom(12);
                        if (z81Var != null && (br2Var = z81Var.A) != null) {
                            wh2.b bVar = (wh2.b) d05.u.f207372a.e(w6.class).a(wh2.b.class);
                            z81 z81Var2 = (z81) o22Var.getCustom(12);
                            if (z81Var2 == null || (str = z81Var2.f415830o) == null) {
                                str = "";
                            }
                            bVar.getClass();
                            bVar.f392075i.put(str, br2Var);
                        }
                        z81 z81Var3 = (z81) o22Var.getCustom(12);
                        if (z81Var3 != null) {
                            vVar = new ug2.u(z81Var3, container);
                        }
                    } else if (integer != 15) {
                        if (integer == 16 && (vc2Var = (vc2) o22Var.getCustom(17)) != null) {
                            vVar = new ug2.w(vc2Var, container);
                        }
                    } else if (finderItem != null) {
                        vVar = new ug2.y(finderItem, o22Var, container, o22Var.getString(8), z16);
                    }
                } else if (finderItem != null) {
                    LinkedList list = o22Var.getList(5);
                    kotlin.jvm.internal.o.f(list, "getRelate_living(...)");
                    vVar = new ug2.x(finderItem, o22Var, container, list, (oz1) o22Var.getCustom(9), o22Var.getString(8), z16);
                }
            } else if (finderItem != null) {
                vVar = new ug2.v(finderItem, o22Var, container, o22Var.getString(8), z16);
            }
            if (vVar != null) {
                arrayList.add(vVar);
            }
        }
        return arrayList;
    }

    public final boolean b(List targetList, o22 card, xg2.a item, al2 al2Var, boolean z16) {
        FinderItem finderItem;
        FinderItem finderItem2;
        x22 x22Var;
        kotlin.jvm.internal.o.g(targetList, "targetList");
        kotlin.jvm.internal.o.g(card, "card");
        kotlin.jvm.internal.o.g(item, "item");
        int integer = card.getInteger(1);
        if (integer == 4) {
            FinderObject finderObject = (FinderObject) card.getCustom(2);
            if (finderObject != null && (finderItem = (FinderItem) ph5.n0.X(dl2.t.f214868a.j(ph5.b0.c(finderObject), j42.y.d(0), al2Var))) != null) {
                targetList.add(new ug2.b0(finderItem, card, item.e(), card.getString(8), z16));
                return true;
            }
        } else if (integer == 5) {
            y22 y22Var = (y22) card.getCustom(4);
            if (y22Var != null) {
                targetList.add(new ug2.c0(y22Var, item.e()));
                return true;
            }
        } else if (integer == 6) {
            FinderObject finderObject2 = (FinderObject) card.getCustom(2);
            if (finderObject2 != null && (finderItem2 = (FinderItem) ph5.n0.X(dl2.t.f214868a.j(ph5.b0.c(finderObject2), j42.y.d(0), al2Var))) != null) {
                p22 p22VarE = item.e();
                LinkedList list = card.getList(5);
                kotlin.jvm.internal.o.f(list, "getRelate_living(...)");
                targetList.add(new ug2.h0(finderItem2, card, p22VarE, list, (oz1) card.getCustom(9), card.getString(8), z16));
                return true;
            }
        } else if (integer == 7 && (x22Var = (x22) card.getCustom(6)) != null) {
            targetList.add(new ug2.r(x22Var, item.e()));
            return true;
        }
        return false;
    }

    public final void c(List dataList) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        Iterator it = dataList.iterator();
        while (it.hasNext()) {
            j5 j5Var = (j5) it.next();
            if (j5Var instanceof ug2.v) {
                com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2.f114951n.a((vg2.b) j5Var, true);
            } else if (j5Var instanceof ug2.x) {
                p4.f114938n.a((ug2.h0) j5Var, true);
            } else if (j5Var instanceof ug2.y) {
                vg2.b item = (vg2.b) j5Var;
                kotlin.jvm.internal.o.g(item, "item");
                String strConcat = item.f381533q;
                String string = strConcat == null ? "" : strConcat;
                q04 q04Var = item.getFeedObject().isLiveFeed() ? (q04) ph5.n0.V(item.getFeedObject().getLiveMediaList()) : (q04) ph5.n0.V(item.getFeedObject().getMediaList());
                if (string.length() == 0) {
                    string = j4.f304079a.y(q04Var, 1);
                    if (!(string.length() > 0)) {
                        if (strConcat == null) {
                            String string2 = q04Var.getString(16);
                            boolean z16 = x8.f182599a;
                            if (string2 == null) {
                                string2 = "";
                            }
                            String string3 = q04Var.getString(20);
                            if (string3 == null) {
                                string3 = "";
                            }
                            strConcat = string2.concat(string3);
                        }
                        string = strConcat;
                    }
                }
                if (x8.K0(string)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(q04Var.getString(1));
                    String string4 = q04Var.getString(19);
                    sb6.append(string4 != null ? string4 : "");
                    string = sb6.toString();
                }
                oe2.p1 p1Var = oe2.p1.f319052a;
                p1Var.e().b(new z3(string, f40.f119621e), p1Var.h(oe2.o1.f319041w)).a();
            }
        }
    }
}
