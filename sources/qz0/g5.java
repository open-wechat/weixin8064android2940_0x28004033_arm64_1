package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.StartUnbindQQ;

/* loaded from: classes7.dex */
public class g5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StartUnbindQQ f341033d;

    public g5(StartUnbindQQ startUnbindQQ) {
        this.f341033d = startUnbindQQ;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f341033d.finish();
        return true;
    }
}
