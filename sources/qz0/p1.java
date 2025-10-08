package qz0;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactUI;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class p1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMContactUI f341102d;

    public p1(BindMContactUI bindMContactUI) {
        this.f341102d = bindMContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        StringBuilder sb6 = new StringBuilder();
        BindMContactUI bindMContactUI = this.f341102d;
        sb6.append(bindMContactUI.f68760m.getText().toString().trim());
        sb6.append(x8.T1(bindMContactUI.f68756f.getText().toString()));
        String string = sb6.toString();
        bindMContactUI.f68761n = string;
        if (!(string.length() > 0) || x8.T1(bindMContactUI.f68756f.getText().toString()).length() <= 0) {
            tw4.e1.i(bindMContactUI, R.string.agr, R.string.f46545yv);
            return true;
        }
        bindMContactUI.Q6(bindMContactUI.f68761n);
        return true;
    }
}
