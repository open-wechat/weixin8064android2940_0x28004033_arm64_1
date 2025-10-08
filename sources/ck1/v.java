package ck1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.BrandServiceIndexUI;

/* loaded from: classes4.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceIndexUI f24564d;

    public v(BrandServiceIndexUI brandServiceIndexUI) {
        this.f24564d = brandServiceIndexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = BrandServiceIndexUI.f88558p;
        BrandServiceIndexUI brandServiceIndexUI = this.f24564d;
        brandServiceIndexUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) brandServiceIndexUI, 1, false);
        i1Var.f198461i = new w(brandServiceIndexUI);
        i1Var.f198469q = new x(brandServiceIndexUI);
        i1Var.u();
        return true;
    }
}
