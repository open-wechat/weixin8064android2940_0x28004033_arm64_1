package oc1;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.plugin.appbrand.ui.collection.AppBrandCollectionDisplayVerticalList;
import com.tencent.mm.ui.tools.m5;
import java.util.ArrayList;
import java.util.regex.Pattern;
import wk5.i0;
import wt0.q0;

/* loaded from: classes8.dex */
public class h0 extends h3 implements View.OnClickListener, View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f317799d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f317800e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f317801f;

    /* renamed from: g, reason: collision with root package name */
    public final View f317802g;

    /* renamed from: h, reason: collision with root package name */
    public final d0 f317803h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f317804i;

    /* renamed from: m, reason: collision with root package name */
    public LocalUsageInfo f317805m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(View itemView, d0 d0Var) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f317803h = d0Var;
        this.f317804i = true;
        itemView.setOnClickListener(this);
        if (j()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (vs4.c.a()) {
                itemView.setOnLongClickListener(this);
            }
        }
        View viewFindViewById = itemView.findViewById(R.id.l5_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f317799d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.nx7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f317800e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.h5n);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f317801f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.d0v);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f317802g = viewFindViewById4;
    }

    public final void h(LocalUsageInfo dataItem) {
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        this.f317805m = dataItem;
        String strA = com.tencent.mm.plugin.appbrand.appcache.p.a(dataItem.f71956f);
        boolean z16 = strA == null || strA.length() == 0;
        TextView textView = this.f317800e;
        if (z16) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(strA);
        }
        i();
        wt0.b bVar = wt0.d0.f417016a;
        LocalUsageInfo localUsageInfo = this.f317805m;
        kotlin.jvm.internal.o.d(localUsageInfo);
        bVar.b(this.f317801f, localUsageInfo.f71961n, wt0.a.h(), q0.f417042d);
    }

    public final void i() {
        LocalUsageInfo localUsageInfo = this.f317805m;
        kotlin.jvm.internal.o.d(localUsageInfo);
        String strU = localUsageInfo.f71958h;
        if (strU == null || strU.length() == 0) {
            LocalUsageInfo localUsageInfo2 = this.f317805m;
            kotlin.jvm.internal.o.d(localUsageInfo2);
            String username = localUsageInfo2.f71954d;
            kotlin.jvm.internal.o.f(username, "username");
            String strQuote = Pattern.quote("@app");
            kotlin.jvm.internal.o.f(strQuote, "quote(...)");
            strU = i0.u(username, strQuote, "", false);
        }
        this.f317799d.setText(strU);
    }

    public boolean j() {
        return this.f317804i;
    }

    public final void k(View view, String str) {
        LocalUsageInfo localUsageInfo = this.f317805m;
        if (localUsageInfo != null) {
            com.tencent.mm.plugin.appbrand.launching.precondition.x xVar = com.tencent.mm.plugin.appbrand.launching.precondition.x.f80161a;
            kotlin.jvm.internal.o.d(view);
            Context context = view.getContext();
            String str2 = localUsageInfo.f71954d;
            String str3 = localUsageInfo.f71955e;
            int i16 = localUsageInfo.f71956f;
            AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
            appBrandStatObject.f82713f = 1103;
            ((com.tencent.mm.plugin.appbrand.launching.a) xVar).b(context, str2, str3, str, i16, 0, appBrandStatObject, null, null);
            d0 d0Var = this.f317803h;
            if (d0Var != null) {
                ((AppBrandCollectionDisplayVerticalList) d0Var).f84409o = true;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/collection/CollectionVerticalListViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k(view, null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/ui/collection/CollectionVerticalListViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/ui/collection/CollectionVerticalListViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (vs4.c.a()) {
            kotlin.jvm.internal.o.d(view);
            new m5(view.getContext()).a(view, new e0("?wechat_appbrand_test=1"), new f0(this, view, "?wechat_appbrand_test=1"), g0.f317794d);
            z16 = true;
        } else {
            z16 = false;
        }
        ie0.a.i(z16, this, "com/tencent/mm/plugin/appbrand/ui/collection/CollectionVerticalListViewHolder", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return z16;
    }
}
