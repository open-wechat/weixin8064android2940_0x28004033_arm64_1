package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.UniCommentChangeEvent;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.view.FinderCommentEditText;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.TouchableLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.l6;
import dz0.pa;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import pp2.c5;
import tw4.u7;

/* loaded from: classes2.dex */
public final class o0 implements d, c65.b, p0, c75.x, c75.y {
    public pj0.t A;
    public boolean B;
    public TextStatusCommentDrawer C;
    public String D;
    public final IListener E;
    public Dialog F;
    public final j G;

    /* renamed from: d */
    public final Context f122546d;

    /* renamed from: e */
    public fm2.d f122547e;

    /* renamed from: f */
    public boolean f122548f;

    /* renamed from: g */
    public int f122549g;

    /* renamed from: h */
    public final o1 f122550h;

    /* renamed from: i */
    public final CopyOnWriteArraySet f122551i;

    /* renamed from: m */
    public em2.a f122552m;

    /* renamed from: n */
    public int f122553n;

    /* renamed from: o */
    public a2 f122554o;

    /* renamed from: p */
    public g f122555p;

    /* renamed from: q */
    public c f122556q;

    /* renamed from: r */
    public volatile com.tencent.mm.protobuf.g f122557r;

    /* renamed from: s */
    public boolean f122558s;

    /* renamed from: t */
    public boolean f122559t;

    /* renamed from: u */
    public boolean f122560u;

    /* renamed from: v */
    public boolean f122561v;

    /* renamed from: w */
    public long f122562w;

    /* renamed from: x */
    public boolean f122563x;

    /* renamed from: y */
    public boolean f122564y;

    /* renamed from: z */
    public volatile boolean f122565z;

    public o0(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f122546d = context;
        this.f122549g = 58;
        this.f122550h = new o1();
        this.f122551i = new CopyOnWriteArraySet();
        this.f122553n = 2;
        this.f122559t = true;
        this.f122561v = true;
        this.f122565z = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.E = new IListener<UniCommentChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawerPresenter$commentChangeEventListener$1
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
                    com.tencent.mm.plugin.finder.uniComments.o0 r1 = r7.f122340d
                    r2 = 0
                    dl.lz r3 = r8.f52248g
                    if (r3 == 0) goto L25
                    long r3 = r3.f213551a
                    em2.a r5 = r1.f122552m
                    if (r5 == 0) goto L1e
                    int r5 = r5.f222078f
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
                    com.tencent.mm.plugin.finder.uniComments.i r2 = new com.tencent.mm.plugin.finder.uniComments.i
                    r2.<init>(r8, r1)
                    java.lang.Thread r8 = java.lang.Thread.currentThread()
                    android.os.Looper r3 = android.os.Looper.getMainLooper()
                    java.lang.Thread r3 = r3.getThread()
                    boolean r8 = kotlin.jvm.internal.o.b(r8, r3)
                    if (r8 == 0) goto L45
                    r2.invoke()
                    goto L55
                L45:
                    com.tencent.mm.plugin.finder.uniComments.a2 r8 = r1.f122554o
                    if (r8 == 0) goto L55
                    com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawer r8 = r8.e()
                    com.tencent.mm.plugin.finder.uniComments.h r1 = new com.tencent.mm.plugin.finder.uniComments.h
                    r1.<init>(r2)
                    r8.post(r1)
                L55:
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawerPresenter$commentChangeEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.G = new j(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List a(com.tencent.mm.plugin.finder.uniComments.o0 r17, java.util.List r18) {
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
            fm2.d r4 = (fm2.d) r4
            r0.add(r4)
            fm2.a r7 = r4.f231773d
            long r7 = r7.J0()
            r9 = 0
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto Lbc
            fm2.a r7 = r4.f231773d
            java.util.LinkedList r7 = r7.F0()
            int r7 = r7.size()
            if (r7 <= 0) goto Lbc
            int r7 = r18.size()
            r8 = 1
            int r7 = r7 - r8
            if (r3 >= r7) goto L58
            r3 = r18
            java.lang.Object r7 = r3.get(r5)
            fm2.d r7 = (fm2.d) r7
            fm2.a r7 = r7.f231773d
            long r11 = r7.J0()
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
            fm2.a r7 = r4.f231773d
            java.util.LinkedList r7 = r7.F0()
            int r7 = r7.size()
            r9 = r2
        L7d:
            if (r9 >= r7) goto Lb0
            fm2.a r10 = r4.f231773d
            java.util.LinkedList r10 = r10.F0()
            java.lang.Object r10 = r10.remove()
            r12 = r10
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r12 = (com.tencent.mm.protocal.protobuf.FinderCommentInfo) r12
            dm2.b r11 = dm2.b.f214996a
            kotlin.jvm.internal.o.d(r12)
            r10 = r17
            em2.a r13 = r10.f122552m
            if (r13 == 0) goto Laa
            int r13 = r13.f222078f
            long r13 = (long) r13
            long r15 = r4.getItemId()
            fm2.d r11 = r11.b(r12, r13, r15)
            r11.f231781o = r8
            r0.add(r11)
            int r9 = r9 + 1
            goto L7d
        Laa:
            java.lang.String r0 = "feedObj"
            kotlin.jvm.internal.o.o(r0)
            throw r6
        Lb0:
            r10 = r17
            int r6 = r4.f231780n
            int r6 = r6 - r7
            r4.f231780n = r6
            if (r6 >= 0) goto Lc0
            r4.f231780n = r2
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
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.uniComments.o0.a(com.tencent.mm.plugin.finder.uniComments.o0, java.util.List):java.util.List");
    }

    public static final void b(o0 o0Var, List itemList, fm2.d rootComment, boolean z16) {
        int i16;
        a2 a2Var;
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        int i17;
        o1 o1Var = o0Var.f122550h;
        o1Var.getClass();
        kotlin.jvm.internal.o.g(itemList, "itemList");
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        List listC = o1Var.c(itemList);
        int iD = o1Var.d(rootComment.f231773d.y0(), z16);
        o1Var.f122566a.addAll(iD, listC);
        Integer numValueOf = Integer.valueOf(iD);
        Integer numValueOf2 = Integer.valueOf(((ArrayList) listC).size());
        int iIntValue = numValueOf.intValue();
        int iIntValue2 = numValueOf2.intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "insertLevel2CommentsAndNotify, positionInsert:" + iIntValue + ", itemCount:" + iIntValue2 + ", level2Comments size:" + itemList.size() + ", down:" + z16 + ", rootCommentId:" + rootComment.getItemId(), null);
        if (iIntValue2 < 0 || iIntValue < 0 || iIntValue >= o1Var.e() || (i16 = iIntValue + iIntValue2) > o1Var.e() || (a2Var = o0Var.f122554o) == null || (recyclerView = a2Var.k().getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
            return;
        }
        if (iIntValue2 > 0) {
            adapter.notifyItemRangeInserted(iIntValue, iIntValue2);
        }
        if (!z16 || (i17 = iIntValue - 1) < 0) {
            if (z16 || i16 >= o1Var.e()) {
                return;
            }
            adapter.notifyItemChanged(i16, 1);
            return;
        }
        adapter.notifyItemChanged(i17, 1);
        a2 a2Var2 = o0Var.f122554o;
        if (a2Var2 != null) {
            RefreshLoadMoreLayout.r(a2Var2.k(), false, null, t.f122631d, 3, null);
        }
    }

    public boolean c(fm2.d comment, boolean z16) {
        kotlin.jvm.internal.o.g(comment, "comment");
        long jJ0 = comment.f231773d.J0();
        o1 o1Var = this.f122550h;
        boolean z17 = false;
        if (jJ0 == 0) {
            if (!z16) {
                return false;
            }
            o1Var.getClass();
            if (comment.getItemId() != 0) {
                Iterator it = o1Var.f122566a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((fm2.d) it.next()).f231773d.J0() == comment.getItemId()) {
                        z17 = true;
                        break;
                    }
                }
            }
            return !z17;
        }
        int i16 = -1;
        if (z16) {
            o1Var.getClass();
            Iterator it5 = o1Var.f122566a.iterator();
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
                fm2.d comment1 = (fm2.d) next;
                kotlin.jvm.internal.o.g(comment1, "comment1");
                if (!(comment1.getItemId() == comment.getItemId())) {
                    if (i16 >= 0 && o1Var.f(comment1, comment)) {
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
        o1Var.getClass();
        Iterator it6 = o1Var.f122566a.iterator();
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
            fm2.d comment12 = (fm2.d) next2;
            kotlin.jvm.internal.o.g(comment12, "comment1");
            if (!(comment12.getItemId() == comment.getItemId())) {
                if (o1Var.f(comment12, comment)) {
                    i16 = i19;
                }
                i19 = i26;
            } else if (i16 >= 0 && i16 < i19) {
                z17 = true;
            }
        }
        return !z17;
    }

    public WxRecyclerAdapter d(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.uniComments.TextStatusCommentDrawerPresenter$getAdapter$adapter$1
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == 1) {
                    return new cm2.k(this.this$0, false);
                }
                if (type == 2) {
                    return new cm2.w(this.this$0);
                }
                j42.k.a("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", type);
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, this.f122550h.f122566a, false);
        wxRecyclerAdapter.setHasStableIds(false);
        wxRecyclerAdapter.f20416o = this;
        wxRecyclerAdapter.f20415n = this;
        return wxRecyclerAdapter;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws Resources.NotFoundException {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (this.f122564y) {
            return false;
        }
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "onItemLongClick position:" + i16, null);
            return false;
        }
        Object obj = this.f122550h.f122566a.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        fm2.d dVar = (fm2.d) obj;
        o55.r rVar = new o55.r(this.f122546d);
        em2.a aVar = this.f122552m;
        if (aVar != null) {
            rVar.g(view, 0, 0L, new p1(dVar, aVar.f222074b, this.f122553n == 1), new r1(dVar, this.f122549g, new e0(this)), TouchableLayout.f200170d, TouchableLayout.f200171e);
            return true;
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    public final int f() {
        StringBuilder sb6 = new StringBuilder("calculateCommentCount ");
        o1 o1Var = this.f122550h;
        sb6.append(o1Var.e());
        sb6.append(", ");
        em2.a aVar = this.f122552m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        sb6.append(aVar.f222076d);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", sb6.toString(), null);
        int iE = o1Var.e() + 0;
        em2.a aVar2 = this.f122552m;
        if (aVar2 != null) {
            return Math.max(iE, aVar2.f222076d);
        }
        kotlin.jvm.internal.o.o("feedObj");
        throw null;
    }

    public final FinderCommentEditText g() {
        a2 a2Var = this.f122554o;
        if (a2Var != null) {
            return a2Var.f().getEditText();
        }
        return null;
    }

    public fm2.d h(long j16) {
        Object obj = null;
        if (j16 == 0) {
            return null;
        }
        Iterator it = this.f122550h.f122566a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((fm2.d) next).f231773d.y0() == j16) {
                obj = next;
                break;
            }
        }
        return (fm2.d) obj;
    }

    public void i(fm2.d rootComment, boolean z16) {
        kotlin.jvm.internal.o.g(rootComment, "rootComment");
        if (z16) {
            LinkedList linkedListF0 = rootComment.f231773d.F0();
            if (!x8.L0(linkedListF0)) {
                Iterator it = this.f122550h.f122566a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        pj0.t tVar = this.A;
                        if (tVar != null) {
                            tVar.b(new pj0.r(new s(linkedListF0, this, rootComment), null, 2, null));
                        }
                    } else if (((fm2.d) it.next()).f231773d.y0() == ((FinderCommentInfo) linkedListF0.getFirst()).getCommentId()) {
                        break;
                    }
                }
            }
        }
        pj0.t tVar2 = this.A;
        if (tVar2 != null) {
            tVar2.b(new pj0.r(new z(rootComment, this, z16), null, 2, null));
        }
    }

    public void j() {
        RecyclerView recyclerView;
        androidx.recyclerview.widget.c2 adapter;
        RecyclerView recyclerView2;
        androidx.recyclerview.widget.c2 adapter2;
        RecyclerView recyclerView3;
        RecyclerView recyclerView4;
        if (this.f122565z) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "onDetach: can not detach, because it is not attached", null);
            return;
        }
        this.f122565z = true;
        this.B = false;
        pj0.t tVar = this.A;
        if (tVar != null) {
            tVar.f();
        }
        this.A = null;
        a2 a2Var = this.f122554o;
        if (((a2Var == null || (recyclerView4 = a2Var.k().getRecyclerView()) == null) ? null : recyclerView4.getLayoutManager()) instanceof LinearLayoutManager) {
            a2 a2Var2 = this.f122554o;
            RecyclerView.LayoutManager layoutManager = (a2Var2 == null || (recyclerView3 = a2Var2.k().getRecyclerView()) == null) ? null : recyclerView3.getLayoutManager();
            kotlin.jvm.internal.o.e(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            ((LinearLayoutManager) layoutManager).w();
        }
        a2 a2Var3 = this.f122554o;
        TextStatusCommentFooter textStatusCommentFooterF = a2Var3 != null ? a2Var3.f() : null;
        if (textStatusCommentFooterF != null) {
            textStatusCommentFooterF.setFooterMode(0);
        }
        a2 a2Var4 = this.f122554o;
        if (a2Var4 != null && (recyclerView2 = a2Var4.k().getRecyclerView()) != null && (adapter2 = recyclerView2.getAdapter()) != null) {
            adapter2.unregisterAdapterDataObserver(this.G);
        }
        Iterator it = this.f122551i.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        this.f122551i.clear();
        this.E.dead();
        em2.a aVar = this.f122552m;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        aVar.f222076d = f();
        Map map = a.f122386a;
        em2.a aVar2 = this.f122552m;
        if (aVar2 == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        Map map2 = a.f122386a;
        kotlin.jvm.internal.o.f(map2, "access$getCacheItems$cp(...)");
        map2.put(Long.valueOf(aVar2.a()), aVar2);
        StringBuilder sb6 = new StringBuilder("[onDetach] updateFeedCommentCount feedId=");
        if (this.f122552m == null) {
            kotlin.jvm.internal.o.o("feedObj");
            throw null;
        }
        sb6.append(r6.f222078f);
        sb6.append(" commentCount ");
        sb6.append(f());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", sb6.toString(), null);
        c cVar = this.f122556q;
        if (cVar != null) {
            int iF = f();
            ArrayList data = this.f122550h.f122566a;
            kotlin.jvm.internal.o.g(data, "data");
            c5 c5Var = ((l6) cVar).f217263a;
            if (c5Var != null) {
                com.tencent.mm.plugin.textstatus.ui.p4 p4Var = (com.tencent.mm.plugin.textstatus.ui.p4) c5Var;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentTransparentActivity", "onClose: commentCount:" + iF, null);
                r44.f0 f0Var = r44.f0.f341985a;
                b64.f fVarR = f0Var.H().r(p4Var.f164237a);
                if (fVarR != null) {
                    fVarR.field_CommentCount = iF;
                    f0Var.H().f(fVarR);
                }
                p4Var.f164238b.finish();
            }
        }
        if (!this.f122560u && this.f122561v && this.f122562w != 0 && !x8.L0(this.f122550h.f122566a)) {
            Iterator it5 = this.f122550h.f122566a.iterator();
            int i16 = 0;
            while (it5.hasNext()) {
                Object next = it5.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                fm2.d dVar = (fm2.d) next;
                if (dVar.getItemId() == this.f122562w) {
                    dVar.f231779m = false;
                }
                i16 = i17;
            }
        }
        this.f122550h.f122566a.clear();
        this.f122557r = null;
        m(false);
        l(true);
        if (!this.f122548f) {
            o();
        }
        FinderCommentEditText finderCommentEditTextG = g();
        this.D = String.valueOf(finderCommentEditTextG != null ? finderCommentEditTextG.getText() : null);
        FinderCommentEditText finderCommentEditTextG2 = g();
        if (finderCommentEditTextG2 != null) {
            finderCommentEditTextG2.setText((CharSequence) null);
        }
        TextStatusCommentDrawer textStatusCommentDrawer = this.C;
        TextStatusCommentFooter footer = textStatusCommentDrawer != null ? textStatusCommentDrawer.getFooter() : null;
        if (footer != null) {
            footer.setUseDraft(false);
        }
        FinderCommentEditText finderCommentEditTextG3 = g();
        if (finderCommentEditTextG3 != null) {
            ((HashMap) finderCommentEditTextG3.pastedList).clear();
        }
        a2 a2Var5 = this.f122554o;
        RefreshLoadMoreLayout refreshLoadMoreLayoutK = a2Var5 != null ? a2Var5.k() : null;
        if (refreshLoadMoreLayoutK != null) {
            refreshLoadMoreLayoutK.setHasBottomMore(true);
        }
        a2 a2Var6 = this.f122554o;
        if (a2Var6 != null && (recyclerView = a2Var6.k().getRecyclerView()) != null && (adapter = recyclerView.getAdapter()) != null) {
            adapter.notifyDataSetChanged();
        }
        a2 a2Var7 = this.f122554o;
        RecyclerView recyclerView5 = a2Var7 != null ? a2Var7.k().getRecyclerView() : null;
        if (recyclerView5 != null) {
            recyclerView5.setLayoutFrozen(true);
        }
        a2 a2Var8 = this.f122554o;
        RefreshLoadMoreLayout refreshLoadMoreLayoutK2 = a2Var8 != null ? a2Var8.k() : null;
        if (refreshLoadMoreLayoutK2 != null) {
            refreshLoadMoreLayoutK2.setActionCallback(null);
        }
        this.f122554o = null;
    }

    public final void k(boolean z16) {
        pj0.t tVar = this.A;
        if (tVar != null) {
            tVar.b(new pj0.r(new l0(z16, this), null, 2, null));
        }
    }

    @Override // c65.b
    public void keep(c65.a p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        this.f122551i.add(p06);
    }

    public final void l(boolean z16) {
        this.f122559t = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "set downContinue " + z16, null);
    }

    public final void m(boolean z16) {
        this.f122558s = z16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "set upContinue " + z16, null);
    }

    public void n() {
        RecyclerView recyclerView;
        o1 o1Var;
        ArrayList arrayList;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "startHideVkb: ", null);
        a2 a2Var = this.f122554o;
        if (a2Var != null && (recyclerView = a2Var.e().getRecyclerView()) != null && (o1Var = this.f122550h) != null && (arrayList = o1Var.f122566a) != null) {
            if (arrayList.size() >= 1) {
                ((fm2.d) arrayList.get(arrayList.size() - 1)).f231774e = false;
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    adapter.notifyItemChanged(arrayList.size() - 1);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((fm2.d) it.next()).f231775f = false;
            }
            androidx.recyclerview.widget.c2 adapter2 = recyclerView.getAdapter();
            if (adapter2 != null) {
                adapter2.notifyDataSetChanged();
            }
        }
        o();
        a2 a2Var2 = this.f122554o;
        if (a2Var2 != null) {
            TextStatusCommentFooter textStatusCommentFooterF = a2Var2.f();
            String strC = j42.s.c(this.f122546d, this.f122553n);
            em2.a aVar = this.f122552m;
            if (aVar != null) {
                textStatusCommentFooterF.h(strC, aVar.f222077e, null);
            } else {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
        }
    }

    public final void o() {
        Editable text;
        String string;
        Editable text2;
        String string2;
        if (!this.f122548f) {
            fm2.d dVar = this.f122547e;
            if (dVar != null) {
                FinderCommentEditText finderCommentEditTextG = g();
                if (finderCommentEditTextG != null && (text2 = finderCommentEditTextG.getText()) != null && (string2 = text2.toString()) != null) {
                    gl2.a aVar = gl2.a.f254263a;
                    fm2.a commentObj = dVar.f231773d;
                    kotlin.jvm.internal.o.g(commentObj, "commentObj");
                    aVar.b(aVar.a(commentObj), string2);
                }
            } else {
                FinderCommentEditText finderCommentEditTextG2 = g();
                if (finderCommentEditTextG2 == null || (text = finderCommentEditTextG2.getText()) == null || (string = text.toString()) == null) {
                    String str = this.D;
                    if (str != null) {
                        gl2.a aVar2 = gl2.a.f254263a;
                        em2.a aVar3 = this.f122552m;
                        if (aVar3 == null) {
                            kotlin.jvm.internal.o.o("feedObj");
                            throw null;
                        }
                        aVar2.b(aVar3.f222073a, str);
                    }
                } else {
                    gl2.a aVar4 = gl2.a.f254263a;
                    em2.a aVar5 = this.f122552m;
                    if (aVar5 == null) {
                        kotlin.jvm.internal.o.o("feedObj");
                        throw null;
                    }
                    aVar4.b(aVar5.f222073a, string);
                }
            }
            if (this.f122547e != null) {
                this.f122547e = null;
                FinderCommentEditText finderCommentEditTextG3 = g();
                if (finderCommentEditTextG3 != null) {
                    finderCommentEditTextG3.setText((CharSequence) null);
                }
                TextStatusCommentDrawer textStatusCommentDrawer = this.C;
                TextStatusCommentFooter footer = textStatusCommentDrawer != null ? textStatusCommentDrawer.getFooter() : null;
                if (footer != null) {
                    footer.setUseDraft(false);
                }
            }
        }
        this.f122548f = false;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) throws JSONException {
        boolean z16;
        RecyclerView recyclerView;
        d dVar;
        a2 a2Var;
        RecyclerView recyclerView2;
        TextStatusCommentFooter footer;
        fm2.d dVar2;
        FinderCommentEditText finderCommentEditTextG;
        Editable text;
        String string;
        TextStatusCommentFooter footer2;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder.getItemViewType() == 3 || this.f122564y) {
            return;
        }
        if (i16 < 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "onItemClick position:" + i16, null);
            return;
        }
        TextStatusCommentDrawer textStatusCommentDrawer = this.C;
        if (((textStatusCommentDrawer == null || (footer2 = textStatusCommentDrawer.getFooter()) == null || footer2.getFooterMode() != 2) ? false : true) && (dVar2 = this.f122547e) != null && (finderCommentEditTextG = g()) != null && (text = finderCommentEditTextG.getText()) != null && (string = text.toString()) != null) {
            gl2.a aVar = gl2.a.f254263a;
            fm2.a commentObj = dVar2.f231773d;
            kotlin.jvm.internal.o.g(commentObj, "commentObj");
            aVar.b(aVar.a(commentObj), string);
            FinderCommentEditText finderCommentEditTextG2 = g();
            if (finderCommentEditTextG2 != null) {
                finderCommentEditTextG2.setText((CharSequence) null);
            }
            TextStatusCommentDrawer textStatusCommentDrawer2 = this.C;
            TextStatusCommentFooter footer3 = textStatusCommentDrawer2 != null ? textStatusCommentDrawer2.getFooter() : null;
            if (footer3 != null) {
                footer3.setUseDraft(false);
            }
            this.f122548f = true;
        }
        o1 o1Var = this.f122550h;
        Object obj = o1Var.f122566a.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        fm2.d dVar3 = (fm2.d) obj;
        this.f122547e = dVar3;
        if (dVar3.f231776g && ((FinderCollapsibleTextView) holder.n(R.id.c6d)).h()) {
            return;
        }
        TextStatusCommentDrawer textStatusCommentDrawer3 = this.C;
        if (textStatusCommentDrawer3 != null && (footer = textStatusCommentDrawer3.getFooter()) != null) {
            if (footer.getFooterMode() != 0) {
                Context context = footer.getContext();
                MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                if (mMActivity != null) {
                    mMActivity.hideVKB();
                    return;
                }
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDrawerPresenter", "onItemClick: state:" + dVar3.f231773d.field_state, null);
        int i17 = dVar3.f231773d.field_state;
        if ((i17 == 1 || i17 == -1) ? false : true) {
            em2.a aVar2 = this.f122552m;
            if (aVar2 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (aVar2.f222075c) {
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                u7.m(context2, context2.getString(R.string.jwi));
                fl2.a aVar3 = fl2.a.f231309a;
                em2.a aVar4 = this.f122552m;
                if (aVar4 == null) {
                    kotlin.jvm.internal.o.o("feedObj");
                    throw null;
                }
                aVar3.a(aVar4.f222074b, aVar4.f222073a, aVar4.f222075c);
            } else {
                a2 a2Var2 = this.f122554o;
                if (a2Var2 != null) {
                    TextStatusCommentFooter textStatusCommentFooterF = a2Var2.f();
                    int i18 = this.f122553n;
                    fm2.a commentObj2 = dVar3.f231773d;
                    boolean z17 = i18 == 2;
                    kotlin.jvm.internal.o.g(commentObj2, "commentObj");
                    if (z17) {
                        String str = textStatusCommentFooterF.lastFromName;
                        StringBuilder sb6 = new StringBuilder(" ");
                        Resources resources = textStatusCommentFooterF.getResources();
                        bv4.m mVarC = bv4.n0.c(pa.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        sb6.append(resources.getString(R.string.ba1, textStatusCommentFooterF.i(pa.q4((pa) mVarC, commentObj2.K0(), commentObj2.G0(), false, 4, null))));
                        textStatusCommentFooterF.f(str, sb6.toString(), commentObj2, true);
                    } else {
                        textStatusCommentFooterF.f(textStatusCommentFooterF.lastFromName, " " + textStatusCommentFooterF.getResources().getString(R.string.ba1, textStatusCommentFooterF.i(commentObj2.G0())), commentObj2, true);
                    }
                    textStatusCommentFooterF.getEditText().setShowSoftInputOnFocus(true);
                    textStatusCommentFooterF.getEditText().requestFocus();
                    String key = gl2.a.f254263a.a(commentObj2);
                    kotlin.jvm.internal.o.g(key, "key");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatus.TextStatusCommentDraftCache", "getDraft() called with: key = ".concat(key), null);
                    String str2 = (String) gl2.a.f254264b.get(key);
                    if (!x8.K0(str2)) {
                        textStatusCommentFooterF.getEditText().setText(str2);
                        textStatusCommentFooterF.getEditText().setSelection(str2 != null ? str2.length() : 0);
                        textStatusCommentFooterF.isUseDraft = true;
                        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ma(textStatusCommentFooterF.getContext(), 19L, "", textStatusCommentFooterF.mFeedUserName);
                    }
                    textStatusCommentFooterF.m(true);
                }
            }
            boolean z18 = dVar3.h() == 2;
            em2.a aVar5 = this.f122552m;
            if (aVar5 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            ArrayList arrayList = o1Var.f122566a;
            if (aVar5.f222075c || (a2Var = this.f122554o) == null || (recyclerView2 = a2Var.e().getRecyclerView()) == null || arrayList == null) {
                z16 = false;
            } else {
                if (z18) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        fm2.d dVar4 = (fm2.d) it.next();
                        long jJ0 = dVar3.f231773d.J0();
                        if (dVar4.f231773d.J0() == jJ0 || dVar4.f231773d.y0() == jJ0) {
                            dVar4.f231775f = false;
                        } else {
                            dVar4.f231775f = true;
                        }
                    }
                } else {
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        fm2.d dVar5 = (fm2.d) it5.next();
                        long jY0 = dVar3.f231773d.y0();
                        if (dVar5.f231773d.J0() == jY0 || dVar5.f231773d.y0() == jY0) {
                            dVar5.f231775f = false;
                        } else {
                            dVar5.f231775f = true;
                        }
                    }
                }
                z16 = false;
                androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyDataSetChanged();
                }
            }
            boolean z19 = dVar3.h() == 2 ? true : z16;
            a2 a2Var3 = this.f122554o;
            if (a2Var3 != null && (dVar = a2Var3.f122389d) != null && ((o0) dVar).c(dVar3, true)) {
                z16 = true;
            }
            a2 a2Var4 = this.f122554o;
            if (a2Var4 == null || (recyclerView = a2Var4.e().getRecyclerView()) == null) {
                return;
            }
            View viewFindViewById = view.findViewById(R.id.dz_);
            if (viewFindViewById == null) {
                viewFindViewById = view.findViewById(R.id.dza);
            }
            em2.a aVar6 = this.f122552m;
            if (aVar6 == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (!aVar6.f222075c && arrayList != null && arrayList.size() >= 1) {
                ((fm2.d) arrayList.get(arrayList.size() - 1)).f231774e = true;
                androidx.recyclerview.widget.c2 adapter3 = recyclerView.getAdapter();
                if (adapter3 != null) {
                    adapter3.notifyItemChanged(arrayList.size() - 1);
                }
            }
            if (viewFindViewById != null) {
                recyclerView.post(new n0(viewFindViewById, this, z19, z16, recyclerView));
            }
        }
    }
}
