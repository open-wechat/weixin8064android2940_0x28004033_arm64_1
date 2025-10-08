package com.tencent.mm.ui.chatting.gallery;

import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class g1 {

    /* renamed from: o */
    public static int f188928o = 100000;

    /* renamed from: a */
    public final String f188929a;

    /* renamed from: c */
    public int f188931c;

    /* renamed from: d */
    public int f188932d;

    /* renamed from: e */
    public int f188933e;

    /* renamed from: h */
    public int f188936h;

    /* renamed from: i */
    public int f188937i;

    /* renamed from: j */
    public int f188938j;

    /* renamed from: k */
    public final n0 f188939k;

    /* renamed from: f */
    public boolean f188934f = false;

    /* renamed from: g */
    public boolean f188935g = false;

    /* renamed from: l */
    public final HashMap f188940l = new HashMap();

    /* renamed from: m */
    public final HashMap f188941m = new HashMap();

    /* renamed from: n */
    public final com.tencent.mm.sdk.platformtools.q3 f188942n = new com.tencent.mm.sdk.platformtools.q3();

    /* renamed from: b */
    public List f188930b = new LinkedList();

    public g1(long j16, String str, n0 n0Var, Boolean bool, int i16) {
        this.f188929a = str;
        this.f188939k = n0Var;
        boolean z16 = n0Var.f189151s;
        ImageGalleryUI imageGalleryUI = n0Var.f189142g;
        if (z16) {
            ((LinkedList) this.f188930b).add(m0.o(str, imageGalleryUI));
            f188928o = 0;
            return;
        }
        f188928o = 100000;
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
            StringBuilder sb6 = new StringBuilder("MicroMsg.AutoList <init>, currentMsg does not exist, currentMsgId = ");
            sb6.append(j16);
            sb6.append(", stack = ");
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(new com.tencent.mm.sdk.platformtools.c4());
            nh5.a.g(sb6.toString(), false);
            return;
        }
        ((LinkedList) this.f188930b).add(i8VarCh);
        if (n0Var.f189154v == null) {
            if (i16 == 1) {
                return;
            }
        }
        if (i16 == 2) {
            return;
        }
        rg0.j1.e().j(new e1(this, j16, bool, n0Var));
        imageGalleryUI.f188667o3 = new f1(this, j16, n0Var);
    }

    public static void a(g1 g1Var, boolean z16, long j16) {
        if (z16) {
            g1Var.getClass();
            g1Var.f188930b = new LinkedList();
            com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(g1Var.f188929a, j16);
            if (i8VarCh == null || i8VarCh.getMsgId() == 0) {
                StringBuilder sb6 = new StringBuilder("MicroMsg.AutoList <init>, currentMsg does not exist, currentMsgId = ");
                sb6.append(j16);
                sb6.append(", stack = ");
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                sb6.append(new com.tencent.mm.sdk.platformtools.c4());
                nh5.a.g(sb6.toString(), false);
                return;
            }
            ((LinkedList) g1Var.f188930b).add(i8VarCh);
        }
        int i16 = g1Var.f188936h;
        g1Var.f188931c = i16;
        g1Var.f188932d = g1Var.f188937i;
        g1Var.f188933e = g1Var.f188938j;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "totalCount %s min %s start %s", Integer.valueOf(i16), Integer.valueOf(g1Var.f188932d), Integer.valueOf(g1Var.f188933e));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "min spent : %s", Long.valueOf(System.currentTimeMillis() - System.currentTimeMillis()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        g1Var.c(j16, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "loadMsgInfo spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        g1Var.c(j16, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "loadMsgInfo spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2));
        n0 n0Var = g1Var.f188939k;
        n0Var.notifyDataSetChanged();
        ImageGalleryUI imageGalleryUI = n0Var.f189142g;
        if (imageGalleryUI.isFinishing()) {
            return;
        }
        int i17 = f188928o;
        if (i17 > 0) {
            SparseArray sparseArray = n0Var.f367770f;
            n0Var.d(i17 - 1, (View) sparseArray.get(i17 - 1), imageGalleryUI.f188665o);
            if (z16) {
                int i18 = f188928o + 1;
                n0Var.d(i18, (View) sparseArray.get(i18), imageGalleryUI.f188665o);
            }
        }
        g1Var.f188934f = true;
    }

    public com.tencent.mm.storage.i8 b(int i16) {
        int i17 = (i16 - f188928o) + this.f188933e;
        int size = (this.f188932d + ((LinkedList) this.f188930b).size()) - 1;
        int i18 = this.f188932d;
        if (i17 < i18 || i17 > size) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoList", "get, invalid pos " + i17 + ", min = " + this.f188932d + ", max = " + size, null);
            return null;
        }
        if (i17 == i18) {
            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) ((LinkedList) this.f188930b).get(0);
            if (this.f188934f && this.f188935g) {
                c(i8Var.getMsgId(), false);
            }
            return i8Var;
        }
        if (i17 == size && size < this.f188931c - 1) {
            LinkedList linkedList = (LinkedList) this.f188930b;
            com.tencent.mm.storage.i8 i8Var2 = (com.tencent.mm.storage.i8) linkedList.get(linkedList.size() - 1);
            if (this.f188934f && this.f188935g) {
                c(i8Var2.getMsgId(), true);
            }
            return i8Var2;
        }
        if (i17 - i18 < ((LinkedList) this.f188930b).size()) {
            return (com.tencent.mm.storage.i8) ((LinkedList) this.f188930b).get(i17 - this.f188932d);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoList", "get error, invalid pos " + i17 + ", min = " + this.f188932d + ", max = " + size, null);
        return null;
    }

    public final void c(long j16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "start loadMsgInfo, currentMsgId = " + j16 + ", forward = " + z16, null);
        List listM = n0.C ? nt0.n8.b().k().m(this.f188929a, n0.B, j16, 10, z16) : ((com.tencent.mm.storage.k8) nt0.n8.b().v()).z4(this.f188929a, j16, 10, z16);
        if (listM == null || listM.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AutoList", "loadMsgInfo fail, addedMsgList is null, forward = " + z16, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "loadMsgInfo done, new added list, size = " + listM.size() + ", forward = " + z16, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < listM.size(); i16++) {
            if (n0.M((com.tencent.mm.storage.i8) listM.get(i16)) || n0.L((com.tencent.mm.storage.i8) listM.get(i16))) {
                arrayList.add(Long.valueOf(((com.tencent.mm.storage.i8) listM.get(i16)).getMsgId()));
            }
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        for (com.tencent.mm.modelimage.e0 e0Var : com.tencent.mm.modelimage.c2.ya().H2(this.f188929a, (Long[]) arrayList.toArray(new Long[0])).values()) {
            this.f188941m.put(Long.valueOf(e0Var.f66876a), e0Var);
            long j17 = e0Var.f66877b;
            if (j17 != 0) {
                this.f188940l.put(Long.valueOf(j17), e0Var);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "loadImgInfo spent : %s", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        if (z16) {
            this.f188930b.addAll(listM);
            return;
        }
        this.f188930b.addAll(0, listM);
        int size = this.f188932d - listM.size();
        this.f188932d = size;
        if (size < 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AutoList", "loadMsgInfo fail, min should not be minus, min = " + this.f188932d, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoList", "min from " + (this.f188932d + listM.size()) + " to " + this.f188932d, null);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("AutoList, Size = " + this.f188930b.size());
        sb6.append("; Content = {");
        Iterator it = this.f188930b.iterator();
        while (it.hasNext()) {
            sb6.append(((com.tencent.mm.storage.i8) it.next()).getMsgId());
            sb6.append(",");
        }
        sb6.append("}");
        return sb6.toString();
    }
}
