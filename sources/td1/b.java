package td1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopContainerView;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragRecyclerView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandDesktopContainerView f363627d;

    public b(AppBrandDesktopContainerView appBrandDesktopContainerView) {
        this.f363627d = appBrandDesktopContainerView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandDesktopContainerView appBrandDesktopContainerView = this.f363627d;
        if (!((DragRecyclerView) appBrandDesktopContainerView.f85819f).W1) {
            appBrandDesktopContainerView.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopContainerView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
