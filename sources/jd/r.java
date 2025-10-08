package jd;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.AppBrandPageFullScreenView;
import com.tencent.mm.plugin.appbrand.page.ab;

/* loaded from: classes8.dex */
public class r implements ab {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f279301a;

    public r(o oVar) {
        this.f279301a = oVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ab
    public void a(AppBrandPageFullScreenView appBrandPageFullScreenView) {
        if (appBrandPageFullScreenView == null || appBrandPageFullScreenView.getParent() != null) {
            return;
        }
        this.f279301a.f279265f.addView(appBrandPageFullScreenView, new ViewGroup.LayoutParams(-1, -1));
    }
}
