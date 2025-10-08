package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes9.dex */
public final class gh extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kh f100945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f100946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f100947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gh(kh khVar, List list, boolean z16) {
        super(0);
        this.f100945d = khVar;
        this.f100946e = list;
        this.f100947f = z16;
    }

    @Override // di5.a
    public Object invoke() {
        int iNextIndex;
        int i16;
        wh whVar = this.f100945d.f101333m;
        if (whVar != null) {
            List<d52.b> msgList = this.f100946e;
            kotlin.jvm.internal.o.g(msgList, "msgList");
            StringBuilder sb6 = new StringBuilder("presenter.getData(");
            kh khVar = whVar.f105122d;
            sb6.append(khVar.f101335o.hashCode());
            sb6.append(" --- ");
            ArrayList arrayList = khVar.f101335o;
            sb6.append(arrayList);
            sb6.append(')');
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", sb6.toString(), null);
            int size = arrayList.size();
            if (arrayList.isEmpty()) {
                arrayList.addAll(msgList);
            } else {
                arrayList.get(ph5.c0.h(arrayList));
                for (d52.b bVar : msgList) {
                    Iterator it = arrayList.iterator();
                    int i17 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i17 = -1;
                            break;
                        }
                        d52.b bVar2 = (d52.b) it.next();
                        if (bVar2.f208196d.i() == bVar.f208196d.i() && bVar2.f208196d.d() == bVar.f208196d.d()) {
                            break;
                        }
                        i17++;
                    }
                    if (i17 == -1) {
                        arrayList.add(bVar);
                    } else {
                        arrayList.set(i17, bVar);
                    }
                }
                ph5.g0.t(arrayList, jh.f101242d);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyPresenter", "increment size " + msgList.size(), null);
                if (!msgList.isEmpty()) {
                    long j16 = khVar.f101330g.get();
                    if (j16 > 0) {
                        ListIterator listIterator = arrayList.listIterator(arrayList.size());
                        while (true) {
                            if (!listIterator.hasPrevious()) {
                                iNextIndex = -1;
                                break;
                            }
                            if (((d52.b) listIterator.previous()).f208196d.i() == j16) {
                                iNextIndex = listIterator.nextIndex();
                                break;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyPresenter", "unread index " + iNextIndex + ", raw size " + arrayList.size(), null);
                        if (iNextIndex != -1) {
                            if (iNextIndex >= 0) {
                                int i18 = 0;
                                while (true) {
                                    ((d52.b) arrayList.get(i18)).f208197e = false;
                                    if (i18 == iNextIndex) {
                                        break;
                                    }
                                    i18++;
                                }
                            }
                            if (iNextIndex != ph5.c0.h(arrayList)) {
                                ((d52.b) arrayList.get(iNextIndex)).f208197e = true;
                            }
                        }
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyPresenter", "mergeData after", null);
            if (arrayList.isEmpty()) {
                i16 = 0;
                ah0.v.V(new vh(whVar.getResources().getString(R.string.nkw), whVar, false, whVar.getResources().getColor(R.color.BW_0_Alpha_0_3)));
            } else {
                i16 = 0;
                ah0.v.V(new vh(null, whVar, false, 0));
            }
            if (this.f100947f) {
                RefreshLoadMoreLayout refreshLoadMoreLayout = whVar.f105129n;
                if (refreshLoadMoreLayout != null) {
                    refreshLoadMoreLayout.P(i16);
                }
                StringBuilder sb7 = new StringBuilder("finishLoadMore: onFinishRefresh notifyDataSetChanged size:");
                RecyclerView recyclerView = whVar.f105128m;
                if (recyclerView == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                sb7.append(adapter != null ? Integer.valueOf(adapter.getItemCount()) : null);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveMention.NotifyViewCallback", sb7.toString(), null);
                RecyclerView recyclerView2 = whVar.f105128m;
                if (recyclerView2 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
                if (adapter2 != null) {
                    adapter2.notifyDataSetChanged();
                }
            } else {
                s65.q3 q3Var = new s65.q3(1);
                q3Var.f352594g = false;
                q3Var.f352593f = true ^ msgList.isEmpty();
                q3Var.f352595h = msgList.size();
                RecyclerView recyclerView3 = whVar.f105128m;
                if (recyclerView3 == null) {
                    kotlin.jvm.internal.o.o("recyclerView");
                    throw null;
                }
                androidx.recyclerview.widget.c2 adapter3 = recyclerView3.getAdapter();
                if (adapter3 != null) {
                    adapter3.notifyItemRangeInserted(size, msgList.size());
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout2 = whVar.f105129n;
                if (refreshLoadMoreLayout2 != null) {
                    refreshLoadMoreLayout2.onPreFinishLoadMoreSmooth(q3Var);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
