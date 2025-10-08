package com.tencent.mm.plugin.finder.presenter.contract;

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
import com.tencent.mm.plugin.finder.convert.kl;
import com.tencent.mm.plugin.finder.presenter.contract.FinderLiveSubTagConstract;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import gj2.a;
import gj2.c;
import j45.t;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import qb2.nc;
import sf2.r2;
import tb2.e;
import wq4.k52;
import zd2.z0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract;", "", "()V", "Presenter", "ViewCallback", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class FinderLiveSubTagConstract {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$Presenter;", "Lgj2/a;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class Presenter implements a {

        /* renamed from: d */
        public final k52 f115845d;

        /* renamed from: e */
        public final ArrayList f115846e;

        /* renamed from: f */
        public final boolean f115847f;

        /* renamed from: g */
        public WxRecyclerAdapter f115848g;

        /* renamed from: h */
        public e f115849h;

        /* renamed from: i */
        public k52 f115850i;

        /* renamed from: m */
        public kl f115851m;

        /* renamed from: n */
        public ViewCallback f115852n;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$Presenter$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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

        public Presenter(k52 k52Var, ArrayList tagData, boolean z16) {
            o.g(tagData, "tagData");
            this.f115845d = k52Var;
            this.f115846e = tagData;
            this.f115847f = z16;
        }

        public void c(final ViewCallback callback) {
            o.g(callback, "callback");
            StringBuilder sb6 = new StringBuilder("onAttach parentTag:");
            k52 k52Var = this.f115845d;
            sb6.append(k52Var != null ? k52Var.getString(1) : null);
            sb6.append(" tagData:");
            ArrayList arrayList = this.f115846e;
            sb6.append(arrayList);
            sb6.append(" hasNextAction:");
            sb6.append(this.f115847f);
            m2.j("FinderLiveSubTagConstract.Presenter", sb6.toString(), null);
            e eVar = nc.E;
            if (eVar == null) {
                eVar = new e("FinderLiveSubTagConstract");
            }
            this.f115849h = eVar;
            i2 i2Var = ((z0) eVar.a(z0.class)).f444366m;
            k52 k52Var2 = i2Var != null ? (k52) ((g3) i2Var).getValue() : null;
            this.f115850i = k52Var2;
            this.f115851m = new kl(k52Var2);
            WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new s() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveSubTagConstract$Presenter$onAttach$1
                @Override // c75.s
                public r getItemConvert(int type) {
                    kl klVar = this.this$0.f115851m;
                    if (klVar != null) {
                        return klVar;
                    }
                    o.o("convert");
                    throw null;
                }
            }, arrayList, false);
            wxRecyclerAdapter.f20416o = new x() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveSubTagConstract$Presenter$onAttach$2$1
                @Override // c75.x
                public void y1(c2 adapter, View view, int i16, h3 h3Var) {
                    String string;
                    k52 k52Var3;
                    s0 holder = (s0) h3Var;
                    o.g(adapter, "adapter");
                    o.g(view, "view");
                    o.g(holder, "holder");
                    if (holder.f20435i != null) {
                        k52 k52Var4 = new k52();
                        FinderLiveSubTagConstract.Presenter presenter = this.f115853d;
                        k52 k52Var5 = presenter.f115845d;
                        k52Var4.set(0, Integer.valueOf(k52Var5 != null ? k52Var5.getInteger(0) : 0));
                        k52 k52Var6 = presenter.f115845d;
                        if (k52Var6 == null || (string = k52Var6.getString(1)) == null) {
                            string = "";
                        }
                        k52Var4.set(1, string);
                        k52Var4.set(2, k52Var6 != null ? k52Var6.getList(2) : null);
                        k52Var4.set(3, ((r2) holder.f20435i).f355564d);
                        k52Var4.set(5, Integer.valueOf(k52Var6 != null ? k52Var6.getInteger(5) : 0));
                        presenter.f115850i = k52Var4;
                        FinderLiveSubTagConstract.ViewCallback viewCallback = presenter.f115852n;
                        if (viewCallback != null) {
                            viewCallback.a();
                        }
                        kl klVar = presenter.f115851m;
                        if (klVar == null) {
                            o.o("convert");
                            throw null;
                        }
                        klVar.f98201e = presenter.f115850i;
                        adapter.notifyDataSetChanged();
                        StringBuilder sb7 = new StringBuilder("sub tag item click. selectedTag:[");
                        k52 k52Var7 = presenter.f115850i;
                        sb7.append(k52Var7 != null ? k52Var7.getString(1) : null);
                        sb7.append('-');
                        k52 k52Var8 = presenter.f115850i;
                        sb7.append((k52Var8 == null || (k52Var3 = (k52) k52Var8.getCustom(3)) == null) ? null : k52Var3.getString(1));
                        sb7.append(']');
                        m2.j("FinderLiveSubTagConstract.Presenter", sb7.toString(), null);
                    }
                }
            };
            this.f115848g = wxRecyclerAdapter;
            this.f115852n = callback;
            MMActivity mMActivity = callback.f115854d;
            View viewFindViewById = mMActivity.findViewById(R.id.fme);
            o.f(viewFindViewById, "findViewById(...)");
            callback.f115856f = (RelativeLayout) viewFindViewById;
            View viewFindViewById2 = mMActivity.findViewById(R.id.fmg);
            o.f(viewFindViewById2, "findViewById(...)");
            callback.f115857g = (WeImageView) viewFindViewById2;
            View viewFindViewById3 = mMActivity.findViewById(R.id.fmh);
            o.f(viewFindViewById3, "findViewById(...)");
            callback.f115858h = (TextView) viewFindViewById3;
            View viewFindViewById4 = mMActivity.findViewById(R.id.fmf);
            o.f(viewFindViewById4, "findViewById(...)");
            callback.f115859i = (TextView) viewFindViewById4;
            View viewFindViewById5 = mMActivity.findViewById(R.id.fmd);
            o.f(viewFindViewById5, "findViewById(...)");
            RecyclerView recyclerView = (RecyclerView) viewFindViewById5;
            callback.f115860m = recyclerView;
            recyclerView.setLayoutManager(new LinearLayoutManager(mMActivity));
            RecyclerView recyclerView2 = callback.f115860m;
            if (recyclerView2 == null) {
                o.o("tagRecyclerView");
                throw null;
            }
            Presenter presenter = callback.f115855e;
            WxRecyclerAdapter wxRecyclerAdapter2 = presenter.f115848g;
            if (wxRecyclerAdapter2 == null) {
                o.o("adapter");
                throw null;
            }
            recyclerView2.setAdapter(wxRecyclerAdapter2);
            RecyclerView recyclerView3 = callback.f115860m;
            if (recyclerView3 == null) {
                o.o("tagRecyclerView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = recyclerView3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null && !t.b(mMActivity)) {
                marginLayoutParams.bottomMargin += nk.c(mMActivity);
            }
            TextView textView = callback.f115858h;
            if (textView == null) {
                o.o("titleTv");
                throw null;
            }
            k52 k52Var3 = presenter.f115845d;
            textView.setText(k52Var3 != null ? k52Var3.getString(1) : null);
            RelativeLayout relativeLayout = callback.f115856f;
            if (relativeLayout == null) {
                o.o("header");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = relativeLayout.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null && !t.b(mMActivity)) {
                marginLayoutParams2.topMargin += nk.h(mMActivity);
            }
            WeImageView weImageView = callback.f115857g;
            if (weImageView == null) {
                o.o("cancelBtn");
                throw null;
            }
            weImageView.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveSubTagConstract$ViewCallback$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(view);
                    Object[] array = arrayList2.toArray();
                    arrayList2.clear();
                    ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                    FinderLiveSubTagConstract.ViewCallback viewCallback = callback;
                    viewCallback.f115854d.setResult(0);
                    viewCallback.f115854d.finish();
                    ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback$initView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                }
            });
            callback.a();
            if (presenter.f115847f) {
                TextView textView2 = callback.f115859i;
                if (textView2 == null) {
                    o.o("actionBtn");
                    throw null;
                }
                textView2.setText(mMActivity.getContext().getResources().getString(R.string.f6o));
            } else {
                TextView textView3 = callback.f115859i;
                if (textView3 == null) {
                    o.o("actionBtn");
                    throw null;
                }
                textView3.setText(mMActivity.getContext().getResources().getString(R.string.v5));
            }
            TextView textView4 = callback.f115859i;
            if (textView4 != null) {
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.mm.plugin.finder.presenter.contract.FinderLiveSubTagConstract$ViewCallback$initView$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        k52 k52Var4;
                        k52 k52Var5;
                        k52 k52Var6;
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(view);
                        Object[] array = arrayList2.toArray();
                        arrayList2.clear();
                        ie0.a.b("com/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
                        StringBuilder sb7 = new StringBuilder("select live tag finish. lastTag:[");
                        FinderLiveSubTagConstract.ViewCallback viewCallback = callback;
                        e eVar2 = viewCallback.f115855e.f115849h;
                        if (eVar2 == null) {
                            o.o("liveData");
                            throw null;
                        }
                        i2 i2Var2 = ((z0) eVar2.a(z0.class)).f444366m;
                        sb7.append((i2Var2 == null || (k52Var6 = (k52) ((g3) i2Var2).getValue()) == null) ? null : k52Var6.getString(1));
                        sb7.append('-');
                        FinderLiveSubTagConstract.Presenter presenter2 = viewCallback.f115855e;
                        e eVar3 = presenter2.f115849h;
                        if (eVar3 == null) {
                            o.o("liveData");
                            throw null;
                        }
                        k52 k52Var7 = (k52) ((g3) ((z0) eVar3.a(z0.class)).f444366m).getValue();
                        sb7.append((k52Var7 == null || (k52Var5 = (k52) k52Var7.getCustom(3)) == null) ? null : k52Var5.getString(1));
                        sb7.append("] selectedTag:[");
                        k52 k52Var8 = presenter2.f115850i;
                        sb7.append(k52Var8 != null ? k52Var8.getString(1) : null);
                        sb7.append('-');
                        k52 k52Var9 = presenter2.f115850i;
                        sb7.append((k52Var9 == null || (k52Var4 = (k52) k52Var9.getCustom(3)) == null) ? null : k52Var4.getString(1));
                        sb7.append(']');
                        m2.j("FinderLiveSubTagConstract.ViewCallback", sb7.toString(), null);
                        e eVar4 = presenter2.f115849h;
                        if (eVar4 == null) {
                            o.o("liveData");
                            throw null;
                        }
                        ((g3) ((z0) eVar4.a(z0.class)).f444366m).i(presenter2.f115850i);
                        MMActivity mMActivity2 = viewCallback.f115854d;
                        mMActivity2.setResult(-1);
                        mMActivity2.finish();
                        ie0.a.h(this, "com/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback$initView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    }
                });
            } else {
                o.o("actionBtn");
                throw null;
            }
        }

        @Override // gj2.a
        public void onDetach() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback;", "Lgj2/c;", "Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$Presenter;", "Companion", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
    public static final class ViewCallback implements c {

        /* renamed from: d */
        public final MMActivity f115854d;

        /* renamed from: e */
        public final Presenter f115855e;

        /* renamed from: f */
        public RelativeLayout f115856f;

        /* renamed from: g */
        public WeImageView f115857g;

        /* renamed from: h */
        public TextView f115858h;

        /* renamed from: i */
        public TextView f115859i;

        /* renamed from: m */
        public RecyclerView f115860m;

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/FinderLiveSubTagConstract$ViewCallback$Companion;", "", "()V", "TAG", "", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
            this.f115854d = activity;
            this.f115855e = presenter;
        }

        public final void a() {
            TextView textView = this.f115859i;
            if (textView == null) {
                o.o("actionBtn");
                throw null;
            }
            k52 k52Var = this.f115855e.f115850i;
            boolean z16 = false;
            if (k52Var != null) {
                String string = k52Var.getString(1);
                if (!(string == null || string.length() == 0)) {
                    z16 = true;
                }
            }
            textView.setEnabled(z16);
        }

        @Override // gj2.c
        public MMFragmentActivity getActivity() {
            return this.f115854d;
        }
    }
}
