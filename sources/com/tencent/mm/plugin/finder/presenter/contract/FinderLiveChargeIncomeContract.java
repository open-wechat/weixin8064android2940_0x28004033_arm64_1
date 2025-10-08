package com.tencent.mm.plugin.finder.presenter.contract;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import by1.g;
import c75.r;
import c75.s;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.sk;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveWecoinHotLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import df4.y;
import gj2.a;
import iw1.f0;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg0.j1;
import s65.q1;
import s65.q3;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract;", "", "()V", "Presenter", "ViewCallback", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FinderLiveChargeIncomeContract {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$Presenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class Presenter implements a {

        /* renamed from: d, reason: collision with root package name */
        public final FinderLiveWecoinHotLoader f115798d;

        /* renamed from: e, reason: collision with root package name */
        public WxRecyclerAdapter f115799e;

        /* renamed from: f, reason: collision with root package name */
        public ViewCallback f115800f;

        /* renamed from: g, reason: collision with root package name */
        public final q1 f115801g;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$Presenter$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        public Presenter(FinderLiveWecoinHotLoader loader) {
            o.g(loader, "loader");
            this.f115798d = loader;
            this.f115801g = new q1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveChargeIncomeContract.Presenter.1
                @Override // s65.m1
                public void onChanged() {
                }

                @Override // s65.m1
                public void onItemRangeChanged(int i16, int i17) {
                }

                @Override // s65.m1
                public void onItemRangeInserted(int i16, int i17) {
                }

                @Override // s65.m1
                public void onItemRangeMoved(int i16, int i17, int i18) {
                }

                @Override // s65.m1
                public void onItemRangeRemoved(int i16, int i17) {
                }

                @Override // s65.p1
                public void onPreFinishLoadMore(q3 reason) {
                    o.g(reason, "reason");
                }

                @Override // s65.p1
                public void onPreFinishLoadMoreSmooth(q3 reason) {
                    o.g(reason, "reason");
                }

                @Override // s65.p1
                public void onPreFinishRefresh(q3 reason) {
                    o.g(reason, "reason");
                }

                @Override // s65.m1
                public void onItemRangeChanged(int i16, int i17, Object obj) {
                }
            };
        }

        public void c(final ViewCallback callback) {
            o.g(callback, "callback");
            s sVar = new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveChargeIncomeContract$Presenter$onAttach$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new sk();
                }
            };
            FinderLiveWecoinHotLoader finderLiveWecoinHotLoader = this.f115798d;
            this.f115799e = new WxRecyclerAdapter(sVar, finderLiveWecoinHotLoader.getDataListJustForAdapter(), false);
            finderLiveWecoinHotLoader.f101639i = new FinderLiveChargeIncomeContract$Presenter$onAttach$3(this);
            this.f115800f = callback;
            MMActivity mMActivity = callback.f115803d;
            View viewFindViewById = mMActivity.findViewById(R.id.eum);
            o.f(viewFindViewById, "findViewById(...)");
            callback.f115806g = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = mMActivity.findViewById(R.id.eul);
            o.f(viewFindViewById2, "findViewById(...)");
            callback.f115807h = viewFindViewById2;
            View viewFindViewById3 = mMActivity.findViewById(R.id.euk);
            o.f(viewFindViewById3, "findViewById(...)");
            callback.f115808i = (TextView) viewFindViewById3;
            View viewFindViewById4 = mMActivity.findViewById(R.id.eur);
            o.f(viewFindViewById4, "findViewById(...)");
            callback.f115809m = (TextView) viewFindViewById4;
            View viewFindViewById5 = mMActivity.findViewById(R.id.f40292bf3);
            o.f(viewFindViewById5, "findViewById(...)");
            callback.f115810n = (TextView) viewFindViewById5;
            View viewFindViewById6 = mMActivity.findViewById(R.id.euh);
            o.f(viewFindViewById6, "findViewById(...)");
            callback.f115811o = viewFindViewById6;
            View viewFindViewById7 = mMActivity.findViewById(R.id.eug);
            o.f(viewFindViewById7, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById7;
            callback.f115805f = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            RecyclerView recyclerView2 = callback.f115805f;
            if (recyclerView2 == null) {
                o.o("chargeCustomerRecyclerView");
                throw null;
            }
            Presenter presenter = callback.f115804e;
            WxRecyclerAdapter wxRecyclerAdapter = presenter.f115799e;
            if (wxRecyclerAdapter == null) {
                o.o("adapter");
                throw null;
            }
            recyclerView2.setAdapter(wxRecyclerAdapter);
            RelativeLayout relativeLayout = callback.f115806g;
            if (relativeLayout == null) {
                o.o("topGroup");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin += nk.h(mMActivity);
            View view = callback.f115807h;
            if (view == null) {
                o.o("topBackBtn");
                throw null;
            }
            view.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveChargeIncomeContract$ViewCallback$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    callback.f115803d.finish();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            TextView textView = callback.f115808i;
            if (textView == null) {
                o.o("topActionTv");
                throw null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveChargeIncomeContract$ViewCallback$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(view2);
                    Object[] array = arrayList.toArray();
                    arrayList.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    af4.i iVar = (af4.i) j1.s(af4.i.class);
                    MMActivity mMActivity2 = callback.f115803d;
                    String strFa = ((g) ((f0) n0.c(f0.class))).fa();
                    if (strFa == null) {
                        strFa = "";
                    }
                    ((y) iVar).h(mMActivity2, null, strFa, 1, false, "");
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            presenter.f115798d.requestRefresh();
            ViewCallback viewCallback = presenter.f115800f;
            if (viewCallback != null) {
                View view2 = viewCallback.f115811o;
                if (view2 == null) {
                    o.o("loadingView");
                    throw null;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback", "showProgress", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Dispatcher.register$default(finderLiveWecoinHotLoader, this.f115801g, false, 2, null);
        }

        @Override // gj2.a
        public void onDetach() {
            this.f115798d.unregister(this.f115801g);
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$ViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveChargeIncomeContract$Presenter;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class ViewCallback implements gj2.c {

        /* renamed from: d, reason: collision with root package name */
        public final MMActivity f115803d;

        /* renamed from: e, reason: collision with root package name */
        public final Presenter f115804e;

        /* renamed from: f, reason: collision with root package name */
        public RecyclerView f115805f;

        /* renamed from: g, reason: collision with root package name */
        public RelativeLayout f115806g;

        /* renamed from: h, reason: collision with root package name */
        public View f115807h;

        /* renamed from: i, reason: collision with root package name */
        public TextView f115808i;

        /* renamed from: m, reason: collision with root package name */
        public TextView f115809m;

        /* renamed from: n, reason: collision with root package name */
        public TextView f115810n;

        /* renamed from: o, reason: collision with root package name */
        public View f115811o;

        public ViewCallback(MMActivity activity, Presenter presenter) {
            o.g(activity, "activity");
            o.g(presenter, "presenter");
            this.f115803d = activity;
            this.f115804e = presenter;
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115803d;
        }
    }

    static {
        new FinderLiveChargeIncomeContract();
    }

    private FinderLiveChargeIncomeContract() {
    }
}
