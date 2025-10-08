package ck1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;

/* loaded from: classes4.dex */
public class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceIndexUI f24550d;

    public t(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24550d = brandServiceIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f24550d.finish();
        return true;
    }
}
