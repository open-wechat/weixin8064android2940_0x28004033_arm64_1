package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes7.dex */
public class d1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f340989d;

    public d1(BindMContactIntroUI bindMContactIntroUI) {
        this.f340989d = bindMContactIntroUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f340989d.R6();
        return true;
    }
}
