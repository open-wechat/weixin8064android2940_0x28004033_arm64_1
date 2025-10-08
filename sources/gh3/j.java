package gh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppSubscribeUI;

/* loaded from: classes4.dex */
public class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ReaderAppSubscribeUI f247175d;

    public j(ReaderAppSubscribeUI readerAppSubscribeUI) {
        this.f247175d = readerAppSubscribeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ReaderAppSubscribeUI readerAppSubscribeUI = this.f247175d;
        readerAppSubscribeUI.K6(readerAppSubscribeUI.f145838f.f247181f);
        return true;
    }
}
