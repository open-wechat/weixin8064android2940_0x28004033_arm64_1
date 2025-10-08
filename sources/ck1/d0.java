package ck1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListUI;

/* loaded from: classes7.dex */
public class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnterpriseBizContactListUI f24447d;

    public d0(EnterpriseBizContactListUI enterpriseBizContactListUI) {
        this.f24447d = enterpriseBizContactListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EnterpriseBizContactListUI enterpriseBizContactListUI = this.f24447d;
        enterpriseBizContactListUI.hideVKB();
        enterpriseBizContactListUI.finish();
        return true;
    }
}
