package com.tencent.mm.plugin.finder.feed.model;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.storage.ld0;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import pp2.ia;

/* loaded from: classes2.dex */
public final class m0 extends h42.d implements c65.b {

    /* renamed from: t, reason: collision with root package name */
    public static boolean f102288t;

    /* renamed from: g, reason: collision with root package name */
    public final AppCompatActivity f102289g;

    /* renamed from: h, reason: collision with root package name */
    public final String f102290h;

    /* renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArraySet f102291i;

    /* renamed from: m, reason: collision with root package name */
    public di5.l f102292m;

    /* renamed from: n, reason: collision with root package name */
    public int f102293n;

    /* renamed from: o, reason: collision with root package name */
    public int f102294o;

    /* renamed from: p, reason: collision with root package name */
    public int f102295p;

    /* renamed from: q, reason: collision with root package name */
    public final Vector f102296q;

    /* renamed from: r, reason: collision with root package name */
    public final Map f102297r;

    /* renamed from: s, reason: collision with root package name */
    public final CopyOnWriteArrayList f102298s;

    public m0(AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f102289g = activity;
        this.f102290h = "Finder.FinderCommentPreloader";
        this.f102291i = new CopyOnWriteArraySet();
        this.f102295p = 2;
        this.f102296q = new Vector();
        this.f102297r = new LinkedHashMap();
        this.f102298s = new CopyOnWriteArrayList();
    }

    public static final void r0(m0 m0Var, LinkedList linkedList, long j16) {
        long j17;
        m0Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
        Iterator it = linkedList.iterator();
        while (true) {
            j17 = 0;
            if (!it.hasNext()) {
                break;
            }
            FinderCommentInfo level1CommentInfo = (FinderCommentInfo) it.next();
            kotlin.jvm.internal.o.g(level1CommentInfo, "level1CommentInfo");
            ld0 ld0Var = new ld0();
            ld0Var.field_feedId = j16;
            ld0Var.field_state = 2;
            ld0Var.field_actionInfo.set(1, level1CommentInfo);
            ld0Var.v1(0L);
            arrayList2.add(new sf2.y0(ld0Var));
        }
        arrayList.addAll(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        int i16 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.y0 y0Var = (sf2.y0) next;
            arrayList3.add(y0Var);
            if (y0Var.f355659d.d1() == j17 && y0Var.f355659d.S0().size() > 0 && (i16 >= arrayList.size() - 1 || ((sf2.y0) arrayList.get(i17)).f355659d.d1() == j17)) {
                int size = y0Var.f355659d.S0().size();
                int i18 = 0;
                while (true) {
                    if (i18 < size) {
                        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) y0Var.f355659d.S0().remove();
                        kotlin.jvm.internal.o.d(finderCommentInfo);
                        long itemId = y0Var.getItemId();
                        ld0 ld0Var2 = new ld0();
                        ld0Var2.field_feedId = j16;
                        ld0Var2.field_state = 2;
                        ld0Var2.field_actionInfo.set(1, finderCommentInfo);
                        ld0Var2.v1(itemId);
                        sf2.y0 y0Var2 = new sf2.y0(ld0Var2);
                        if (y0Var2.f355659d.m1()) {
                            y0Var2.f355659d.f119979l1 = true;
                            arrayList3.add(y0Var2);
                            break;
                        }
                        i18++;
                    }
                }
            }
            i16 = i17;
            j17 = 0;
        }
    }

    public static final List s0(m0 m0Var, List list, long j16) {
        m0Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sf2.y0 y0Var = (sf2.y0) obj;
            arrayList.add(y0Var);
            if (y0Var.f355659d.d1() == 0 && y0Var.f355659d.S0().size() > 0 && (i16 >= list.size() - 1 || ((sf2.y0) list.get(i17)).f355659d.d1() == 0)) {
                a20 a20Var = a20.f118939a;
                if (((Number) ((o32.g) ((oh5.n) a20.U).getValue()).p()).intValue() == 1) {
                    int size = y0Var.f355659d.S0().size();
                    for (int i18 = 0; i18 < size; i18++) {
                        FinderCommentInfo finderCommentInfo = (FinderCommentInfo) y0Var.f355659d.S0().remove();
                        kotlin.jvm.internal.o.d(finderCommentInfo);
                        long itemId = y0Var.getItemId();
                        ld0 ld0Var = new ld0();
                        ld0Var.field_feedId = j16;
                        ld0Var.field_state = 2;
                        ld0Var.field_actionInfo.set(1, finderCommentInfo);
                        ld0Var.v1(itemId);
                        sf2.y0 y0Var2 = new sf2.y0(ld0Var);
                        y0Var2.f355659d.f119979l1 = true;
                        arrayList.add(y0Var2);
                    }
                    int i19 = y0Var.f355678z - size;
                    y0Var.f355678z = i19;
                    if (i19 < 0) {
                        y0Var.f355678z = 0;
                    }
                }
            }
            i16 = i17;
        }
        return arrayList;
    }

    public static final void t0(m0 m0Var, List list, List list2, long j16) {
        String str;
        m0Var.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            int i16 = -1;
            if (!it.hasNext()) {
                break;
            }
            FinderCommentInfo finderCommentInfo = (FinderCommentInfo) ((ld0) it.next()).field_actionInfo.getCustom(5);
            if (finderCommentInfo != null) {
                Iterator it5 = arrayList2.iterator();
                int i17 = 0;
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    if (((FinderCommentInfo) it5.next()).getCommentId() == finderCommentInfo.getCommentId()) {
                        i16 = i17;
                        break;
                    }
                    i17++;
                }
                if (i16 < 0 && finderCommentInfo.getCommentId() != 0) {
                    arrayList2.add(finderCommentInfo);
                }
            }
        }
        Iterator it6 = arrayList2.iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            str = m0Var.f102290h;
            if (!zHasNext) {
                break;
            }
            FinderCommentInfo level1CommentInfo = (FinderCommentInfo) it6.next();
            Iterator it7 = list2.iterator();
            int i18 = 0;
            while (true) {
                if (!it7.hasNext()) {
                    i18 = -1;
                    break;
                } else {
                    if (((sf2.y0) it7.next()).f355659d.y0() == level1CommentInfo.getCommentId()) {
                        break;
                    } else {
                        i18++;
                    }
                }
            }
            if (i18 >= 0) {
                list2.remove(i18);
                com.tencent.mm.sdk.platformtools.m2.j(str, "mergeLocalLevel2Comments, remove level1ExistIndex:" + i18 + ", id:" + level1CommentInfo.getCommentId(), null);
            }
            kotlin.jvm.internal.o.g(level1CommentInfo, "level1CommentInfo");
            ld0 ld0Var = new ld0();
            ld0Var.field_feedId = j16;
            ld0Var.field_state = 2;
            ld0Var.field_actionInfo.set(1, level1CommentInfo);
            ld0Var.v1(0L);
            arrayList.add(new sf2.y0(ld0Var));
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                ld0 ld0Var2 = (ld0) it8.next();
                if (ld0Var2.d1() == level1CommentInfo.getCommentId()) {
                    arrayList.add(new sf2.y0(ld0Var2));
                }
            }
        }
        if (arrayList.size() > 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "mergeLocalLevel2Comments, total local size: " + arrayList.size() + ", level1 size:" + arrayList2.size(), null);
        }
        list2.addAll(arrayList);
    }

    @Override // c65.b
    public void keep(c65.a aVar) {
        this.f102291i.add(aVar);
    }

    @Override // h42.d
    public boolean m0(h42.c dispatcher, h42.a event) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(event, "event");
        if (!(event instanceof h42.s)) {
            return (event instanceof g42.f) && ((g42.f) event).f236016d == 3;
        }
        int i16 = ((h42.s) event).f258965d;
        return i16 == 0 || i16 == 5 || i16 == 4;
    }

    @Override // h42.d
    public void n0(h42.a ev5) {
        kotlin.jvm.internal.o.g(ev5, "ev");
        if (ev5 instanceof h42.s) {
            int i16 = ((h42.s) ev5).f258973l;
            this.f102294o = i16;
            if (i16 < 0) {
                return;
            } else {
                u0(i16, new j0(this, i16));
            }
        }
        if ((ev5 instanceof g42.f) && k12.b.f285577e.E() && ((g42.f) ev5).f236016d == 3) {
            u0(this.f102294o, new k0(this, ev5));
        }
    }

    public final void onDetach() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f102290h, "onDetach", null);
        this.f102292m = null;
        CopyOnWriteArraySet copyOnWriteArraySet = this.f102291i;
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c65.a) it.next()).dead();
        }
        f102288t = false;
        copyOnWriteArraySet.clear();
        this.f102296q.clear();
        ((LinkedHashMap) this.f102297r).clear();
        this.f102298s.clear();
    }

    public final void u0(int i16, di5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f102290h, "findFeed " + Thread.currentThread().getName(), null);
        ah0.v.V(new a0(lVar, this, i16));
    }

    public final void v0(int i16, int i17, di5.l lVar) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f102290h, "onAttach", null);
        this.f102292m = lVar;
        this.f102295p = i16;
        this.f102293n = i17;
    }

    public final void x0(long j16, String str, int i16, boolean z16, String feedUsername, int i17, z preloadScene) {
        boolean z17;
        kotlin.jvm.internal.o.g(feedUsername, "feedUsername");
        kotlin.jvm.internal.o.g(preloadScene, "preloadScene");
        int iOrdinal = preloadScene.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            z17 = true;
        } else {
            if (iOrdinal != 3) {
                throw new oh5.j();
            }
            z17 = false;
        }
        String str2 = this.f102290h;
        if (z17) {
            if (((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode()) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "***preloadFirstPageComment disable for \u9752\u5c11\u5e74\u6a21\u5f0f", null);
                return;
            }
            if (f102288t) {
                com.tencent.mm.sdk.platformtools.m2.j(str2, "preloadFirstPageComment disable commentScene=" + i16, null);
                return;
            } else {
                if (k12.b.f285577e.E() && preloadScene != z.f102622f && preloadScene != z.f102621e) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "preloadFirstPageComment disable commentScene=" + i16 + "  for isEnableFinderGetCommentList preloadScene:" + preloadScene, null);
                    return;
                }
                a20 a20Var = a20.f118939a;
                if (!(((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_preload_comment, 1) == 1)) {
                    com.tencent.mm.sdk.platformtools.m2.j(str2, "***preloadFirstPageComment disable", null);
                    return;
                }
            }
        }
        if (j16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "***preloadFirstPageComment feedId is 0", null);
        } else {
            u0(i17, new l0(j16, this, z16, i17, str, i16, feedUsername));
        }
    }

    public final void z0(long j16) {
        FeedUpdateEvent feedUpdateEvent = (FeedUpdateEvent) this.f102297r.remove(Long.valueOf(j16));
        if (feedUpdateEvent != null) {
            feedUpdateEvent.e();
        }
    }
}
