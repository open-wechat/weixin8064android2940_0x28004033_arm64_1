package ck1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.BizSearchDetailPageUI;

/* loaded from: classes9.dex */
public class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizSearchDetailPageUI f24476d;

    public h(BizSearchDetailPageUI bizSearchDetailPageUI) {
        this.f24476d = bizSearchDetailPageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f24476d.finish();
        return true;
    }
}
