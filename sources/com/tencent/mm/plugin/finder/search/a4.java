package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ok;
import com.tencent.mm.vfs.w6;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import nt0.kc;
import wq4.ch2;

/* loaded from: classes2.dex */
public final class a4 {

    /* renamed from: a, reason: collision with root package name */
    public final int f118179a;

    /* renamed from: b, reason: collision with root package name */
    public final int f118180b;

    /* renamed from: c, reason: collision with root package name */
    public zo.v f118181c;

    /* renamed from: d, reason: collision with root package name */
    public final MMActivity f118182d;

    /* renamed from: e, reason: collision with root package name */
    public final LinearLayout f118183e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f118184f;

    /* renamed from: g, reason: collision with root package name */
    public final ListView f118185g;

    /* renamed from: h, reason: collision with root package name */
    public final y3 f118186h;

    /* renamed from: i, reason: collision with root package name */
    public List f118187i;

    public a4(MMActivity activity, di5.q onHotWordClickListener) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(onHotWordClickListener, "onHotWordClickListener");
        this.f118182d = activity;
        View viewFindViewById = activity.findViewById(R.id.fvn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewFindViewById;
        this.f118183e = linearLayout;
        View viewFindViewById2 = activity.findViewById(R.id.fvp);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f118184f = (TextView) viewFindViewById2;
        View viewFindViewById3 = activity.findViewById(R.id.fvo);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ListView listView = (ListView) viewFindViewById3;
        this.f118185g = listView;
        y3 y3Var = new y3(this);
        this.f118186h = y3Var;
        listView.setAdapter((ListAdapter) y3Var);
        listView.setOnItemClickListener(new t3(this, activity, onHotWordClickListener));
        linearLayout.setOnTouchListener(new u3(activity));
        this.f118179a = ok.d(activity).x - is4.a.h(activity, R.dimen.f36539dj);
        this.f118180b = is4.a.h(activity, R.dimen.f36490c9);
        c();
    }

    public final void a(List list, boolean z16) {
        kc.e();
        if (z16) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HOT_LIST_SEARCH_REQUEST_ID_STRING, UUID.randomUUID().toString());
        }
        this.f118187i = list;
        StringBuilder sb6 = new StringBuilder("onHotWordsChange : ");
        sb6.append(list);
        sb6.append(" size: ");
        sb6.append(list != null ? list.size() : -1);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopularListLogic", sb6.toString(), null);
        LinearLayout linearLayout = this.f118183e;
        if (list == null) {
            linearLayout.setVisibility(8);
            return;
        }
        boolean zIsEmpty = list.isEmpty();
        y3 y3Var = this.f118186h;
        if (zIsEmpty) {
            linearLayout.setVisibility(8);
            y3Var.notifyDataSetChanged();
        } else {
            linearLayout.setVisibility(0);
            y3Var.notifyDataSetChanged();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            r14 = this;
            android.widget.ListView r0 = r14.f118185g
            int r1 = r0.getFirstVisiblePosition()
            int r0 = r0.getLastVisiblePosition()
            if (r1 > r0) goto L96
        Lc:
            java.util.List r2 = r14.f118187i
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L2a
            if (r1 < 0) goto L1c
            int r5 = r2.size()
            if (r1 >= r5) goto L1c
            r5 = 1
            goto L1d
        L1c:
            r5 = r3
        L1d:
            if (r5 == 0) goto L20
            goto L21
        L20:
            r2 = r4
        L21:
            if (r2 == 0) goto L2a
            java.lang.Object r2 = r2.get(r1)
            wq4.vl2 r2 = (wq4.vl2) r2
            goto L2b
        L2a:
            r2 = r4
        L2b:
            if (r2 == 0) goto L90
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            com.tencent.mm.storage.y2 r6 = com.tencent.mm.storage.y2.USERINFO_FINDER_HOT_LIST_SEARCH_REQUEST_ID_STRING
            java.lang.String r7 = ""
            java.lang.String r11 = r5.v(r6, r7)
            java.lang.String r5 = r2.getString(r3)
            if (r5 == 0) goto L4c
            java.lang.String r6 = ","
            java.lang.String r8 = "$"
            java.lang.String r3 = wk5.i0.r(r5, r6, r8, r3)
            goto L4d
        L4c:
            r3 = r4
        L4d:
            java.lang.Class<fk2.f3> r5 = fk2.f3.class
            bv4.m r5 = bv4.n0.c(r5)
            fk2.f3 r5 = (fk2.f3) r5
            r6 = 5
            java.lang.String r6 = r2.getString(r6)
            if (r6 != 0) goto L5d
            r6 = r7
        L5d:
            r7 = 1
            r8 = 1
            r9 = 1
            java.lang.String r10 = "context"
            com.tencent.mm.ui.MMActivity r12 = r14.f118182d
            kotlin.jvm.internal.o.g(r12, r10)
            d05.z r10 = d05.z.f207384a
            d05.v r10 = r10.a(r12)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.jz> r12 = com.tencent.mm.plugin.finder.viewmodel.component.jz.class
            androidx.lifecycle.c1 r10 = r10.a(r12)
            com.tencent.mm.plugin.finder.viewmodel.component.jz r10 = (com.tencent.mm.plugin.finder.viewmodel.component.jz) r10
            if (r10 == 0) goto L7b
            wq4.al2 r4 = r10.J3()
        L7b:
            r10 = r4
            r4 = 7
            long r12 = r2.getLong(r4)
            java.lang.String r12 = ah0.v.t(r12)
            r2 = r5
            r4 = r6
            r5 = r1
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r12
            r2.Ra(r3, r4, r5, r6, r7, r8, r9, r10, r11)
        L90:
            if (r1 == r0) goto L96
            int r1 = r1 + 1
            goto Lc
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.search.a4.b():void");
    }

    public final void c() {
        LinearLayout linearLayout = this.f118183e;
        if (linearLayout.getParent() instanceof ViewGroup) {
            ViewParent parent = linearLayout.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).setBackgroundColor(this.f118182d.getResources().getColor(R.color.BW_93));
        }
    }

    public final void d() throws Throwable {
        ch2 ch2Var = x3.f118538c;
        LinkedList list = null;
        if (ch2Var == null && !x3.f118536a) {
            if (ch2Var == null) {
                x3.f118538c = new ch2();
            }
            byte[] bArrO = w6.O(j9.f96811l + "popular.info", 0, -1);
            try {
                ch2 ch2Var2 = x3.f118538c;
                if (ch2Var2 != null) {
                    ch2Var2.parseFrom(bArrO);
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.PopularDataManager", "read from File", null);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("Finder.PopularDataManager", e16, "", new Object[0]);
            }
            x3.f118536a = true;
        }
        ch2 ch2Var3 = x3.f118538c;
        if (ch2Var3 != null) {
            boolean z16 = ((long) kc.e()) - ch2Var3.getLong(0) < 60 && ch2Var3.getList(1).size() > 0;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.PopularDataManager", "cur: " + kc.e() + "  lastUpdateTime : " + ch2Var3.getLong(0) + " isValid: " + z16, null);
            if (z16) {
                list = ch2Var3.getList(1);
            }
        }
        LinearLayout linearLayout = this.f118183e;
        if (list == null) {
            linearLayout.setVisibility(8);
            return;
        }
        linearLayout.setVisibility(0);
        linearLayout.requestFocus();
        List list2 = this.f118187i;
        if (list2 != null) {
            list2.isEmpty();
        }
        a(list, false);
    }
}
