package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindQQUI;

/* loaded from: classes4.dex */
public class b3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindQQUI f340977d;

    public b3(BindQQUI bindQQUI) {
        this.f340977d = bindQQUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BindQQUI bindQQUI = this.f340977d;
        bindQQUI.hideVKB();
        bindQQUI.finish();
        return true;
    }
}
