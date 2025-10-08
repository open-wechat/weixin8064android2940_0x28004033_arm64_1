package w24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.openapi.ServiceAppUI;

/* loaded from: classes7.dex */
public class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ServiceAppUI f388657d;

    public m(ServiceAppUI serviceAppUI) {
        this.f388657d = serviceAppUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f388657d.finish();
        return true;
    }
}
