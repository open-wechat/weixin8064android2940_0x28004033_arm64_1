package com.tencent.mm.plugin.appbrand.ui.collection;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.appusage.o3;
import com.tencent.mm.plugin.appbrand.appusage.w2;
import com.tencent.mm.plugin.appbrand.appusage.x5;
import com.tencent.mm.plugin.appbrand.appusage.y5;
import com.tencent.mm.plugin.appbrand.report.s0;
import com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.xa;
import ht4.o0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import oc1.a;
import oc1.b;
import oc1.b0;
import oc1.c0;
import oc1.d;
import oc1.d0;
import oc1.f;
import oc1.i;
import oc1.j;
import oc1.k;
import oc1.n;
import oc1.o;
import oh5.g;
import oh5.h;
import ph5.p0;
import vs4.c;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionDisplayVerticalList;", "Lcom/tencent/mm/plugin/appbrand/ui/AppBrandLauncherUI$Fragment;", "Loc1/d0;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class AppBrandCollectionDisplayVerticalList extends AppBrandLauncherUI.Fragment implements d0 {

    /* renamed from: t */
    public static final /* synthetic */ int f84404t = 0;

    /* renamed from: h */
    public RecyclerView f84405h;

    /* renamed from: i */
    public b0 f84406i;

    /* renamed from: m */
    public boolean f84407m;

    /* renamed from: n */
    public q3 f84408n;

    /* renamed from: o */
    public boolean f84409o;

    /* renamed from: p */
    public final g f84410p = h.a(new j(this));

    /* renamed from: q */
    public final g f84411q = h.a(new k(this));

    /* renamed from: r */
    public final o0 f84412r = new a(this);

    /* renamed from: s */
    public final o0 f84413s = new b(this);

    public static final void U(AppBrandCollectionDisplayVerticalList appBrandCollectionDisplayVerticalList) {
        ArrayList arrayList;
        b0 b0Var = appBrandCollectionDisplayVerticalList.f84406i;
        if (b0Var == null) {
            return;
        }
        synchronized (b0Var.f317785d) {
            arrayList = new ArrayList(b0Var.f317785d.size());
            arrayList.addAll(b0Var.f317785d);
        }
        List listV = appBrandCollectionDisplayVerticalList.V();
        ArrayList arrayList2 = (ArrayList) listV;
        if (arrayList2.isEmpty()) {
            appBrandCollectionDisplayVerticalList.S(new n(appBrandCollectionDisplayVerticalList));
            return;
        }
        try {
            appBrandCollectionDisplayVerticalList.S(new o(appBrandCollectionDisplayVerticalList, listV, h0.a(new o3(arrayList, listV), true)));
        } catch (NullPointerException e16) {
            m2.n("MicroMsg.AppBrandCollectionDisplayVerticalList", e16, "calculateDiff, oldList.size=" + arrayList.size() + ", newList.size=" + arrayList2.size(), new Object[0]);
            if (c.a()) {
                throw e16;
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public void O() {
        RecyclerView recyclerView = this.f84405h;
        if (recyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionDisplayVerticalList", "onTitleDoubleTap", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/appbrand/ui/collection/AppBrandCollectionDisplayVerticalList", "onTitleDoubleTap", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
    }

    public final List V() {
        List listNg = ((y5) n0.c(y5.class)).Ng(Integer.MAX_VALUE, x5.DESC);
        if (listNg == null) {
            listNg = p0.f327427d;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listNg) {
            if (((LocalUsageInfo) obj) != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void W(boolean z16, di5.a aVar) {
        i iVar = new i(this, z16, aVar);
        q3 q3Var = this.f84408n;
        kotlin.jvm.internal.o.d(q3Var);
        if (kotlin.jvm.internal.o.b(q3Var.getSerialTag(), ee5.b.e())) {
            iVar.run();
            return;
        }
        q3 q3Var2 = this.f84408n;
        kotlin.jvm.internal.o.d(q3Var2);
        q3Var2.postToWorker(iVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.AppBrandLauncherUI.Fragment
    public void initView() {
        FragmentActivity activity = getActivity();
        kotlin.jvm.internal.o.d(activity);
        RecyclerView recyclerView = new RecyclerView(activity, null);
        final FragmentActivity activity2 = getActivity();
        recyclerView.setLayoutManager(new LinearLayoutManager(activity2) { // from class: com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList$initView$1$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }
        });
        b0 b0Var = new b0(new ArrayList(), this);
        this.f84406i = b0Var;
        recyclerView.setAdapter(b0Var);
        recyclerView.setBackgroundColor(recyclerView.getContext().getResources().getColor(R.color.jf));
        recyclerView.N(new c0());
        recyclerView.setItemAnimator(null);
        this.f84405h = recyclerView;
        View view = this.f84146g;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.FrameLayout");
        RecyclerView recyclerView2 = this.f84405h;
        kotlin.jvm.internal.o.d(recyclerView2);
        ((FrameLayout) view).addView(recyclerView2, new FrameLayout.LayoutParams(-1, -2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        FragmentActivity activity = getActivity();
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        if (mMActivity != null) {
            mMActivity.addTextOptionMenu(0, getString(R.string.r4), new oc1.c(this), new d(this), xa.BLACK);
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ((w2) h9.Ma(w2.class)).remove(this.f84412r);
        h9.Pa().remove(this.f84413s);
        q3 q3Var = this.f84408n;
        if (q3Var != null) {
            q3Var.quit();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.f84407m) {
            W(true, oc1.g.f317793d);
            this.f84407m = false;
        }
        if (this.f84409o) {
            s0.h(2, "");
            this.f84409o = false;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onViewCreated(view, bundle);
        this.f84408n = new q3("AppBrandLauncherCollectionList");
        W(false, new f(this));
    }
}
