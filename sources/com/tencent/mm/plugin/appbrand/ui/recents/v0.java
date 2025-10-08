package com.tencent.mm.plugin.appbrand.ui.recents;

import android.graphics.ColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo;
import com.tencent.mm.plugin.appbrand.ui.td;
import com.tencent.mm.plugin.appbrand.ui.yd;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public final class v0 extends f2 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f84933a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AppBrandLauncherRecentsList f84934b;

    public v0(AppBrandLauncherRecentsList appBrandLauncherRecentsList, b0 b0Var) {
        this.f84934b = appBrandLauncherRecentsList;
    }

    @Override // com.tencent.mm.plugin.appbrand.ui.recents.f2
    public void a(h3 h3Var, Object obj) {
        c1 c1Var = (c1) h3Var;
        AppBrandRecentTaskInfo appBrandRecentTaskInfo = (AppBrandRecentTaskInfo) obj;
        c1Var.f84818f.setVisibility(8);
        View view = c1Var.f84816d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentProvider", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem;Lcom/tencent/mm/plugin/appbrand/appusage/AppBrandRecentTaskInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentProvider", "onBindViewHolder", "(Lcom/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem;Lcom/tencent/mm/plugin/appbrand/appusage/AppBrandRecentTaskInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c1Var.f84817e.setText(x8.K0(appBrandRecentTaskInfo.f71949x) ? appBrandRecentTaskInfo.f71948w.replaceFirst("@app", "") : appBrandRecentTaskInfo.f71949x);
        d(c1Var, appBrandRecentTaskInfo.A, appBrandRecentTaskInfo.f71963p, appBrandRecentTaskInfo.f71965r ? appBrandRecentTaskInfo.f71966s : "");
        b(c1Var, appBrandRecentTaskInfo.f71950y);
        String strA = com.tencent.mm.plugin.appbrand.appcache.p.a(appBrandRecentTaskInfo.A);
        boolean zK0 = x8.K0(strA);
        TextView textView = c1Var.f84819g;
        if (zK0) {
            textView.setVisibility(8);
        } else {
            textView.setText(strA);
            textView.setVisibility(0);
        }
        c(c1Var);
        boolean zC = ud.r.c(appBrandRecentTaskInfo.D, 6);
        ImageView imageView = c1Var.f84823n;
        if (zC) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.relievedbuy, 0) == 1) {
                imageView.setVisibility(0);
                yd.a(imageView);
                return;
            }
        }
        if (!ud.r.a(appBrandRecentTaskInfo.F, 6)) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            td.a(imageView);
        }
    }

    public final void b(c1 c1Var, String str) {
        boolean z16 = this.f84934b.L;
        ((HashMap) this.f84933a).put(str, wt0.d0.f417016a.b(c1Var.f84821i, str, wt0.a.h(), wt0.q0.f417042d));
    }

    public final void c(c1 c1Var) {
        AppBrandLauncherRecentsList appBrandLauncherRecentsList = this.f84934b;
        if (appBrandLauncherRecentsList.f84784w.t0(c1Var.itemView) == appBrandLauncherRecentsList.f84787y.getItemCount() - 1) {
            View view = c1Var.f84816d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentProvider", "applyCommonInconsistent", "(Lcom/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentProvider", "applyCommonInconsistent", "(Lcom/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = c1Var.f84816d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentProvider", "applyCommonInconsistent", "(Lcom/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentProvider", "applyCommonInconsistent", "(Lcom/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsList$RecentsItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z16 = appBrandLauncherRecentsList.f84774n;
        TextView textView = c1Var.f84820h;
        if (!z16) {
            textView.setVisibility(8);
        } else {
            textView.setText(String.valueOf(appBrandLauncherRecentsList.f84784w.t0(c1Var.itemView)));
            textView.setVisibility(0);
        }
    }

    public final void d(c1 c1Var, int i16, long j16, String str) {
        c1Var.f84818f.setVisibility(8);
        WeImageView weImageView = c1Var.f84824o;
        weImageView.setVisibility(8);
        c1Var.f84821i.setColorFilter((ColorFilter) null);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        TextView textView = c1Var.f84818f;
        textView.setVisibility(0);
        weImageView.setVisibility(0);
        weImageView.setImageResource(R.raw.app_brand_third_party_running_flag);
        weImageView.setIconColor(this.f84934b.getResources().getColor(R.color.f35705jj));
        textView.setText(str);
    }
}
