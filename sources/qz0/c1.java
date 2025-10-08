package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindMContactIntroUI;

/* loaded from: classes7.dex */
public class c1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactIntroUI f340983d;

    public c1(BindMContactIntroUI bindMContactIntroUI) {
        this.f340983d = bindMContactIntroUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f340983d.R6();
        return true;
    }
}
