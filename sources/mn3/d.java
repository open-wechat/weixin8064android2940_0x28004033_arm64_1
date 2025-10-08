package mn3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;
import tw4.e1;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScannerHistoryUI f306005d;

    public d(ScannerHistoryUI scannerHistoryUI) {
        this.f306005d = scannerHistoryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ScannerHistoryUI.f149402m;
        ScannerHistoryUI scannerHistoryUI = this.f306005d;
        e1.J(scannerHistoryUI, true, scannerHistoryUI.getString(R.string.i9v), "", scannerHistoryUI.getString(R.string.x1), scannerHistoryUI.getString(R.string.sg), new f(scannerHistoryUI), new g(scannerHistoryUI));
        return true;
    }
}
