package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import by1.g;
import c75.r;
import c75.s;
import c75.s0;
import c75.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.ml;
import com.tencent.mm.plugin.finder.feed.model.FinderLiveWecoinHotLoader;
import com.tencent.mm.plugin.finder.feed.model.internal.Dispatcher;
import com.tencent.mm.plugin.finder.live.widget.zm;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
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
import md2.k4;
import oq4.l;
import org.json.JSONException;
import rg0.j1;
import s65.q1;
import s65.q3;
import sf2.t2;
import wq4.th1;
import yc2.f1;
import yc2.h0;
import yc2.l1;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract;", "", "()V", "Presenter", "ViewCallback", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final class FinderLiveWeCoinHotConstract {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$Presenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class Presenter implements a {

        /* renamed from: d */
        public final FinderLiveWecoinHotLoader f115879d;

        /* renamed from: e */
        public WxRecyclerAdapter f115880e;

        /* renamed from: f */
        public ViewCallback f115881f;

        /* renamed from: g */
        public final q1 f115882g;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$Presenter$1", "Ls65/q1;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
        /* renamed from: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract$Presenter$1 */
        public final class AnonymousClass1 implements q1 {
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
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$Presenter$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
            this.f115879d = loader;
            this.f115882g = new q1() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract.Presenter.1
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
            s sVar = new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract$Presenter$onAttach$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new ml();
                }
            };
            FinderLiveWecoinHotLoader finderLiveWecoinHotLoader = this.f115879d;
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(sVar, finderLiveWecoinHotLoader.getDataListJustForAdapter(), false);
            wxRecyclerAdapter.f20416o = new x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract$Presenter$onAttach$2$1
                @Override // c75.x
                public void y1(c2 adapter, View view, int i16, h3 h3Var) throws JSONException, Resources.NotFoundException {
                    zm zmVar;
                    s0 holder = (s0) h3Var;
                    o.g(adapter, "adapter");
                    o.g(view, "view");
                    o.g(holder, "holder");
                    th1 th1Var = (th1) ((t2) holder.f20435i).f355605f.getCustom(0);
                    if (th1Var != null) {
                        ((h0) n0.c(h0.class)).Mc(l1.f434076f);
                        FinderLiveWeCoinHotConstract.ViewCallback viewCallback = this.f115883d.f115881f;
                        if (viewCallback != null && (zmVar = viewCallback.f115896r) != null) {
                            zmVar.g0(th1Var, (32 & 2) != 0 ? "" : "", 0, (32 & 8) != 0 ? null : null, false, (32 & 32) != 0 ? "" : null);
                        }
                        ((h0) n0.c(h0.class)).Mc(l1.f434077g);
                    }
                }
            };
            this.f115880e = wxRecyclerAdapter;
            finderLiveWecoinHotLoader.f101639i = new FinderLiveWeCoinHotConstract$Presenter$onAttach$3(this);
            this.f115881f = callback;
            MMActivity mMActivity = callback.f115885d;
            View viewFindViewById = mMActivity.findViewById(R.id.fr6);
            o.f(viewFindViewById, "findViewById(...)");
            callback.f115888g = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = mMActivity.findViewById(R.id.fr5);
            o.f(viewFindViewById2, "findViewById(...)");
            callback.f115889h = viewFindViewById2;
            View viewFindViewById3 = mMActivity.findViewById(R.id.fr4);
            o.f(viewFindViewById3, "findViewById(...)");
            callback.f115890i = (TextView) viewFindViewById3;
            View viewFindViewById4 = mMActivity.findViewById(R.id.fr1);
            o.f(viewFindViewById4, "findViewById(...)");
            callback.f115891m = (RelativeLayout) viewFindViewById4;
            View viewFindViewById5 = mMActivity.findViewById(R.id.fr3);
            o.f(viewFindViewById5, "findViewById(...)");
            View viewFindViewById6 = mMActivity.findViewById(R.id.fr2);
            o.f(viewFindViewById6, "findViewById(...)");
            callback.f115892n = (WeImageView) viewFindViewById6;
            View viewFindViewById7 = mMActivity.findViewById(R.id.fr0);
            o.f(viewFindViewById7, "findViewById(...)");
            callback.f115893o = (TextView) viewFindViewById7;
            View viewFindViewById8 = mMActivity.findViewById(R.id.fqp);
            o.f(viewFindViewById8, "findViewById(...)");
            callback.f115894p = (TextView) viewFindViewById8;
            View viewFindViewById9 = mMActivity.findViewById(R.id.fqx);
            o.f(viewFindViewById9, "findViewById(...)");
            callback.f115895q = viewFindViewById9;
            View viewFindViewById10 = mMActivity.findViewById(R.id.fqw);
            o.f(viewFindViewById10, "findViewById(...)");
            callback.f115887f = (RecyclerView) viewFindViewById10;
            callback.a().setLayoutManager(new LinearLayoutManager(mMActivity));
            RecyclerView recyclerViewA = callback.a();
            Presenter presenter = callback.f115886e;
            WxRecyclerAdapter wxRecyclerAdapter2 = presenter.f115880e;
            if (wxRecyclerAdapter2 == null) {
                o.o("adapter");
                throw null;
            }
            recyclerViewA.setAdapter(wxRecyclerAdapter2);
            RelativeLayout relativeLayout = callback.f115891m;
            if (relativeLayout == null) {
                o.o("titleGroup");
                throw null;
            }
            relativeLayout.setVisibility(8);
            callback.a().setVisibility(8);
            TextView textView = callback.f115894p;
            if (textView == null) {
                o.o("emptyTv");
                throw null;
            }
            textView.setVisibility(8);
            View view = callback.f115895q;
            if (view == null) {
                o.o("loadingView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            WeImageView weImageView = callback.f115892n;
            if (weImageView == null) {
                o.o("titleIv");
                throw null;
            }
            weImageView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract$ViewCallback$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view2);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    Intent intent = new Intent();
                    FinderLiveWeCoinHotConstract.ViewCallback viewCallback = callback;
                    intent.putExtra("rawUrl", o.b(viewCallback.f115886e.f115879d.f101638h, Boolean.TRUE) ? "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=support/we-coin/protocol/index#/base-protocol/v2" : "https://support.weixin.qq.com/cgi-bin/mmsupport-bin/newreadtemplate?t=support/we-coin/protocol/index");
                    l.j(viewCallback.f115885d, "webview", ".ui.tools.WebViewUI", intent, null);
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            RelativeLayout relativeLayout2 = callback.f115888g;
            if (relativeLayout2 == null) {
                o.o("topGroup");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout2.getLayoutParams();
            o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin += nk.h(mMActivity);
            View view2 = callback.f115889h;
            if (view2 == null) {
                o.o("topBackBtn");
                throw null;
            }
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract$ViewCallback$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view3);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    callback.f115885d.finish();
                    if (k4.f304092a.A1()) {
                        h0 h0Var = (h0) n0.c(h0.class);
                        f1 f1Var = f1.f433857f;
                        l1 l1Var = l1.f434075e;
                        h0Var.Jc(f1Var, String.valueOf(3));
                    }
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            TextView textView2 = callback.f115890i;
            if (textView2 == null) {
                o.o("topActionTv");
                throw null;
            }
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveWeCoinHotConstract$ViewCallback$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view3);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    if (k4.f304092a.A1()) {
                        h0 h0Var = (h0) n0.c(h0.class);
                        f1 f1Var = f1.f433857f;
                        l1 l1Var = l1.f434075e;
                        h0Var.Jc(f1Var, String.valueOf(2));
                    }
                    af4.i iVar = (af4.i) j1.s(af4.i.class);
                    MMActivity mMActivity2 = callback.f115885d;
                    String strFa = ((g) ((f0) n0.c(f0.class))).fa();
                    if (strFa == null) {
                        strFa = "";
                    }
                    ((y) iVar).h(mMActivity2, null, strFa, 1, false, "");
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            Context context = ((ViewGroup) mMActivity.findViewById(R.id.f_b)).getContext();
            o.f(context, "getContext(...)");
            zm zmVar = new zm(context, null, null, 6, null);
            callback.f115896r = zmVar;
            zmVar.R();
            zmVar.L = new FinderLiveWeCoinHotConstract$ViewCallback$initView$4$1(callback, zmVar);
            presenter.f115879d.requestRefresh();
            Dispatcher.register$default(finderLiveWecoinHotLoader, this.f115882g, false, 2, null);
        }

        @Override // gj2.a
        public void onDetach() {
            zm zmVar;
            this.f115879d.unregister(this.f115882g);
            ViewCallback viewCallback = this.f115881f;
            if (viewCallback == null || (zmVar = viewCallback.f115896r) == null) {
                return;
            }
            zmVar.T();
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$ViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveWeCoinHotConstract$Presenter;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class ViewCallback implements gj2.c {

        /* renamed from: d */
        public final MMActivity f115885d;

        /* renamed from: e */
        public final Presenter f115886e;

        /* renamed from: f */
        public RecyclerView f115887f;

        /* renamed from: g */
        public RelativeLayout f115888g;

        /* renamed from: h */
        public View f115889h;

        /* renamed from: i */
        public TextView f115890i;

        /* renamed from: m */
        public RelativeLayout f115891m;

        /* renamed from: n */
        public WeImageView f115892n;

        /* renamed from: o */
        public TextView f115893o;

        /* renamed from: p */
        public TextView f115894p;

        /* renamed from: q */
        public View f115895q;

        /* renamed from: r */
        public zm f115896r;

        public ViewCallback(MMActivity activity, Presenter presenter) {
            o.g(activity, "activity");
            o.g(presenter, "presenter");
            this.f115885d = activity;
            this.f115886e = presenter;
        }

        public final RecyclerView a() {
            RecyclerView recyclerView = this.f115887f;
            if (recyclerView != null) {
                return recyclerView;
            }
            o.o("wecoinRecyclerView");
            throw null;
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115885d;
        }
    }

    static {
        new FinderLiveWeCoinHotConstract();
    }

    private FinderLiveWeCoinHotConstract() {
    }
}
