package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class r extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandCommonUsedTaskView f86765d;

    public r(AppBrandCommonUsedTaskView appBrandCommonUsedTaskView) {
        this.f86765d = appBrandCommonUsedTaskView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f86765d.f86609g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        t tVar = (t) h3Var;
        AppBrandCommonUsedTaskView appBrandCommonUsedTaskView = this.f86765d;
        ArrayList arrayList = appBrandCommonUsedTaskView.f86609g;
        w0 w0Var = i16 >= arrayList.size() ? null : (w0) arrayList.get(i16);
        if (w0Var == null) {
            return;
        }
        tVar.f86774d = w0Var;
        e1 taskViewListener = appBrandCommonUsedTaskView.getTaskViewListener();
        d1 appBrandTaskReport = appBrandCommonUsedTaskView.getAppBrandTaskReport();
        int iF = (int) (is4.a.f(r5, R.dimen.f36905an4) * td1.k.a(tVar.itemView.getContext()));
        ViewGroup.LayoutParams layoutParams = tVar.itemView.getLayoutParams();
        Context context = tVar.itemView.getContext();
        layoutParams.width = (((td1.j.b(context) - (is4.a.h(context, R.dimen.f36506cn) * 2)) - (is4.a.h(context, R.dimen.f36518cz) * 2)) - (is4.a.h(context, R.dimen.f36550dv) * 3)) / 4;
        RelativeLayout relativeLayout = tVar.f86775e;
        relativeLayout.getLayoutParams().width = iF;
        relativeLayout.getLayoutParams().height = iF;
        ImageView imageView = tVar.f86776f;
        imageView.getLayoutParams().width = -1;
        imageView.getLayoutParams().height = -1;
        imageView.setColorFilter((ColorFilter) null);
        View view = tVar.itemView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCommonUsedTaskView$AppBrandCommonUsedItemViewHolder", "onBind", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskViewListener;Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskReport;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandCommonUsedTaskView$AppBrandCommonUsedItemViewHolder", "onBind", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskViewListener;Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskReport;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = tVar.f86777g;
        textView.setVisibility(0);
        LocalUsageInfo localUsageInfo = tVar.f86774d.f86803a;
        TextView textView2 = tVar.f86778h;
        if (localUsageInfo == null) {
            wt0.d0.f417016a.b(imageView, "", wt0.a.h(), AppBrandCommonUsedTaskView.f86608u);
            textView2.setVisibility(8);
            textView.setText("");
            m2.e("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "item info is null!", null);
            return;
        }
        if (!x8.K0(localUsageInfo.f71960m)) {
            textView.setText(tVar.f86774d.f86803a.f71960m);
            textView.setVisibility(0);
        } else if (!x8.K0(tVar.f86774d.f86803a.f71958h)) {
            textView.setText(tVar.f86774d.f86803a.f71958h);
            textView.setVisibility(0);
        } else if (x8.K0(tVar.f86774d.f86803a.f71954d)) {
            textView.setVisibility(0);
            textView.setText("");
        } else {
            LocalUsageInfo localUsageInfo2 = tVar.f86774d.f86803a;
            m2.s("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "[onBindCustomViewHolder] nickname is null! username:%s appId:%s", localUsageInfo2.f71954d, localUsageInfo2.f71955e);
            textView.setVisibility(0);
            textView.setText(tVar.f86774d.f86803a.f71954d);
        }
        LocalUsageInfo localUsageInfo3 = tVar.f86774d.f86803a;
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "[onBindViewHolder] name=%s iconUrl=%s", localUsageInfo3.f71958h, localUsageInfo3.f71961n);
        if (x8.K0(tVar.f86774d.f86803a.f71961n)) {
            imageView.setImageDrawable(wt0.a.h());
        } else {
            wt0.d0.f417016a.b(imageView, tVar.f86774d.f86803a.f71961n, wt0.a.h(), AppBrandCommonUsedTaskView.f86608u);
        }
        yr.k kVar = (yr.k) bv4.n0.c(yr.k.class);
        textView2.setVisibility(8);
        ImageView imageView2 = tVar.f86779i;
        imageView2.setVisibility(8);
        if (x8.K0(tVar.f86774d.f86803a.f71967t)) {
            int i17 = tVar.f86774d.f86803a.f71956f;
            ((com.tencent.mm.feature.appbrand.support.e0) kVar).getClass();
            if (!x8.K0(com.tencent.mm.plugin.appbrand.appcache.p.a(i17))) {
                textView2.setVisibility(0);
                textView2.setText(com.tencent.mm.plugin.appbrand.appcache.p.a(tVar.f86774d.f86803a.f71956f));
            } else if (tVar.f86774d.f86803a.f71965r) {
                imageView2.setVisibility(0);
                ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
                if (oj.C()) {
                    shapeDrawable.getPaint().setColor(-14935012);
                } else {
                    shapeDrawable.getPaint().setColor(-15263959);
                }
                imageView2.setBackground(shapeDrawable);
                imageView2.setImageResource(R.raw.app_brand_destop_view_third_party_running_flag);
            }
        } else {
            textView2.setVisibility(0);
            textView2.setText(tVar.f86774d.f86803a.f71967t);
        }
        View view2 = tVar.itemView;
        view2.setTag(R.id.cvq, new o55.r(view2.getContext(), tVar.itemView));
        tVar.itemView.setOnClickListener(new s(tVar, taskViewListener, appBrandTaskReport, i16));
        tVar.itemView.setHapticFeedbackEnabled(false);
        View view3 = tVar.itemView;
        Object[] objArr = new Object[2];
        objArr[0] = textView.getText().toString();
        objArr[1] = textView2.getVisibility() == 0 ? textView2.getText().toString() : "";
        view3.setContentDescription(String.format("%s,%s", objArr));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new t(ad.b(this.f86765d.getContext()).inflate(R.layout.f44197dy2, viewGroup, false));
    }
}
