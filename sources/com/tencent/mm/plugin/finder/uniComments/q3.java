package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UniCommentChangeEvent;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import pp2.ia;

/* loaded from: classes2.dex */
public class q3 implements g2, c65.b, s3, c75.x, c75.y {
    public static final h2 F = new h2(null);
    public UniCommentDrawer A;
    public boolean B;
    public final IListener C;
    public Dialog D;
    public final m2 E;

    /* renamed from: d */
    public final Context f122591d;

    /* renamed from: e */
    public int f122592e;

    /* renamed from: f */
    public final p4 f122593f;

    /* renamed from: g */
    public final CopyOnWriteArraySet f122594g;

    /* renamed from: h */
    public em2.b f122595h;

    /* renamed from: i */
    public int f122596i;

    /* renamed from: m */
    public a5 f122597m;

    /* renamed from: n */
    public j2 f122598n;

    /* renamed from: o */
    public volatile com.tencent.mm.protobuf.g f122599o;

    /* renamed from: p */
    public boolean f122600p;

    /* renamed from: q */
    public boolean f122601q;

    /* renamed from: r */
    public boolean f122602r;

    /* renamed from: s */
    public boolean f122603s;

    /* renamed from: t */
    public long f122604t;

    /* renamed from: u */
    public boolean f122605u;

    /* renamed from: v */
    public boolean f122606v;

    /* renamed from: w */
    public volatile boolean f122607w;

    /* renamed from: x */
    public pj0.t f122608x;

    /* renamed from: y */
    public boolean f122609y;

    /* renamed from: z */
    public boolean f122610z;

    public q3(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f122591d = context;
        this.f122592e = 58;
        this.f122593f = new p4();
        this.f122594g = new CopyOnWriteArraySet();
        this.f122596i = 2;
        this.f122601q = true;
        this.f122603s = true;
        this.f122607w = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.C = new IListener<UniCommentChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.uniComments.UniCommentDrawerPresenter$commentChangeEventListener$1
            {
                this.__eventId = 1991739851;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r8) {
                /*
                    r7 = this;
                    com.tencent.mm.autogen.events.UniCommentChangeEvent r8 = (com.tencent.mm.autogen.events.UniCommentChangeEvent) r8
                    java.lang.String r0 = "event"
                    kotlin.jvm.internal.o.g(r8, r0)
                    r0 = 1
                    com.tencent.mm.plugin.finder.uniComments.q3 r1 = r7.f122365d
                    r2 = 0
                    dl.lz r3 = r8.f52248g
                    if (r3 == 0) goto L25
                    long r3 = r3.f213551a
                    em2.b r5 = r1.f122595h
                    if (r5 == 0) goto L1e
                    int r5 = r5.f222085f
                    long r5 = (long) r5
                    int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
                    if (r3 != 0) goto L25
                    r3 = r0
                    goto L26
                L1e:
                    java.lang.String r8 = "feedObj"
                    kotlin.jvm.internal.o.o(r8)
                    r8 = 0
                    throw r8
                L25:
                    r3 = r2
                L26:
                    if (r3 != 0) goto L2a
                    r0 = r2
                    goto L55
                L2a:
                    com.tencent.mm.plugin.finder.uniComments.l2 r2 = new com.tencent.mm.plugin.finder.uniComments.l2
                    r2.<init>(r8, r1)
                    java.lang.Thread r8 = java.lang.Thread.currentThread()
                    android.os.Looper r3 = android.os.Looper.getMainLooper()
                    java.lang.Thread r3 = r3.getThread()
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r3)
                    if (r8 == 0) goto L45
                    r2.invoke()
                    goto L55
                L45:
                    com.tencent.mm.plugin.finder.uniComments.a5 r8 = r1.f122597m
                    if (r8 == 0) goto L55
                    com.tencent.mm.plugin.finder.uniComments.UniCommentDrawer r8 = r8.h()
                    com.tencent.mm.plugin.finder.uniComments.k2 r1 = new com.tencent.mm.plugin.finder.uniComments.k2
                    r1.<init>(r2)
                    r8.post(r1)
                L55:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.UniCommentDrawerPresenter$commentChangeEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.E = new m2(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List c(com.tencent.mm.plugin.finder.uniComments.q3 r17, java.util.List r18) {
        /*
            r17.getClass()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r18.iterator()
            r2 = 0
            r3 = r2
        Le:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto Lc7
            java.lang.Object r4 = r1.next()
            int r5 = r3 + 1
            r6 = 0
            if (r3 < 0) goto Lc3
            fm2.i r4 = (fm2.i) r4
            r0.add(r4)
            fm2.c r7 = r4.f231789d
            long r7 = r7.Q0()
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto Lbc
            fm2.c r7 = r4.f231789d
            java.util.LinkedList r7 = r7.J0()
            int r7 = r7.size()
            if (r7 <= 0) goto Lbc
            int r7 = r18.size()
            r8 = 1
            int r7 = r7 - r8
            if (r3 >= r7) goto L58
            r3 = r18
            java.lang.Object r7 = r3.get(r5)
            fm2.i r7 = (fm2.i) r7
            fm2.c r7 = r7.f231789d
            long r11 = r7.Q0()
            int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r7 != 0) goto L55
            goto L5a
        L55:
            r10 = r17
            goto Lc0
        L58:
            r3 = r18
        L5a:
            com.tencent.mm.plugin.finder.storage.a20 r7 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r7 = com.tencent.mm.plugin.finder.storage.a20.U
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            o32.g r7 = (o32.g) r7
            java.lang.Object r7 = r7.p()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            if (r7 != r8) goto L55
            fm2.c r7 = r4.f231789d
            java.util.LinkedList r7 = r7.J0()
            int r7 = r7.size()
            r9 = r2
        L7d:
            if (r9 >= r7) goto Lb0
            fm2.c r10 = r4.f231789d
            java.util.LinkedList r10 = r10.J0()
            java.lang.Object r10 = r10.remove()
            r12 = r10
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r12 = (com.tencent.mm.protocal.protobuf.FinderCommentInfo) r12
            dm2.c r11 = dm2.c.f214997a
            kotlin.jvm.internal.o.d(r12)
            r10 = r17
            em2.b r13 = r10.f122595h
            if (r13 == 0) goto Laa
            int r13 = r13.f222085f
            long r13 = (long) r13
            long r15 = r4.getItemId()
            fm2.i r11 = r11.b(r12, r13, r15)
            r11.f231796n = r8
            r0.add(r11)
            int r9 = r9 + 1
            goto L7d
        Laa:
            java.lang.String r0 = "feedObj"
            kotlin.jvm.internal.o.o(r0)
            throw r6
        Lb0:
            r10 = r17
            int r6 = r4.f231795m
            int r6 = r6 - r7
            r4.f231795m = r6
            if (r6 >= 0) goto Lc0
            r4.f231795m = r2
            goto Lc0
        Lbc:
            r10 = r17
            r3 = r18
        Lc0:
            r3 = r5
            goto Le
        Lc3:
            ph5.c0.p()
            throw r6
        Lc7:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.q3.c(com.tencent.mm.plugin.finder.uniComments.q3, java.util.List):java.util.List");
    }

    public static final void f(q3 q3Var, List itemList, fm2.i rootComment, boolean z16) {
        int i16;
        a5 a5Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        int i17;
        p4 p4Var = q3Var.f122593f;
        p4Var.getClass();
        kotlin.jvm.internal.o.g(itemList, "itemList");
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        List listC = p4Var.c(itemList);
        ArrayList arrayList = (ArrayList) listC;
        if (arrayList.size() > 1) {
            ph5.g0.t(listC, new o4());
        }
        int iE = p4Var.e(rootComment.f231789d.y0(), z16);
        p4Var.f122584a.addAll(iE, listC);
        Integer numValueOf = Integer.valueOf(iE);
        Integer numValueOf2 = Integer.valueOf(arrayList.size());
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "insertLevel2CommentsAndNotify, positionInsert:" + iIntValue + ", itemCount:" + iIntValue2 + ", level2Comments size:" + itemList.size() + ", down:" + z16 + ", rootCommentId:" + rootComment.getItemId(), null);
        if (iIntValue2 < 0 || iIntValue < 0 || iIntValue >= p4Var.f() || (i16 = iIntValue + iIntValue2) > p4Var.f() || (a5Var = q3Var.f122597m) == null || (recyclerView = a5Var.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        if (iIntValue2 > 0) {
            adapter.notifyItemRangeInserted(iIntValue, iIntValue2);
        }
        if (!z16 || (i17 = iIntValue - 1) < 0) {
            if (z16 || i16 >= p4Var.f()) {
                return;
            }
            adapter.notifyItemChanged(i16, 1);
            return;
        }
        adapter.notifyItemChanged(i17, 1);
        a5 a5Var2 = q3Var.f122597m;
        if (a5Var2 != null) {
            RefreshLoadMoreLayout.r(a5Var2.s(), false, null, w2.f122666d, 3, null);
        }
    }

    public void E(ImageView view, int i16) {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        Object objPutIfAbsent;
        kotlin.jvm.internal.o.g(view, "view");
        if (i16 < 0) {
            return;
        }
        fm2.i iVarD = this.f122593f.d(i16);
        am2.n nVar = am2.n.f4461f;
        if (this.f122595h == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        boolean z16 = !nVar.b(r4.f222085f, iVarD.f231789d, this.f122596i);
        h2 h2Var = F;
        if (this.f122595h == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        h2Var.a(null, z16 ? 3L : 4L, 1L);
        if (this.f122591d instanceof MMFragmentActivity) {
            int i17 = this.f122596i != 2 ? 3 : 2;
            em2.b bVar = this.f122595h;
            if (bVar == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            fm2.c comment = iVarD.f231789d;
            kotlin.jvm.internal.o.g(comment, "comment");
            am2.t tVar = new am2.t(bVar, comment, z16, i17, null);
            ConcurrentHashMap concurrentHashMap = nVar.f4464c;
            Long lValueOf = Long.valueOf(bVar.a());
            Object concurrentHashMap2 = concurrentHashMap.get(lValueOf);
            if (concurrentHashMap2 == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (concurrentHashMap2 = new ConcurrentHashMap()))) != null) {
                concurrentHashMap2 = objPutIfAbsent;
            }
            ((ConcurrentHashMap) concurrentHashMap2).put(new am2.k(comment.y0(), i17), tVar);
            nVar.f4462a.b(new am2.q(tVar), new am2.l(nVar, tVar));
        }
        a5 a5Var = this.f122597m;
        if (a5Var == null || (recyclerView = a5Var.s().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyItemChanged(i16, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int F() {
        /*
            r3 = this;
            com.tencent.mm.plugin.finder.uniComments.p4 r0 = r3.f122593f
            java.util.ArrayList r0 = r0.f122584a
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.L0(r0)
            if (r1 != 0) goto L2d
            java.lang.Object r0 = ph5.n0.X(r0)
            fm2.i r0 = (fm2.i) r0
            r1 = 0
            if (r0 == 0) goto L29
            fm2.c r0 = r0.f231789d
            if (r0 == 0) goto L29
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r0 = r0.D0()
            int r0 = r0.getExtFlag()
            r2 = 1
            r0 = r0 & r2
            if (r0 <= 0) goto L25
            r0 = r2
            goto L26
        L25:
            r0 = r1
        L26:
            if (r0 != r2) goto L29
            goto L2a
        L29:
            r2 = r1
        L2a:
            if (r2 == 0) goto L2d
            goto L2e
        L2d:
            r1 = -1
        L2e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.q3.F():int");
    }

    public final void J(boolean z16) {
        this.f122601q = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "set downContinue " + z16, null);
    }

    public final void L(boolean z16) {
        this.f122600p = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "set upContinue " + z16, null);
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!this.f122606v) {
            if (i16 < 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "onItemLongClick position:" + i16, null);
            } else {
                fm2.i iVarD = this.f122593f.d(i16);
                o55.r rVar = new o55.r(this.f122591d);
                em2.b bVar = this.f122595h;
                if (bVar == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                rVar.g(view, 0, 0L, new r4(iVarD, bVar.f222084e, this.f122596i == 1), new t4(iVarD, this.f122592e, new i3(this)), TouchableLayout.f200170d, TouchableLayout.f200171e);
            }
        }
        return false;
    }

    public int h() {
        ArrayList arrayList = this.f122593f.f122584a;
        if (x8.L0(arrayList)) {
            return -1;
        }
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            fm2.i iVar = (fm2.i) next;
            if (iVar.f231789d.Q0() == 0) {
                if (!((iVar.f231789d.D0().getExtFlag() & 1) > 0)) {
                    return i16;
                }
            }
            i16 = i17;
        }
        return -1;
    }

    public boolean i(fm2.i comment, boolean z16) {
        kotlin.jvm.internal.o.g(comment, "comment");
        long jQ0 = comment.f231789d.Q0();
        p4 p4Var = this.f122593f;
        boolean z17 = false;
        if (jQ0 == 0) {
            if (!z16) {
                return false;
            }
            p4Var.getClass();
            if (comment.getItemId() != 0) {
                Iterator it = p4Var.f122584a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((fm2.i) it.next()).f231789d.Q0() == comment.getItemId()) {
                        z17 = true;
                        break;
                    }
                }
            }
            return !z17;
        }
        int i16 = -1;
        if (z16) {
            p4Var.getClass();
            Iterator it5 = p4Var.f122584a.iterator();
            int i17 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next = it5.next();
                int i18 = i17 + 1;
                if (i17 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                fm2.i comment1 = (fm2.i) next;
                kotlin.jvm.internal.o.g(comment1, "comment1");
                if (!(comment1.getItemId() == comment.getItemId())) {
                    if (i16 >= 0 && p4Var.g(comment1, comment)) {
                        z17 = true;
                        break;
                    }
                } else {
                    i16 = i17;
                }
                i17 = i18;
            }
            return !z17;
        }
        p4Var.getClass();
        Iterator it6 = p4Var.f122584a.iterator();
        int i19 = 0;
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next2 = it6.next();
            int i26 = i19 + 1;
            if (i19 < 0) {
                ph5.c0.p();
                throw null;
            }
            fm2.i comment12 = (fm2.i) next2;
            kotlin.jvm.internal.o.g(comment12, "comment1");
            if (!(comment12.getItemId() == comment.getItemId())) {
                if (p4Var.g(comment12, comment)) {
                    i16 = i19;
                }
                i19 = i26;
            } else if (i16 >= 0 && i16 < i19) {
                z17 = true;
            }
        }
        return !z17;
    }

    public final int k() {
        StringBuilder sb6 = new StringBuilder("calculateCommentCount ");
        p4 p4Var = this.f122593f;
        sb6.append(p4Var.f());
        sb6.append(", ");
        em2.b bVar = this.f122595h;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        sb6.append(bVar.f222082c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", sb6.toString(), null);
        int iF = p4Var.f() + 0;
        em2.b bVar2 = this.f122595h;
        if (bVar2 != null) {
            return Math.max(iF, bVar2.f222082c);
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    @Override // c65.b
    public void keep(c65.a p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f122594g.add(p06);
    }

    public em2.b n() {
        em2.b bVar = this.f122595h;
        if (bVar != null) {
            return bVar;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    public final FinderCommentEditText o() {
        a5 a5Var = this.f122597m;
        if (a5Var != null) {
            return a5Var.l().getEditText();
        }
        return null;
    }

    @Override // gj2.a
    public void onDetach() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        if (this.f122607w) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "onDetach: can not detach, because it is not attached", null);
            return;
        }
        this.f122607w = true;
        this.f122609y = false;
        pj0.t tVar = this.f122608x;
        if (tVar != null) {
            tVar.f();
        }
        this.f122608x = null;
        a5 a5Var = this.f122597m;
        if (((a5Var == null || (recyclerView4 = a5Var.s().getRecyclerView()) == null) ? null : recyclerView4.getLayoutManager()) instanceof LinearLayoutManager) {
            a5 a5Var2 = this.f122597m;
            RecyclerView.LayoutManager layoutManager = (a5Var2 == null || (recyclerView3 = a5Var2.s().getRecyclerView()) == null) ? null : recyclerView3.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ((LinearLayoutManager) layoutManager).w();
        }
        a5 a5Var3 = this.f122597m;
        UniCommentFooter uniCommentFooterL = a5Var3 != null ? a5Var3.l() : null;
        if (uniCommentFooterL != null) {
            uniCommentFooterL.setFooterMode(0);
        }
        a5 a5Var4 = this.f122597m;
        if (a5Var4 != null && (recyclerView2 = a5Var4.s().getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
            adapter2.unregisterAdapterDataObserver(this.E);
        }
        Iterator it = this.f122594g.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        this.f122594g.clear();
        this.C.dead();
        em2.b bVar = this.f122595h;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        bVar.f222082c = k();
        Map map = b2.f122428a;
        em2.b bVar2 = this.f122595h;
        if (bVar2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        Map map2 = b2.f122428a;
        kotlin.jvm.internal.o.f(map2, "access$getCacheItems$cp(...)");
        map2.put(Long.valueOf(bVar2.a()), bVar2);
        StringBuilder sb6 = new StringBuilder("[onDetach] updateFeedCommentCount feedId=");
        if (this.f122595h == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        sb6.append(r6.f222085f);
        sb6.append(" commentCount ");
        sb6.append(k());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", sb6.toString(), null);
        if (this.f122602r || !this.f122603s) {
            this.f122593f.f122584a.clear();
        } else {
            if (this.f122604t != 0) {
                Iterator it5 = this.f122593f.f122584a.iterator();
                int i16 = 0;
                while (it5.hasNext()) {
                    Object next = it5.next();
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    fm2.i iVar = (fm2.i) next;
                    if (iVar.getItemId() == this.f122604t) {
                        iVar.f231794i = false;
                    }
                    i16 = i17;
                }
            }
            p4 p4Var = this.f122593f;
            p4Var.getClass();
            p4Var.f122584a.clear();
        }
        this.f122599o = null;
        L(false);
        J(true);
        FinderCommentEditText finderCommentEditTextO = o();
        if (finderCommentEditTextO != null) {
            finderCommentEditTextO.setText((CharSequence) null);
        }
        FinderCommentEditText finderCommentEditTextO2 = o();
        if (finderCommentEditTextO2 != null) {
            ((HashMap) finderCommentEditTextO2.pastedList).clear();
        }
        a5 a5Var5 = this.f122597m;
        RefreshLoadMoreLayout refreshLoadMoreLayoutS = a5Var5 != null ? a5Var5.s() : null;
        if (refreshLoadMoreLayoutS != null) {
            refreshLoadMoreLayoutS.setHasBottomMore(true);
        }
        a5 a5Var6 = this.f122597m;
        if (a5Var6 != null && (recyclerView = a5Var6.s().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        a5 a5Var7 = this.f122597m;
        RecyclerView recyclerView5 = a5Var7 != null ? a5Var7.s().getRecyclerView() : null;
        if (recyclerView5 != null) {
            recyclerView5.setLayoutFrozen(true);
        }
        a5 a5Var8 = this.f122597m;
        RefreshLoadMoreLayout refreshLoadMoreLayoutS2 = a5Var8 != null ? a5Var8.s() : null;
        if (refreshLoadMoreLayoutS2 != null) {
            refreshLoadMoreLayoutS2.setActionCallback(null);
        }
        this.f122597m = null;
    }

    public final Resources r() {
        a5 a5Var = this.f122597m;
        if (a5Var != null) {
            return a5Var.k().getResources();
        }
        return null;
    }

    public fm2.i s(long j16) {
        Object obj = null;
        if (j16 == 0) {
            return null;
        }
        Iterator it = this.f122593f.f122584a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((fm2.i) next).f231789d.y0() == j16) {
                obj = next;
                break;
            }
        }
        return (fm2.i) obj;
    }

    public void t(fm2.i rootComment, boolean z16) {
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        if (z16) {
            LinkedList linkedListJ0 = rootComment.f231789d.J0();
            if (!x8.L0(linkedListJ0)) {
                Iterator it = this.f122593f.f122584a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pj0.t tVar = this.f122608x;
                        if (tVar != null) {
                            tVar.b(new pj0.r(new v2(linkedListJ0, this, rootComment), null, 2, null));
                        }
                    } else if (((fm2.i) it.next()).f231789d.y0() == ((FinderCommentInfo) linkedListJ0.getFirst()).getCommentId()) {
                        break;
                    }
                }
            }
        }
        pj0.t tVar2 = this.f122608x;
        if (tVar2 != null) {
            tVar2.b(new pj0.r(new c3(rootComment, this, z16), null, 2, null));
        }
    }

    public void u(View view, int i16) {
        a5 a5Var;
        RecyclerView recyclerView;
        kotlin.jvm.internal.o.g(view, "view");
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "onClickResendComment position:" + i16, null);
        } else {
            if (this.f122593f.d(i16).f231789d.field_state != -1 || (a5Var = this.f122597m) == null || (recyclerView = a5Var.s().getRecyclerView()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/uniComments/UniCommentDrawerPresenter", "onClickResendComment", "(Landroid/view/View;I)V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/finder/uniComments/UniCommentDrawerPresenter", "onClickResendComment", "(Landroid/view/View;I)V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    public final void v(boolean z16) {
        if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "refreshData " + z16 + " return for teen mode", null);
            return;
        }
        pj0.t tVar = this.f122608x;
        if (tVar != null) {
            tVar.b(new pj0.r(new p3(z16, this), null, 2, null));
        }
    }

    public final void x() {
        if (this.B) {
            a5 a5Var = this.f122597m;
            TextView textViewO = a5Var != null ? a5Var.o() : null;
            if (textViewO == null) {
                return;
            }
            Resources resourcesR = r();
            textViewO.setText(resourcesR != null ? resourcesR.getString(R.string.cyd) : null);
            return;
        }
        if (k() <= 0) {
            a5 a5Var2 = this.f122597m;
            TextView textViewO2 = a5Var2 != null ? a5Var2.o() : null;
            if (textViewO2 == null) {
                return;
            }
            Resources resourcesR2 = r();
            textViewO2.setText(resourcesR2 != null ? resourcesR2.getString(R.string.cox) : null);
            return;
        }
        a5 a5Var3 = this.f122597m;
        TextView textViewO3 = a5Var3 != null ? a5Var3.o() : null;
        if (textViewO3 == null) {
            return;
        }
        Resources resourcesR3 = r();
        textViewO3.setText(resourcesR3 != null ? resourcesR3.getString(R.string.cpc, String.valueOf(k())) : null);
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder.getItemViewType() == 3 || this.f122606v) {
            return;
        }
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicUni.DrawerPresenter", "onItemClick position:" + i16, null);
            return;
        }
        fm2.i iVarD = this.f122593f.d(i16);
        if (iVarD.f231791f && ((FinderCollapsibleTextView) holder.n(R.id.c6d)).h()) {
            return;
        }
        int i17 = iVarD.f231789d.field_state;
        if ((i17 == 1 || i17 == -1) ? false : true) {
            a5 a5Var = this.f122597m;
            if (a5Var != null) {
                UniCommentFooter uniCommentFooterL = a5Var.l();
                int i18 = this.f122596i;
                fm2.c commentObj = iVarD.f231789d;
                boolean z16 = i18 == 2;
                kotlin.jvm.internal.o.g(commentObj, "commentObj");
                if (z16) {
                    String str = uniCommentFooterL.lastFromName;
                    StringBuilder sb6 = new StringBuilder(" ");
                    Resources resources = uniCommentFooterL.getResources();
                    bv4.m mVarC = bv4.n0.c(pa.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    sb6.append(resources.getString(R.string.ba1, uniCommentFooterL.i(pa.q4((pa) mVarC, commentObj.R0(), commentObj.K0(), false, 4, null))));
                    uniCommentFooterL.f(str, sb6.toString(), commentObj, true);
                } else {
                    uniCommentFooterL.f(uniCommentFooterL.lastFromName, " " + uniCommentFooterL.getResources().getString(R.string.ba1, uniCommentFooterL.i(commentObj.K0())), commentObj, true);
                }
                uniCommentFooterL.getEditText().setShowSoftInputOnFocus(true);
                uniCommentFooterL.getEditText().requestFocus();
                uniCommentFooterL.m(true);
            }
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            int i19 = rect.bottom;
            a5 a5Var2 = this.f122597m;
            UniCommentDrawer uniCommentDrawerH = a5Var2 != null ? a5Var2.h() : null;
            kotlin.jvm.internal.o.d(uniCommentDrawerH);
            uniCommentDrawerH.getGlobalVisibleRect(rect);
            int i26 = rect.bottom - i19;
            a5 a5Var3 = this.f122597m;
            UniCommentFooter uniCommentFooterL2 = a5Var3 != null ? a5Var3.l() : null;
            kotlin.jvm.internal.o.d(uniCommentFooterL2);
            if (i26 < uniCommentFooterL2.getHeight()) {
                int height = i26 - uniCommentFooterL2.getHeight();
                a5 a5Var4 = this.f122597m;
                RecyclerView recyclerView = a5Var4 != null ? a5Var4.h().getRecyclerView() : null;
                kotlin.jvm.internal.o.d(recyclerView);
                recyclerView.animate().translationY(height).setDuration(90L).start();
            }
        }
    }
}
