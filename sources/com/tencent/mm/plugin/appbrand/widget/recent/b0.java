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
public class b0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ AppBrandRecentTaskView f86669d;

    public b0(AppBrandRecentTaskView appBrandRecentTaskView) {
        this.f86669d = appBrandRecentTaskView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f86669d.f86625g.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        d0 d0Var = (d0) h3Var;
        AppBrandRecentTaskView appBrandRecentTaskView = this.f86669d;
        ArrayList arrayList = appBrandRecentTaskView.f86625g;
        w0 w0Var = i16 >= arrayList.size() ? null : (w0) arrayList.get(i16);
        if (w0Var == null) {
            return;
        }
        d0Var.f86684d = w0Var;
        e1 taskViewListener = appBrandRecentTaskView.getTaskViewListener();
        d1 appBrandTaskReport = appBrandRecentTaskView.getAppBrandTaskReport();
        int iF = (int) (is4.a.f(r5, R.dimen.an4) * td1.k.a(d0Var.itemView.getContext()));
        ViewGroup.LayoutParams layoutParams = d0Var.itemView.getLayoutParams();
        Context context = d0Var.itemView.getContext();
        layoutParams.width = (((td1.j.b(context) - (is4.a.h(context, R.dimen.cn) * 2)) - (is4.a.h(context, R.dimen.cz) * 2)) - (is4.a.h(context, R.dimen.dv) * 3)) / 4;
        RelativeLayout relativeLayout = d0Var.f86685e;
        relativeLayout.getLayoutParams().width = iF;
        relativeLayout.getLayoutParams().height = iF;
        ImageView imageView = d0Var.f86686f;
        imageView.getLayoutParams().width = -1;
        imageView.getLayoutParams().height = -1;
        imageView.setColorFilter((ColorFilter) null);
        View view = d0Var.itemView;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandRecentTaskView$AppBrandRecentIconItemViewHolder", "onBind", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskViewListener;Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskReport;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/widget/recent/AppBrandRecentTaskView$AppBrandRecentIconItemViewHolder", "onBind", "(Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskViewListener;Lcom/tencent/mm/plugin/appbrand/widget/recent/AppBrandTaskView$IAppBrandTaskReport;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView = d0Var.f86687g;
        textView.setVisibility(0);
        LocalUsageInfo localUsageInfo = d0Var.f86684d.f86803a;
        TextView textView2 = d0Var.f86688h;
        if (localUsageInfo == null) {
            wt0.d0.f417016a.b(imageView, "", wt0.a.h(), AppBrandRecentTaskView.f86624o);
            textView2.setVisibility(8);
            textView.setText("");
            m2.e("MicroMsg.AppBrandTask.AppBrandRecentTaskView", "item info is null!", null);
            return;
        }
        if (!x8.K0(localUsageInfo.f71960m)) {
            textView.setText(d0Var.f86684d.f86803a.f71960m);
            textView.setVisibility(0);
        } else if (!x8.K0(d0Var.f86684d.f86803a.f71958h)) {
            textView.setText(d0Var.f86684d.f86803a.f71958h);
            textView.setVisibility(0);
        } else if (x8.K0(d0Var.f86684d.f86803a.f71954d)) {
            textView.setVisibility(0);
            textView.setText("");
        } else {
            LocalUsageInfo localUsageInfo2 = d0Var.f86684d.f86803a;
            m2.s("MicroMsg.AppBrandTask.AppBrandRecentTaskView", "[onBindCustomViewHolder] nickname is null! username:%s appId:%s", localUsageInfo2.f71954d, localUsageInfo2.f71955e);
            textView.setVisibility(0);
            textView.setText(d0Var.f86684d.f86803a.f71954d);
        }
        LocalUsageInfo localUsageInfo3 = d0Var.f86684d.f86803a;
        m2.j("MicroMsg.AppBrandTask.AppBrandRecentTaskView", "[onBindViewHolder] name=%s iconUrl=%s", localUsageInfo3.f71958h, localUsageInfo3.f71961n);
        if (x8.K0(d0Var.f86684d.f86803a.f71961n)) {
            imageView.setImageDrawable(wt0.a.h());
        } else {
            wt0.d0.f417016a.b(imageView, d0Var.f86684d.f86803a.f71961n, wt0.a.h(), AppBrandRecentTaskView.f86624o);
        }
        yr.k kVar = (yr.k) bv4.n0.c(yr.k.class);
        textView2.setVisibility(8);
        ImageView imageView2 = d0Var.f86689i;
        imageView2.setVisibility(8);
        if (x8.K0(d0Var.f86684d.f86803a.f71967t)) {
            int i17 = d0Var.f86684d.f86803a.f71956f;
            ((com.tencent.mm.feature.appbrand.support.e0) kVar).getClass();
            if (!x8.K0(com.tencent.mm.plugin.appbrand.appcache.p.a(i17))) {
                textView2.setVisibility(0);
                textView2.setText(com.tencent.mm.plugin.appbrand.appcache.p.a(d0Var.f86684d.f86803a.f71956f));
            } else if (d0Var.f86684d.f86803a.f71965r) {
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
            textView2.setText(d0Var.f86684d.f86803a.f71967t);
        }
        View view2 = d0Var.itemView;
        view2.setTag(R.id.cvq, new o55.r(view2.getContext(), d0Var.itemView));
        d0Var.itemView.setOnClickListener(new c0(d0Var, taskViewListener, appBrandTaskReport, i16));
        d0Var.itemView.setHapticFeedbackEnabled(false);
        View view3 = d0Var.itemView;
        Object[] objArr = new Object[2];
        objArr[0] = textView.getText().toString();
        objArr[1] = textView2.getVisibility() == 0 ? textView2.getText().toString() : "";
        view3.setContentDescription(String.format("%s,%s", objArr));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup viewGroup, int i16) {
        return new d0(ad.b(this.f86669d.getContext()).inflate(R.layout.dy2, viewGroup, false));
    }
}
