package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.util.SparseArray;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderTimelineFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.gh2;
import wq4.lk2;
import wq4.mq2;
import wq4.nk2;
import wq4.og5;

/* loaded from: classes2.dex */
public final class kv extends UIComponent {

    /* renamed from: r, reason: collision with root package name */
    public static final Integer[] f126932r = {4, 1, 3};

    /* renamed from: d, reason: collision with root package name */
    public SparseArray f126933d;

    /* renamed from: e, reason: collision with root package name */
    public int f126934e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.extension.reddot.a f126935f;

    /* renamed from: g, reason: collision with root package name */
    public long f126936g;

    /* renamed from: h, reason: collision with root package name */
    public t52.c f126937h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.r9 f126938i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f126939m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f126940n;

    /* renamed from: o, reason: collision with root package name */
    public kotlinx.coroutines.q2 f126941o;

    /* renamed from: p, reason: collision with root package name */
    public int f126942p;

    /* renamed from: q, reason: collision with root package name */
    public long f126943q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126939m = oh5.h.a(fv.f126399d);
        this.f126940n = oh5.h.a(dv.f126155d);
        E3();
        this.f126942p = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void B3(com.tencent.mm.plugin.finder.viewmodel.component.kv r17, java.lang.StringBuilder r18) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.kv.B3(com.tencent.mm.plugin.finder.viewmodel.component.kv, java.lang.StringBuilder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0175  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void D3(com.tencent.mm.plugin.finder.viewmodel.component.kv r27, int r28, java.lang.StringBuilder r29, sf2.l4 r30, sf2.j5 r31) {
        /*
            Method dump skipped, instructions count: 951
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.kv.D3(com.tencent.mm.plugin.finder.viewmodel.component.kv, int, java.lang.StringBuilder, sf2.l4, sf2.j5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C3(java.lang.String r21, int r22) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.kv.C3(java.lang.String, int):void");
    }

    public final void E3() {
        com.tencent.mm.plugin.finder.extension.reddot.k9 k9Var = com.tencent.mm.plugin.finder.extension.reddot.k9.f99846a;
        androidx.lifecycle.j0 j0Var = com.tencent.mm.plugin.finder.extension.reddot.k9.P;
        Activity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ah0.v.x(j0Var, (MMActivity) context, new ev(this));
        AppCompatActivity activity = getActivity();
        final MMFragmentActivity mMFragmentActivity = activity instanceof MMFragmentActivity ? (MMFragmentActivity) activity : null;
        if (mMFragmentActivity != null) {
            t52.c cVar = this.f126937h;
            if (cVar != null) {
                mMFragmentActivity.getLifecycle().c(cVar);
            }
            t52.c cVar2 = this.f126937h;
            if (cVar2 == null) {
                cVar2 = new t52.c() { // from class: com.tencent.mm.plugin.finder.viewmodel.component.FinderPopupUIC$bindLifeCycle$2
                    @Override // t52.c
                    public void onCreate(androidx.lifecycle.y var1) {
                        kotlin.jvm.internal.o.g(var1, "var1");
                    }

                    @Override // t52.c
                    public void onDestroy(androidx.lifecycle.y var1) {
                        RecyclerView recyclerView;
                        kotlin.jvm.internal.o.g(var1, "var1");
                        kv kvVar = this.f125594d;
                        SparseArray sparseArray = kvVar.f126933d;
                        if (sparseArray != null) {
                            int size = sparseArray.size();
                            for (int i16 = 0; i16 < size; i16++) {
                                int iKeyAt = sparseArray.keyAt(i16);
                                sf2.l4 l4Var = (sf2.l4) sparseArray.valueAt(i16);
                                androidx.recyclerview.widget.t2 t2Var = l4Var.f355451c;
                                if (t2Var != null && (recyclerView = l4Var.f355450b) != null) {
                                    recyclerView.U0(t2Var);
                                }
                                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderPopupUIC", hashCode() + " tabType" + iKeyAt + " onDestroy,remove " + l4Var + '!', null);
                            }
                        }
                        SparseArray sparseArray2 = kvVar.f126933d;
                        if (sparseArray2 != null) {
                            sparseArray2.clear();
                        }
                        kvVar.f126935f = null;
                        com.tencent.mm.plugin.finder.view.r9 r9Var = kvVar.f126938i;
                        if (r9Var != null) {
                            MMFragmentActivity activity2 = mMFragmentActivity;
                            kotlin.jvm.internal.o.g(activity2, "activity");
                            ((FinderHomeUIC) d05.z.f207384a.a(activity2).a(FinderHomeUIC.class)).f125541n.remove(r9Var);
                        }
                    }

                    @Override // t52.c
                    public void onPause(androidx.lifecycle.y var1) {
                        kotlin.jvm.internal.o.g(var1, "var1");
                    }

                    @Override // t52.c
                    public void onResume(androidx.lifecycle.y var1) {
                        kotlin.jvm.internal.o.g(var1, "var1");
                    }

                    @Override // t52.c
                    public void onStart(androidx.lifecycle.y var1) {
                        kotlin.jvm.internal.o.g(var1, "var1");
                    }

                    @Override // t52.c
                    public void onStop(androidx.lifecycle.y var1) {
                        sf2.p4 p4Var;
                        gh2 gh2Var;
                        mq2 mq2Var;
                        lk2 lk2Var;
                        sf2.p4 p4Var2;
                        kotlin.jvm.internal.o.g(var1, "var1");
                        kv kvVar = this.f125594d;
                        SparseArray sparseArray = kvVar.f126933d;
                        boolean z16 = false;
                        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = null;
                        if (sparseArray != null) {
                            int size = sparseArray.size();
                            int i16 = 0;
                            while (true) {
                                if (i16 >= size) {
                                    break;
                                }
                                sparseArray.keyAt(i16);
                                sf2.y1 y1Var = ((sf2.l4) sparseArray.valueAt(i16)).f355449a;
                                if (((y1Var == null || (p4Var2 = y1Var.f355683h) == null) ? null : p4Var2.f355515a) == sf2.o4.f355504d) {
                                    if (y1Var != null && (p4Var = y1Var.f355683h) != null && (gh2Var = p4Var.f355516b) != null && (mq2Var = (mq2) gh2Var.getCustom(0)) != null && (lk2Var = (lk2) mq2Var.getCustom(0)) != null) {
                                        com.tencent.mm.plugin.finder.extension.reddot.ra raVar2 = new com.tencent.mm.plugin.finder.extension.reddot.ra();
                                        raVar2.y0(lk2Var);
                                        raVar = raVar2;
                                    }
                                    z16 = true;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        if (z16) {
                            kvVar.I3(com.tencent.mm.plugin.finder.view.oe.f124738i, raVar);
                        }
                    }
                };
            }
            this.f126937h = cVar2;
            mMFragmentActivity.getLifecycle().a(cVar2);
        }
    }

    public final void F3(String source, int i16, boolean z16) {
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar;
        nk2 nk2Var;
        int i17;
        StringBuilder sb6;
        DataBuffer<T> dataListJustForAdapter;
        ArrayList dataListJustForAdapter2;
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = this.f126935f;
        if (aVar == null || (raVar = aVar.f99559c) == null || (nk2Var = raVar.N) == null) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPopupUIC", source.concat(" insertFeed fail,objectId is null!"), null);
            return;
        }
        long j16 = nk2Var.getLong(3);
        FinderItem finderItemH = cl2.k.f24702a.h(j16);
        if (!(finderItemH != null && finderItemH.isUrlValid())) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderPopupUIC", source + " insertFeed " + ah0.v.t(j16) + " fail,feed is invalid!", null);
            return;
        }
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        FinderHomeTabFragment finderHomeTabFragmentE3 = ((FinderHomeUIC) zVar.a(activity).a(FinderHomeUIC.class)).E3(i16);
        if (finderHomeTabFragmentE3 != null) {
            androidx.lifecycle.c1 c1VarA = zVar.b(finderHomeTabFragmentE3).a(u70.class);
            if (!((u70) c1VarA).J3()) {
                c1VarA = null;
            }
            u70 u70Var = (u70) c1VarA;
            if (u70Var != null) {
                RecyclerView recyclerViewF3 = u70Var.F3();
                com.tencent.mm.plugin.finder.feed.or orVar = u70Var.f127987e;
                RefreshLoadMoreLayout refreshLoadMoreLayoutG = orVar != null ? ((com.tencent.mm.plugin.finder.feed.gz) orVar).g() : null;
                RecyclerView.LayoutManager layoutManager = recyclerViewF3 != null ? recyclerViewF3.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                int iY = linearLayoutManager != null ? linearLayoutManager.y() : 0;
                FinderTimelineFeedLoader finderTimelineFeedLoaderD3 = u70Var.D3();
                if (finderTimelineFeedLoaderD3 == null || (dataListJustForAdapter2 = finderTimelineFeedLoaderD3.getDataListJustForAdapter()) == null) {
                    i17 = -1;
                } else {
                    Iterator it = dataListJustForAdapter2.iterator();
                    i17 = 0;
                    while (it.hasNext()) {
                        if (((sf2.j5) it.next()).getItemId() == j16) {
                            break;
                        } else {
                            i17++;
                        }
                    }
                    i17 = -1;
                }
                if (i17 >= 0 && i17 == iY - 1) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", source + " insertFeed " + ah0.v.t(j16) + " to tabType " + i16 + " success,feedExistPos=" + i17 + ",lastVisiblePos=" + iY, null);
                    if (!z16 || recyclerViewF3 == null) {
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList);
                    ie0.a.d(recyclerViewF3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderPopupUIC", "insertFeed", "(Ljava/lang/String;IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerViewF3.b1(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(recyclerViewF3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPopupUIC", "insertFeed", "(Ljava/lang/String;IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    return;
                }
                StringBuilder sb7 = new StringBuilder(source + " insertFeed " + ah0.v.t(j16) + " to tabType " + i16 + ",feedExistPos=" + i17 + ",lastVisiblePos=" + iY + ' ');
                if (finderTimelineFeedLoaderD3 != null && (dataListJustForAdapter = finderTimelineFeedLoaderD3.getDataListJustForAdapter()) != 0) {
                    synchronized (dataListJustForAdapter) {
                        if (i17 >= 0) {
                            if (iY > i17) {
                                iY--;
                                sb7.append("modify lastVisiblePos to " + iY + ' ');
                            }
                            dataListJustForAdapter.add(iY, dataListJustForAdapter.remove(i17));
                            if (refreshLoadMoreLayoutG != null) {
                                refreshLoadMoreLayoutG.onItemRangeMoved(i17, iY, 1);
                            }
                        } else {
                            dataListJustForAdapter.add(iY, dl2.t.f214868a.p(finderItemH));
                            if (refreshLoadMoreLayoutG != null) {
                                refreshLoadMoreLayoutG.onItemRangeInserted(iY, 1);
                            }
                            this.f126942p = i16;
                            J3(j16);
                            sb7.append("insert feed to pos:" + iY);
                        }
                    }
                }
                if (!z16 || recyclerViewF3 == null) {
                    sb6 = sb7;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(iY));
                    Collections.reverse(arrayList2);
                    sb6 = sb7;
                    ie0.a.d(recyclerViewF3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderPopupUIC", "insertFeed", "(Ljava/lang/String;IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                    recyclerViewF3.b1(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(recyclerViewF3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPopupUIC", "insertFeed", "(Ljava/lang/String;IZ)V", "Undefined", "smoothScrollToPosition", "(I)V");
                }
                sb6.append(" scrollToInsertFeed=" + z16 + '!');
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", sb6.toString(), null);
            }
        }
    }

    public final boolean G3(com.tencent.mm.plugin.finder.extension.reddot.ra raVar, int i16) {
        sf2.j5 j5Var;
        nk2 nk2Var;
        Object next;
        nk2 nk2Var2;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        FinderHomeTabFragment finderHomeTabFragmentE3 = ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).E3(i16);
        if (finderHomeTabFragmentE3 == null || !(finderHomeTabFragmentE3.getActivity() instanceof AppCompatActivity)) {
            return false;
        }
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.b(finderHomeTabFragmentE3).a(u70.class);
        if (!((u70) c1VarA).J3()) {
            c1VarA = null;
        }
        u70 u70Var = (u70) c1VarA;
        if (u70Var != null) {
            FinderTimelineFeedLoader finderTimelineFeedLoaderD3 = u70Var.D3();
            Iterable dataListJustForAdapter = finderTimelineFeedLoaderD3 != null ? finderTimelineFeedLoaderD3.getDataListJustForAdapter() : null;
            if (dataListJustForAdapter != null) {
                Iterator it = dataListJustForAdapter.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if ((raVar == null || (nk2Var2 = raVar.N) == null || ((sf2.j5) next).getItemId() != nk2Var2.getLong(3)) ? false : true) {
                        break;
                    }
                }
                j5Var = (sf2.j5) next;
            } else {
                j5Var = null;
            }
            if (j5Var != null) {
                StringBuilder sb6 = new StringBuilder("feed:");
                sb6.append(ah0.v.t((raVar == null || (nk2Var = raVar.N) == null) ? 0L : nk2Var.getLong(3)));
                sb6.append(" exist!");
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderPopupUIC", sb6.toString(), null);
                return true;
            }
        }
        return false;
    }

    public final void I3(com.tencent.mm.plugin.finder.view.oe source, com.tencent.mm.plugin.finder.extension.reddot.ra raVar) {
        kotlin.jvm.internal.o.g(source, "source");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", source + " revokeFinderPopup," + raVar + '!', null);
        SparseArray sparseArray = this.f126933d;
        if (sparseArray != null) {
            int size = sparseArray.size();
            for (int i16 = 0; i16 < size; i16++) {
                sparseArray.keyAt(i16);
                sf2.y1 y1Var = ((sf2.l4) sparseArray.valueAt(i16)).f355449a;
                sf2.p4 p4Var = y1Var != null ? y1Var.f355683h : null;
                if (p4Var != null) {
                    p4Var.f355517c = source;
                }
            }
        }
        if (raVar != null) {
            pp2.z8 z8VarKe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke();
            String string = source.toString();
            LinkedList linkedList = new LinkedList();
            og5 og5Var = new og5();
            og5Var.set(0, raVar.field_revokeId);
            linkedList.add(og5Var);
            z8VarKe.N(string, linkedList);
        }
    }

    public final void J3(long j16) {
        boolean z16;
        if (j16 != this.f126943q) {
            boolean z17 = false;
            if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (z16 || vs4.c.a()) {
                z17 = true;
            } else {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderPopupUIC", "insertFeedId from " + ah0.v.t(this.f126943q) + " to " + ah0.v.t(j16) + '!', null);
            }
        }
        this.f126943q = j16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kv(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126939m = oh5.h.a(fv.f126399d);
        this.f126940n = oh5.h.a(dv.f126155d);
        E3();
        this.f126942p = -1;
    }
}
