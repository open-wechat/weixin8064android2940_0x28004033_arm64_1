package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.d21;
import wq4.th1;

/* loaded from: classes3.dex */
public final class tn implements rb2.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ un f113222a;

    public tn(un unVar) {
        this.f113222a = unVar;
    }

    @Override // rb2.f0
    public void a(int i16, int i17, String str, d21 resp) {
        Object next;
        Object next2;
        Object next3;
        kotlin.jvm.internal.o.g(resp, "resp");
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMicRecommAnchorsCardPanelWidget", "doGetMicCandidateList resp.contacts:" + resp.getList(1).size(), null);
        this.f113222a.f113330g.clear();
        if (resp.getList(1) != null) {
            ArrayList arrayList = this.f113222a.f113330g;
            LinkedList list = resp.getList(1);
            kotlin.jvm.internal.o.f(list, "getContacts(...)");
            un unVar = this.f113222a;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next4 = it.next();
                th1 th1Var = (th1) next4;
                List list2 = ((zd2.d4) unVar.f113324a.a(zd2.d4.class)).f443706s;
                kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserList>(...)");
                synchronized (list2) {
                    Iterator it5 = list2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it5.next();
                        String str2 = ((xd2.p) next3).f422721c;
                        FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
                        if (kotlin.jvm.internal.o.b(str2, finderContact != null ? finderContact.getUsername() : null)) {
                            break;
                        }
                    }
                }
                if (next3 == null) {
                    arrayList2.add(next4);
                }
            }
            un unVar2 = this.f113222a;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                th1 th1Var2 = (th1) obj;
                List list3 = ((zd2.d4) unVar2.f113324a.a(zd2.d4.class)).f443698o;
                kotlin.jvm.internal.o.f(list3, "<get-linkMicUserList>(...)");
                synchronized (list3) {
                    Iterator it6 = list3.iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it6.next();
                        String str3 = ((xd2.p) next2).f422721c;
                        FinderContact finderContact2 = (FinderContact) th1Var2.getCustom(0);
                        if (kotlin.jvm.internal.o.b(str3, finderContact2 != null ? finderContact2.getUsername() : null)) {
                            break;
                        }
                    }
                }
                if (next2 == null) {
                    arrayList3.add(obj);
                }
            }
            un unVar3 = this.f113222a;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                th1 th1Var3 = (th1) obj2;
                List list4 = ((zd2.d4) unVar3.f113324a.a(zd2.d4.class)).f443699p;
                kotlin.jvm.internal.o.f(list4, "<get-recomApplylinkMicUserList>(...)");
                synchronized (list4) {
                    Iterator it7 = list4.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it7.next();
                        String str4 = ((xd2.p) next).f422721c;
                        FinderContact finderContact3 = (FinderContact) th1Var3.getCustom(0);
                        if (kotlin.jvm.internal.o.b(str4, finderContact3 != null ? finderContact3.getUsername() : null)) {
                            break;
                        }
                    }
                }
                if (!(((xd2.p) next) != null ? r7.l() : false)) {
                    arrayList4.add(obj2);
                }
            }
            arrayList.addAll(arrayList4);
            ah0.v.V(new sn(this.f113222a));
        }
    }
}
