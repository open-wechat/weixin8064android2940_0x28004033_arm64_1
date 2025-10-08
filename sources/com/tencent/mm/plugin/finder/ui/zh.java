package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.model.FinderFeedShareRelativeListLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.feed.model.internal.IResponse;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class zh extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderShareFeedRelUI f122323d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFeedShareRelativeListLoader f122324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zh(FinderShareFeedRelUI finderShareFeedRelUI, FinderFeedShareRelativeListLoader finderFeedShareRelativeListLoader) {
        super(1);
        this.f122323d = finderShareFeedRelUI;
        this.f122324e = finderFeedShareRelativeListLoader;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Throwable {
        fk2.d4 d4Var;
        RecyclerView recyclerView;
        BaseFeedLoader baseFeedLoader;
        DataBuffer<T> dataListJustForAdapter;
        com.tencent.mm.plugin.finder.feed.r0 r0Var;
        RefreshLoadMoreLayout refreshLoadMoreLayoutL;
        int i16;
        boolean z16;
        Throwable th6;
        IResponse it = (IResponse) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.feed.v8 v8Var = this.f122323d.B;
        Throwable th7 = null;
        if (v8Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        v8Var.l().setEnableLoadMore((this.f122323d.u7().C || this.f122323d.S1) ? false : true);
        zk zkVar = this.f122323d.A;
        if (zkVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        boolean z17 = zkVar.f122329p1;
        if (!z17) {
            String str = zkVar.V;
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.s(str, "checkAutoRemoveBackupFeed return forenterPullRequestDone", null);
            } else {
                com.tencent.mm.plugin.finder.feed.r0 r0Var2 = zkVar.f101373g;
                if (r0Var2 != null && (recyclerView = r0Var2.getRecyclerView()) != null) {
                    androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
                    WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
                    if (wxRecyclerAdapter != null) {
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        FinderLinearLayoutManager finderLinearLayoutManager = layoutManager instanceof FinderLinearLayoutManager ? (FinderLinearLayoutManager) layoutManager : null;
                        if (finderLinearLayoutManager != null && (baseFeedLoader = zkVar.f101244s) != null && (dataListJustForAdapter = baseFeedLoader.getDataListJustForAdapter()) != 0 && (r0Var = zkVar.f101373g) != null && (refreshLoadMoreLayoutL = r0Var.l()) != null) {
                            int iW = finderLinearLayoutManager.w();
                            int iY = finderLinearLayoutManager.y();
                            if (iW < 0 || iW != iY) {
                                th7 = null;
                                com.tencent.mm.sdk.platformtools.m2.j(str, "checkAutoRemoveBackupFeed  return [" + iW + ' ' + iY + ']', null);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.j(str, "checkAutoRemoveBackupFeed ", null);
                                androidx.recyclerview.widget.h3 h3VarP0 = recyclerView.p0(iW, false);
                                c75.s0 s0Var = h3VarP0 instanceof c75.s0 ? (c75.s0) h3VarP0 : null;
                                if (s0Var != null) {
                                    Object obj2 = s0Var.f20435i;
                                    BaseFinderFeed baseFinderFeed = obj2 instanceof BaseFinderFeed ? (BaseFinderFeed) obj2 : null;
                                    if (baseFinderFeed != null) {
                                        Iterator it5 = dataListJustForAdapter.iterator();
                                        int i17 = 0;
                                        while (true) {
                                            if (!it5.hasNext()) {
                                                i16 = -1;
                                                break;
                                            }
                                            sf2.j5 j5Var = (sf2.j5) it5.next();
                                            BaseFinderFeed baseFinderFeed2 = j5Var instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var : null;
                                            if (baseFinderFeed2 != null && baseFinderFeed2.getItemId() == baseFinderFeed.getItemId()) {
                                                i16 = i17;
                                                break;
                                            }
                                            i17++;
                                        }
                                        int i18 = i16 + 1;
                                        sf2.j5 j5Var2 = (i18 < 0 || i18 >= dataListJustForAdapter.size()) ? null : (sf2.j5) dataListJustForAdapter.get(i18);
                                        if (j5Var2 != null) {
                                            BaseFinderFeed baseFinderFeed3 = j5Var2 instanceof BaseFinderFeed ? (BaseFinderFeed) j5Var2 : null;
                                            if ((baseFinderFeed3 == null || baseFinderFeed3.getIsBackupFeed()) ? false : true) {
                                                z16 = false;
                                            } else {
                                                int itemCount = wxRecyclerAdapter.getItemCount() - wxRecyclerAdapter.X();
                                                int iX = iY - wxRecyclerAdapter.X();
                                                boolean z18 = i16 >= 0 && i18 >= 0 && i18 > i16 && iX >= 0 && iX != i18;
                                                if (z18) {
                                                    dataListJustForAdapter.remove(i18);
                                                    refreshLoadMoreLayoutL.onItemRangeRemoved(i18, 1);
                                                }
                                                StringBuilder sb6 = new StringBuilder("checkAutoRemoveBackupFeed ");
                                                sb6.append(j42.w.h(baseFinderFeed, false, 1, null));
                                                sb6.append(" isAutoRemove:");
                                                sb6.append(z18);
                                                sb6.append(" curIndex:");
                                                sb6.append(i16);
                                                sb6.append(" backupIndex:");
                                                sb6.append(i18);
                                                sb6.append(" lastVisibleItem:");
                                                sb6.append(iX);
                                                sb6.append(" itemCount:");
                                                sb6.append(itemCount);
                                                sb6.append(" backupFeed:");
                                                th6 = null;
                                                sb6.append(j42.w.h(j5Var2, false, 1, null));
                                                com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
                                                th7 = th6;
                                            }
                                        } else {
                                            z16 = false;
                                        }
                                        th6 = null;
                                        com.tencent.mm.sdk.platformtools.m2.j(str, "checkAutoRemoveBackupFeed return for " + j42.w.h(j5Var2, z16, 1, null), null);
                                        th7 = th6;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            zk zkVar2 = this.f122323d.A;
            if (zkVar2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw th7;
            }
            zkVar2.f122329p1 = true;
        }
        if (!it.getHasMore() && it.getPullType() == 19) {
            com.tencent.mm.plugin.finder.feed.v8 v8Var2 = this.f122323d.B;
            if (v8Var2 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var2.l().setEnableRefresh(false);
            com.tencent.mm.plugin.finder.feed.v8 v8Var3 = this.f122323d.B;
            if (v8Var3 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var3.l().setLimitTopRequest(-1);
            com.tencent.mm.plugin.finder.feed.v8 v8Var4 = this.f122323d.B;
            if (v8Var4 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var4.l().setRefreshTargetY(-1);
            com.tencent.mm.plugin.finder.feed.v8 v8Var5 = this.f122323d.B;
            if (v8Var5 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var5.l().setDamping(0.0f);
            com.tencent.mm.plugin.finder.feed.v8 v8Var6 = this.f122323d.B;
            if (v8Var6 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var6.l().animate().cancel();
            com.tencent.mm.plugin.finder.feed.v8 v8Var7 = this.f122323d.B;
            if (v8Var7 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var7.l().setTranslationY(0.0f);
            com.tencent.mm.plugin.finder.feed.v8 v8Var8 = this.f122323d.B;
            if (v8Var8 == null) {
                kotlin.jvm.internal.o.o("viewCallback");
                throw null;
            }
            v8Var8.l().getRecyclerView().setTranslationY(0.0f);
        }
        if (it.getPullType() == 2) {
            FinderShareFeedRelUI finderShareFeedRelUI = this.f122323d;
            zk zkVar3 = finderShareFeedRelUI.A;
            if (zkVar3 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            if (!zkVar3.K) {
                zkVar3.K = true;
                com.tencent.mm.plugin.finder.feed.v8 v8Var9 = finderShareFeedRelUI.B;
                if (v8Var9 == null) {
                    kotlin.jvm.internal.o.o("viewCallback");
                    throw null;
                }
                v8Var9.l().post(new xh(this.f122323d));
                com.tencent.mm.sdk.platformtools.m2.j(this.f122324e.getF116508d(), "preload for enter", null);
                sf2.j5 j5Var3 = (sf2.j5) ph5.n0.X(this.f122323d.u7().getDataList());
                AppCompatActivity context = this.f122323d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
                fk2.o0 o0VarN3 = jzVar != null ? jzVar.N3(-1) : null;
                fk2.a4 a4Var = o0VarN3 instanceof fk2.a4 ? (fk2.a4) o0VarN3 : null;
                if (j5Var3 instanceof BaseFinderFeed) {
                    if ((a4Var == null || (d4Var = a4Var.f230209y) == null || ((BaseFinderFeed) j5Var3).getFeedObject().getId() != d4Var.f230251a) ? false : true) {
                        fk2.d4 d4Var2 = a4Var.f230209y;
                        FinderItem finderItem = d4Var2 != null ? d4Var2.f230255c : null;
                        if (finderItem != null) {
                            finderItem.setEnhanceTriggerConfig(((BaseFinderFeed) j5Var3).getFeedObject().getEnhanceTriggerConfig());
                        }
                    }
                }
            }
        }
        FinderShareFeedRelUI activity = this.f122323d;
        kotlin.jvm.internal.o.g(activity, "activity");
        sk2.u uVar = (sk2.u) d05.z.f207384a.a(activity).a(sk2.u.class);
        c75.s0 s0VarB3 = uVar.B3();
        if (s0VarB3 != null) {
            int iH = ((c75.c) s0VarB3.f20435i).h();
            if ((!uVar.f357012q && iH == 3001) || iH == 2) {
                uVar.f357012q = true;
                rd5.u0 u0Var = rd5.t0.f344539d;
                sk2.n nVar = new sk2.n(uVar);
                rd5.t0 t0Var = (rd5.t0) u0Var;
                t0Var.getClass();
                uVar.f357013r = t0Var.z(nVar, 10000L, false);
                View itemView = s0VarB3.itemView;
                kotlin.jvm.internal.o.f(itemView, "itemView");
                s65.a1.h(itemView, new sk2.o(uVar));
            }
        }
        if ((it instanceof com.tencent.mm.plugin.finder.feed.model.z1) && it.getPullType() == 19) {
            List incrementList = it.getIncrementList();
            if ((incrementList != null ? incrementList.size() : 0) >= 0) {
                FinderShareFeedRelUI finderShareFeedRelUI2 = this.f122323d;
                zk zkVar4 = finderShareFeedRelUI2.A;
                if (zkVar4 == null) {
                    kotlin.jvm.internal.o.o("presenter");
                    throw null;
                }
                if (zkVar4.f103121J) {
                    com.tencent.mm.plugin.finder.feed.v8 v8Var10 = finderShareFeedRelUI2.B;
                    if (v8Var10 == null) {
                        kotlin.jvm.internal.o.o("viewCallback");
                        throw null;
                    }
                    RecyclerView recyclerView2 = v8Var10.getRecyclerView();
                    if (recyclerView2 != null) {
                        recyclerView2.post(new yh(this.f122323d));
                    }
                }
            }
            zk zkVar5 = this.f122323d.A;
            if (zkVar5 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            zkVar5.f103121J = false;
        }
        return oh5.f0.f319900a;
    }
}
