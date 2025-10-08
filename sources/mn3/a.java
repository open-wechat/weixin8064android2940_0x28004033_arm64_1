package mn3;

import android.view.MenuItem;
import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;

/* loaded from: classes10.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScannerHistoryUI f306002d;

    public a(ScannerHistoryUI scannerHistoryUI) {
        this.f306002d = scannerHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f306002d.finish();
        return true;
    }
}
