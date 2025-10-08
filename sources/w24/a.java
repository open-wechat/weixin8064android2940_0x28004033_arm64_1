package w24;

import android.view.MenuItem;
import com.tencent.mm.plugin.subapp.ui.openapi.AddAppUI;

/* loaded from: classes9.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AddAppUI f388641d;

    public a(AddAppUI addAppUI) {
        this.f388641d = addAppUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f388641d.finish();
        return true;
    }
}
