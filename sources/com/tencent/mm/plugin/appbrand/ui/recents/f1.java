package com.tencent.mm.plugin.appbrand.ui.recents;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f84846a;

    /* renamed from: b, reason: collision with root package name */
    public ThreeDotsLoadingView f84847b;

    /* renamed from: c, reason: collision with root package name */
    public final View f84848c;

    /* renamed from: d, reason: collision with root package name */
    public View f84849d;

    public f1(Context context, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44178gg, viewGroup, false);
        this.f84846a = viewInflate;
        this.f84847b = (ThreeDotsLoadingView) viewInflate.findViewById(R.id.imn);
        this.f84848c = viewInflate.findViewById(R.id.gc9);
        this.f84849d = viewInflate.findViewById(R.id.dgm);
    }

    public void a(boolean z16) {
        if (z16) {
            ThreeDotsLoadingView threeDotsLoadingView = this.f84847b;
            if (threeDotsLoadingView != null) {
                threeDotsLoadingView.setVisibility(0);
                this.f84847b.e();
            }
            View view = this.f84849d;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListFooter", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListFooter", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            return;
        }
        ThreeDotsLoadingView threeDotsLoadingView2 = this.f84847b;
        if (threeDotsLoadingView2 != null) {
            threeDotsLoadingView2.f();
            this.f84847b.setVisibility(8);
        }
        View view2 = this.f84849d;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListFooter", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/appbrand/ui/recents/AppBrandLauncherRecentsListFooter", "setLoading", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
