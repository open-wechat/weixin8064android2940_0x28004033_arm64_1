package mn3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.e1;

/* loaded from: classes10.dex */
public class c implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScannerHistoryUI f306004d;

    public c(ScannerHistoryUI scannerHistoryUI) {
        this.f306004d = scannerHistoryUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 == 0) {
            m2.j("MicroMsg.ScannerHistoryUI", "onItemLongClick pos is 0", null);
            return true;
        }
        if (i16 > 0) {
            i16--;
        }
        ScannerHistoryUI scannerHistoryUI = this.f306004d;
        if (i16 >= scannerHistoryUI.f149405g.getCount()) {
            return true;
        }
        e1.g(scannerHistoryUI, scannerHistoryUI.getResources().getString(R.string.aud), null, scannerHistoryUI.getResources().getString(R.string.t0), new e(scannerHistoryUI, i16));
        return true;
    }
}
