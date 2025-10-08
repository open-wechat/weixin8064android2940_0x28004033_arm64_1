package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindLinkedInUI;

/* loaded from: classes9.dex */
public class d0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindLinkedInUI f340988d;

    public d0(BindLinkedInUI bindLinkedInUI) {
        this.f340988d = bindLinkedInUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = BindLinkedInUI.F;
        this.f340988d.L6();
        return true;
    }
}
