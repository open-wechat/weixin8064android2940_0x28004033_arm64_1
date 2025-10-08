package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import vz1.d2;
import vz1.g4;

/* loaded from: classes13.dex */
public class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f95416d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f95417e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f95418f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f95419g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f95420h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r1 f95421i;

    public o1(r1 r1Var, boolean z16, List list, List list2, List list3, int i16) {
        this.f95421i = r1Var;
        this.f95416d = z16;
        this.f95417e = list;
        this.f95418f = list2;
        this.f95419g = list3;
        this.f95420h = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        boolean z16 = this.f95416d;
        int i16 = 0;
        r1 r1Var = this.f95421i;
        if (z16) {
            r1Var.f95441b.clear();
            r1Var.f95449j = 0;
            r1Var.f95448i = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().V3(this.f95417e, this.f95418f, this.f95419g);
            r1Var.f95447h = r1Var.f95448i.size();
        }
        int i17 = Integer.MAX_VALUE;
        int i18 = this.f95420h;
        if (i18 >= 0) {
            int i19 = r1Var.f95447h;
            if (i19 - i18 > Integer.MAX_VALUE) {
                i17 = i19 - i18;
            }
        }
        m2.j("MicroMsg.MediaHistoryGalleryPresenter", "offset:%s limit:%s", Integer.valueOf(i18), Integer.valueOf(i17));
        LinkedList linkedList = new LinkedList();
        while (linkedList.size() < i17 && r1Var.f95449j < r1Var.f95448i.size()) {
            int i26 = r1Var.f95449j;
            int size = i26 + i17;
            if (size > r1Var.f95448i.size()) {
                size = r1Var.f95448i.size();
            }
            List listA = r1.a(r1Var, r1Var.f95448i.subList(i26, size));
            r1Var.f95449j = size;
            Iterator it = ((ArrayList) listA).iterator();
            long j17 = -1;
            while (it.hasNext()) {
                List listB = r1.b(r1Var, (d2) it.next());
                int i27 = i16;
                while (true) {
                    ArrayList arrayList = (ArrayList) listB;
                    if (i27 < arrayList.size()) {
                        w0 w0Var = (w0) arrayList.get(i27);
                        r1 r1Var2 = r1Var;
                        long jA = com.tencent.mm.ui.gridviewheaders.a.e().a(new Date(w0Var.f95461d));
                        if (jA != j17) {
                            j16 = jA;
                            linkedList.add(new w0(w0Var.f95461d));
                        } else {
                            j16 = jA;
                        }
                        linkedList.add(w0Var);
                        i27++;
                        r1Var = r1Var2;
                        j17 = j16;
                        i16 = 0;
                    }
                }
            }
            r1 r1Var3 = r1Var;
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "traverse until size ok. start:%s, end:%s, idListSize:%s, limit:%s, linklistSize:%s", Integer.valueOf(i26), Integer.valueOf(size), Integer.valueOf(r1Var3.f95448i.size()), Integer.valueOf(i17), Integer.valueOf(linkedList.size()));
            r1Var = r1Var3;
            i16 = 0;
        }
        r1 r1Var4 = r1Var;
        int size2 = linkedList.size();
        r1Var4.f95441b.addAll(0, linkedList);
        linkedList.clear();
        m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[loadData] %s", Integer.valueOf(r1Var4.f95441b.size()));
        x3.h(new n1(this, size2));
    }
}
