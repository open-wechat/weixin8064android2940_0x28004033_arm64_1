package mn3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;

/* loaded from: classes10.dex */
public class g implements DialogInterface.OnClickListener {
    public g(ScannerHistoryUI scannerHistoryUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
