package qz0;

import android.view.MenuItem;
import com.tencent.mm.plugin.account.bind.ui.BindGoogleContactIntroUI;

/* loaded from: classes3.dex */
public class f implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindGoogleContactIntroUI f341000d;

    public f(BindGoogleContactIntroUI bindGoogleContactIntroUI) {
        this.f341000d = bindGoogleContactIntroUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f341000d.finish();
        return true;
    }
}
