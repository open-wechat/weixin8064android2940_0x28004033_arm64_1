package nc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.autofill.AppBrandIDCardUI;

/* loaded from: classes8.dex */
public class e0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandIDCardUI f309819d;

    public e0(AppBrandIDCardUI appBrandIDCardUI) {
        this.f309819d = appBrandIDCardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = AppBrandIDCardUI.D;
        this.f309819d.L6();
        return true;
    }
}
