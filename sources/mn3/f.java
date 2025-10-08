package mn3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;
import com.tencent.mm.plugin.scanner.l1;

/* loaded from: classes10.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScannerHistoryUI f306008d;

    public f(ScannerHistoryUI scannerHistoryUI) {
        this.f306008d = scannerHistoryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        l1.da().fa().f25582d.i("ScanHistoryItem", "delete from ScanHistoryItem");
        int i17 = ScannerHistoryUI.f149402m;
        ScannerHistoryUI scannerHistoryUI = this.f306008d;
        scannerHistoryUI.K6();
        scannerHistoryUI.f149405g.f();
    }
}
