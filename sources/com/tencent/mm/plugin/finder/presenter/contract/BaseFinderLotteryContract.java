package com.tencent.mm.plugin.finder.presenter.contract;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.z;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.model.internal.BaseFeedLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.d2;
import dz0.pa;
import gj2.c;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import lq1.v;
import pn2.l0;
import s65.o3;
import s65.q1;
import s65.q3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract;", "", "()V", "Presenter", "ViewCallback", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes.dex */
public final class BaseFinderLotteryContract {

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$ViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$Presenter;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static class ViewCallback implements c {

        /* renamed from: d */
        public final MMActivity f115642d;

        /* renamed from: e */
        public final Presenter f115643e;

        /* renamed from: f */
        public RefreshLoadMoreLayout f115644f;

        public ViewCallback(MMActivity activity, Presenter presenter, boolean z16) {
            o.g(activity, "activity");
            o.g(presenter, "presenter");
            this.f115642d = activity;
            this.f115643e = presenter;
        }

        public final RefreshLoadMoreLayout a() {
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f115644f;
            if (refreshLoadMoreLayout != null) {
                return refreshLoadMoreLayout;
            }
            o.o("rlLayout");
            throw null;
        }

        public final void e(boolean z16) {
            View viewFindViewById = this.f115642d.findViewById(R.id.irl);
            if (viewFindViewById == null) {
                return;
            }
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$ViewCallback", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$ViewCallback", "showProgress", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115642d;
        }
    }

    static {
        new BaseFinderLotteryContract();
    }

    private BaseFinderLotteryContract() {
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$Presenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$ViewCallback;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static abstract class Presenter implements gj2.a {

        /* renamed from: d */
        public final BaseFeedLoader f115637d;

        /* renamed from: e */
        public WxRecyclerAdapter f115638e;

        /* renamed from: f */
        public ViewCallback f115639f;

        /* renamed from: g */
        public final q1 f115640g;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$Presenter$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(i iVar) {
                this();
            }
        }

        static {
            new Companion(null);
        }

        public Presenter(BaseFeedLoader loader) {
            o.g(loader, "loader");
            this.f115637d = loader;
            this.f115640g = new q1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract.Presenter.1
                public AnonymousClass1() {
                }

                @Override // s65.m1
                public void onChanged() {
                    ViewCallback viewCallback = Presenter.this.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onChanged();
                    }
                }

                @Override // s65.m1
                public void onItemRangeChanged(int i16, int i17) {
                    Presenter presenter = Presenter.this;
                    ViewCallback viewCallback = presenter.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onItemRangeChanged(i16 + presenter.e().X(), i17);
                    }
                }

                @Override // s65.m1
                public void onItemRangeInserted(int i16, int i17) {
                    Presenter presenter = Presenter.this;
                    ViewCallback viewCallback = presenter.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onItemRangeInserted(i16 + presenter.e().X(), i17);
                    }
                }

                @Override // s65.m1
                public void onItemRangeMoved(int i16, int i17, int i18) {
                    Presenter presenter = Presenter.this;
                    ViewCallback viewCallback = presenter.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onItemRangeMoved(i16 + presenter.e().X(), i17 + presenter.e().X(), i18);
                    }
                }

                @Override // s65.m1
                public void onItemRangeRemoved(int i16, int i17) {
                    Presenter presenter = Presenter.this;
                    ViewCallback viewCallback = presenter.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onItemRangeRemoved(i16 + presenter.e().X(), i17);
                    }
                }

                @Override // s65.p1
                public void onPreFinishLoadMore(q3 reason) {
                    o.g(reason, "reason");
                    ViewCallback viewCallback = Presenter.this.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().O(reason);
                    }
                }

                @Override // s65.p1
                public void onPreFinishLoadMoreSmooth(q3 reason) {
                    o.g(reason, "reason");
                    ViewCallback viewCallback = Presenter.this.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onPreFinishLoadMoreSmooth(reason);
                    }
                }

                @Override // s65.p1
                public void onPreFinishRefresh(q3 reason) {
                    o.g(reason, "reason");
                    ViewCallback viewCallback = Presenter.this.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onPreFinishRefresh(reason);
                    }
                }

                @Override // s65.m1
                public void onItemRangeChanged(int i16, int i17, Object obj) {
                    Presenter presenter = Presenter.this;
                    ViewCallback viewCallback = presenter.f115639f;
                    if (viewCallback != null) {
                        viewCallback.a().onItemRangeChanged(i16 + presenter.e().X(), i17, obj);
                    }
                }
            };
        }

        public abstract WxRecyclerAdapter c();

        public final WxRecyclerAdapter e() {
            WxRecyclerAdapter wxRecyclerAdapter = this.f115638e;
            if (wxRecyclerAdapter != null) {
                return wxRecyclerAdapter;
            }
            o.o("adapter");
            throw null;
        }

        public void f(final ViewCallback callback) {
            o.g(callback, "callback");
            WxRecyclerAdapter wxRecyclerAdapterC = c();
            o.g(wxRecyclerAdapterC, "<set-?>");
            this.f115638e = wxRecyclerAdapterC;
            this.f115639f = callback;
            MMActivity mMActivity = callback.f115642d;
            View viewFindViewById = mMActivity.findViewById(R.id.m6e);
            o.f(viewFindViewById, "findViewById(...)");
            callback.f115644f = (RefreshLoadMoreLayout) viewFindViewById;
            callback.a().setEnableRefresh(false);
            final RecyclerView recyclerView = callback.a().getRecyclerView();
            ((kq1.a) ((v) n0.c(v.class))).pe(recyclerView, "finder_live_lottery_record_view");
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            recyclerView.setAdapter(callback.f115643e.e());
            callback.a().setActionCallback(new o3() { // from class: com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract$ViewCallback$initView$1
                @Override // s65.o3
                public void b(int i16) {
                    BaseFeedLoader.requestLoadMore$default(callback.f115643e.f115637d, false, 1, null);
                }

                @Override // s65.o3
                public void c(q3 reason) {
                    o.g(reason, "reason");
                }

                @Override // s65.o3
                public void d(int i16, l75.a aVar, boolean z16) {
                    callback.f115643e.f115637d.requestRefresh();
                    ((d2) ((pa) n0.c(pa.class))).getClass();
                    recyclerView.setItemAnimator(new l0());
                }

                @Override // s65.o3
                public void e(q3 reason) {
                    o.g(reason, "reason");
                    BaseFinderLotteryContract.ViewCallback viewCallback = callback;
                    RefreshLoadMoreLayout.u(viewCallback.a(), null, 1, null);
                    final RecyclerView recyclerView2 = recyclerView;
                    recyclerView2.postDelayed(new Runnable() { // from class: com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract$ViewCallback$initView$1$onRefreshEnd$1
                        @Override // java.lang.Runnable
                        public final void run() {
                            recyclerView2.setItemAnimator(new z());
                        }
                    }, 1000L);
                    viewCallback.e(false);
                }
            });
            callback.e(true);
            ah0.v.T(300L, new BaseFinderLotteryContract$ViewCallback$initView$2(callback));
            Dispatcher.register$default(this.f115637d, this.f115640g, false, 2, null);
        }

        @Override // gj2.a
        public void onDetach() {
            this.f115637d.unregister(this.f115640g);
        }

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/finder/presenter/contract/BaseFinderLotteryContract$Presenter$1", "Ls65/q1;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract$Presenter$1 */
        /* loaded from: classes2.dex */
        public final class AnonymousClass1 implements q1 {
            public AnonymousClass1() {
            }

            @Override // s65.m1
            public void onChanged() {
                ViewCallback viewCallback = Presenter.this.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onChanged();
                }
            }

            @Override // s65.m1
            public void onItemRangeChanged(int i16, int i17) {
                Presenter presenter = Presenter.this;
                ViewCallback viewCallback = presenter.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onItemRangeChanged(i16 + presenter.e().X(), i17);
                }
            }

            @Override // s65.m1
            public void onItemRangeInserted(int i16, int i17) {
                Presenter presenter = Presenter.this;
                ViewCallback viewCallback = presenter.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onItemRangeInserted(i16 + presenter.e().X(), i17);
                }
            }

            @Override // s65.m1
            public void onItemRangeMoved(int i16, int i17, int i18) {
                Presenter presenter = Presenter.this;
                ViewCallback viewCallback = presenter.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onItemRangeMoved(i16 + presenter.e().X(), i17 + presenter.e().X(), i18);
                }
            }

            @Override // s65.m1
            public void onItemRangeRemoved(int i16, int i17) {
                Presenter presenter = Presenter.this;
                ViewCallback viewCallback = presenter.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onItemRangeRemoved(i16 + presenter.e().X(), i17);
                }
            }

            @Override // s65.p1
            public void onPreFinishLoadMore(q3 reason) {
                o.g(reason, "reason");
                ViewCallback viewCallback = Presenter.this.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().O(reason);
                }
            }

            @Override // s65.p1
            public void onPreFinishLoadMoreSmooth(q3 reason) {
                o.g(reason, "reason");
                ViewCallback viewCallback = Presenter.this.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onPreFinishLoadMoreSmooth(reason);
                }
            }

            @Override // s65.p1
            public void onPreFinishRefresh(q3 reason) {
                o.g(reason, "reason");
                ViewCallback viewCallback = Presenter.this.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onPreFinishRefresh(reason);
                }
            }

            @Override // s65.m1
            public void onItemRangeChanged(int i16, int i17, Object obj) {
                Presenter presenter = Presenter.this;
                ViewCallback viewCallback = presenter.f115639f;
                if (viewCallback != null) {
                    viewCallback.a().onItemRangeChanged(i16 + presenter.e().X(), i17, obj);
                }
            }
        }
    }
}
