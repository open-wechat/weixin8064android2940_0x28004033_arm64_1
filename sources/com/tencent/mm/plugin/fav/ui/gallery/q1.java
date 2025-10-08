package com.tencent.mm.plugin.fav.ui.gallery;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import vz1.d2;
import vz1.g4;

/* loaded from: classes13.dex */
public class q1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f95429d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95430e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r1 f95431f;

    public q1(r1 r1Var, boolean z16, int i16) {
        this.f95431f = r1Var;
        this.f95429d = z16;
        this.f95430e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f95429d;
        r1 r1Var = this.f95431f;
        if (z16) {
            r1Var.f95441b.clear();
            r1Var.f95449j = 0;
            ArrayList arrayList = new ArrayList();
            arrayList.add(21);
            r1Var.f95448i = ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).cb().V3(null, null, arrayList);
            r1Var.f95447h = r1Var.f95448i.size();
        }
        int i16 = Integer.MAX_VALUE;
        int i17 = this.f95430e;
        if (i17 >= 0) {
            int i18 = r1Var.f95447h;
            if (i18 - i17 > Integer.MAX_VALUE) {
                i16 = i18 - i17;
            }
        }
        m2.j("MicroMsg.MediaHistoryGalleryPresenter", "offset:%s limit:%s", Integer.valueOf(i17), Integer.valueOf(i16));
        LinkedList linkedList = new LinkedList();
        while (linkedList.size() < i16 && r1Var.f95449j < r1Var.f95448i.size()) {
            int i19 = r1Var.f95449j;
            int size = i19 + i16;
            if (size > r1Var.f95448i.size()) {
                size = r1Var.f95448i.size();
            }
            List listA = r1.a(r1Var, r1Var.f95448i.subList(i19, size));
            r1Var.f95449j = size;
            Iterator it = ((ArrayList) listA).iterator();
            while (it.hasNext()) {
                linkedList.addAll(r1.b(r1Var, (d2) it.next()));
            }
            m2.j("MicroMsg.MediaHistoryGalleryPresenter", "traverse until size ok. start:%s, end:%s, idListSize:%s, limit:%s, linklistSize:%s", Integer.valueOf(i19), Integer.valueOf(size), Integer.valueOf(r1Var.f95448i.size()), Integer.valueOf(i16), Integer.valueOf(linkedList.size()));
        }
        int size2 = linkedList.size();
        r1Var.f95441b.addAll(0, linkedList);
        linkedList.clear();
        m2.j("MicroMsg.MediaHistoryGalleryPresenter", "[loadData] %s", Integer.valueOf(r1Var.f95441b.size()));
        x3.h(new p1(this, size2));
    }
}
