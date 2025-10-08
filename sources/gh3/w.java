package gh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.readerapp.ui.ReaderAppUI;

/* loaded from: classes7.dex */
public class w implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ReaderAppUI f247200d;

    public w(ReaderAppUI readerAppUI) {
        this.f247200d = readerAppUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f247200d.finish();
        return true;
    }
}
