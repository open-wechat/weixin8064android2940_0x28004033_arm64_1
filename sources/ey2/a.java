package ey2;

import android.view.MenuItem;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI;

/* loaded from: classes4.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayBaseUI f224513d;

    public a(HoneyPayBaseUI honeyPayBaseUI) {
        this.f224513d = honeyPayBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        HoneyPayBaseUI honeyPayBaseUI = this.f224513d;
        honeyPayBaseUI.hideVKB();
        honeyPayBaseUI.hideTenpayKB();
        honeyPayBaseUI.finish();
        return false;
    }
}
