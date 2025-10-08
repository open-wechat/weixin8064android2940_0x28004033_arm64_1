package td1;

import androidx.recyclerview.widget.t0;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;

/* loaded from: classes9.dex */
public class p extends t0 {

    /* renamed from: b */
    public final /* synthetic */ AppBrandDesktopView f363667b;

    public p(AppBrandDesktopView appBrandDesktopView) {
        this.f363667b = appBrandDesktopView;
    }

    @Override // androidx.recyclerview.widget.t0
    public int c(int i16) {
        AppBrandDesktopView appBrandDesktopView = this.f363667b;
        int itemViewType = appBrandDesktopView.getAdapter().getItemViewType(i16);
        if (itemViewType == 3 || itemViewType == 4 || itemViewType == 6) {
            return appBrandDesktopView.X1;
        }
        return 1;
    }
}
