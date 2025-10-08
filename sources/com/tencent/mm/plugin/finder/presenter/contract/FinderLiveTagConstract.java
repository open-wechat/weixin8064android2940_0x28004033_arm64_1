package com.tencent.mm.plugin.finder.presenter.contract;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.r;
import c75.s;
import c75.s0;
import c75.x;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.ll;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import gj2.a;
import gj2.c;
import j45.t;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import md2.k4;
import oh5.n;
import ph5.n0;
import qb2.nc;
import sf2.j5;
import sf2.r2;
import tb2.e;
import wq4.k52;
import zd2.z0;
import zp2.v0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract;", "", "()V", "Presenter", "ViewCallback", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FinderLiveTagConstract {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$Presenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class Presenter implements a {

        /* renamed from: i */
        public static final /* synthetic */ int f115863i = 0;

        /* renamed from: d */
        public final ArrayList f115864d;

        /* renamed from: e */
        public final boolean f115865e;

        /* renamed from: f */
        public WxRecyclerAdapter f115866f;

        /* renamed from: g */
        public e f115867g;

        /* renamed from: h */
        public ViewCallback f115868h;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$Presenter$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        public Presenter(ArrayList tagData, boolean z16) {
            o.g(tagData, "tagData");
            this.f115864d = tagData;
            this.f115865e = z16;
        }

        public void c(final ViewCallback callback) {
            o.g(callback, "callback");
            StringBuilder sb6 = new StringBuilder("onAttach tagData:");
            ArrayList arrayList = this.f115864d;
            sb6.append(arrayList);
            sb6.append(" hasNextAction:");
            sb6.append(this.f115865e);
            m2.j("FinderLiveTagConstract.Presenter", sb6.toString(), null);
            e eVar = nc.E;
            if (eVar == null) {
                eVar = new e("FinderLiveTagConstract");
            }
            this.f115867g = eVar;
            boolean z16 = false;
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract$Presenter$onAttach$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    i2 i2Var;
                    e eVar2 = e.f363001m;
                    return new ll((eVar2 == null || (i2Var = ((z0) eVar2.a(z0.class)).f444366m) == null) ? null : (k52) ((g3) i2Var).getValue());
                }
            }, arrayList, false);
            wxRecyclerAdapter.f20416o = new x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract$Presenter$onAttach$2$1
                @Override // c75.x
                public void y1(c2 adapter, View view, int i16, h3 h3Var) throws ClassNotFoundException {
                    LinkedList list;
                    s0 holder = (s0) h3Var;
                    o.g(adapter, "adapter");
                    o.g(view, "view");
                    o.g(holder, "holder");
                    int i17 = FinderLiveTagConstract.Presenter.f115863i;
                    FinderLiveTagConstract.Presenter presenter = this.f115869d;
                    presenter.getClass();
                    m2.j("FinderLiveTagConstract.Presenter", "selected tagIndex:" + i16, null);
                    FinderLiveTagConstract.ViewCallback viewCallback = presenter.f115868h;
                    if (viewCallback != null) {
                        Intent intent = new Intent();
                        Class<?> cls = (Class) ((n) v0.f446745z).getValue();
                        MMActivity mMActivity = viewCallback.f115870d;
                        intent.setClass(mMActivity, cls);
                        intent.putExtra("KEY_HAS_NEXT_ACTION", presenter.f115865e);
                        j5 j5Var = (j5) n0.Y(presenter.f115864d, i16);
                        k52 k52Var = (j5Var == null || !(j5Var instanceof r2)) ? null : ((r2) j5Var).f355564d;
                        StringBuilder sb7 = new StringBuilder("tagIndex:");
                        sb7.append(i16);
                        sb7.append(", selectTag:");
                        sb7.append(k52Var != null ? k52Var.getString(1) : null);
                        sb7.append(", selectTag.subList:");
                        sb7.append((k52Var == null || (list = k52Var.getList(2)) == null) ? null : Integer.valueOf(list.size()));
                        m2.j("FinderLiveTagConstract.Presenter", sb7.toString(), null);
                        intent.putExtra("KEY_TAG_INFO", k52Var != null ? k52Var.toByteArray() : null);
                        mMActivity.startActivityForResult(intent, 1);
                    }
                }
            };
            this.f115866f = wxRecyclerAdapter;
            this.f115868h = callback;
            MMActivity mMActivity = callback.f115870d;
            View viewFindViewById = mMActivity.findViewById(R.id.fmz);
            o.f(viewFindViewById, "findViewById(...)");
            callback.f115872f = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = mMActivity.findViewById(R.id.fn1);
            o.f(viewFindViewById2, "findViewById(...)");
            callback.f115873g = (TextView) viewFindViewById2;
            View viewFindViewById3 = mMActivity.findViewById(R.id.fn2);
            o.f(viewFindViewById3, "findViewById(...)");
            View viewFindViewById4 = mMActivity.findViewById(R.id.fn0);
            o.f(viewFindViewById4, "findViewById(...)");
            callback.f115874h = (TextView) viewFindViewById4;
            View viewFindViewById5 = mMActivity.findViewById(R.id.fmy);
            o.f(viewFindViewById5, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById5;
            callback.f115875i = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            RecyclerView recyclerView2 = callback.f115875i;
            if (recyclerView2 == null) {
                o.o("tagRecyclerView");
                throw null;
            }
            Presenter presenter = callback.f115871e;
            WxRecyclerAdapter wxRecyclerAdapter2 = presenter.f115866f;
            if (wxRecyclerAdapter2 == null) {
                o.o("adapter");
                throw null;
            }
            recyclerView2.setAdapter(wxRecyclerAdapter2);
            RecyclerView recyclerView3 = callback.f115875i;
            if (recyclerView3 == null) {
                o.o("tagRecyclerView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = recyclerView3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null && !k4.f304092a.Z1(mMActivity)) {
                marginLayoutParams.bottomMargin += nk.c(mMActivity);
            }
            TextView textView = callback.f115873g;
            if (textView == null) {
                o.o("cancelBtn");
                throw null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract$ViewCallback$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    FinderLiveTagConstract.ViewCallback viewCallback = callback;
                    viewCallback.f115870d.setResult(0);
                    viewCallback.f115870d.finish();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            if (!t.b(mMActivity)) {
                RelativeLayout relativeLayout = callback.f115872f;
                if (relativeLayout == null) {
                    o.o("header");
                    throw null;
                }
                ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin += nk.h(mMActivity);
                }
            }
            TextView textViewE = callback.e();
            e eVar2 = presenter.f115867g;
            if (eVar2 == null) {
                o.o("liveData");
                throw null;
            }
            i2 i2Var = ((z0) eVar2.a(z0.class)).f444366m;
            if ((i2Var != null ? (k52) ((g3) i2Var).getValue() : null) != null) {
                e eVar3 = presenter.f115867g;
                if (eVar3 == null) {
                    o.o("liveData");
                    throw null;
                }
                k52 k52Var = (k52) ((g3) ((z0) eVar3.a(z0.class)).f444366m).getValue();
                String string = k52Var != null ? k52Var.getString(1) : null;
                if (!(string == null || string.length() == 0)) {
                    z16 = true;
                }
            }
            textViewE.setEnabled(z16);
            if (presenter.f115865e) {
                callback.e().setText(mMActivity.getContext().getResources().getString(R.string.f6o));
                callback.e().setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract$ViewCallback$initView$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(view);
                        Object[] array = arrayList2.toArray();
                        arrayList2.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        callback.a();
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            } else {
                callback.e().setText(mMActivity.getContext().getResources().getString(R.string.v5));
                callback.e().setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveTagConstract$ViewCallback$initView$5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(view);
                        Object[] array = arrayList2.toArray();
                        arrayList2.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        callback.a();
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$initView$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            }
        }

        @Override // gj2.a
        public void onDetach() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$Presenter;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class ViewCallback implements c {

        /* renamed from: d */
        public final MMActivity f115870d;

        /* renamed from: e */
        public final Presenter f115871e;

        /* renamed from: f */
        public RelativeLayout f115872f;

        /* renamed from: g */
        public TextView f115873g;

        /* renamed from: h */
        public TextView f115874h;

        /* renamed from: i */
        public RecyclerView f115875i;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveTagConstract$ViewCallback$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        public ViewCallback(MMActivity activity, Presenter presenter) {
            o.g(activity, "activity");
            o.g(presenter, "presenter");
            this.f115870d = activity;
            this.f115871e = presenter;
        }

        public final void a() {
            StringBuilder sb6 = new StringBuilder("finishWithResult hasNextAction:");
            Presenter presenter = this.f115871e;
            sb6.append(presenter.f115865e);
            m2.j("FinderLiveTagConstract.ViewCallback", sb6.toString(), null);
            boolean z16 = presenter.f115865e;
            MMActivity mMActivity = this.f115870d;
            if (!z16) {
                mMActivity.setResult(-1);
                mMActivity.finish();
                return;
            }
            new Intent();
            Intent intent = new Intent();
            intent.putExtra("KEY_START_LIVE", true);
            mMActivity.setResult(-1, intent);
            mMActivity.finish();
        }

        public final TextView e() {
            TextView textView = this.f115874h;
            if (textView != null) {
                return textView;
            }
            o.o("actionBtn");
            throw null;
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115870d;
        }
    }
}
