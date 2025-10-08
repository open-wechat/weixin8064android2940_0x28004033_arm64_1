package mn3;

import com.tencent.mm.plugin.scanner.history.ui.ScannerHistoryUI;
import com.tencent.mm.plugin.scanner.l1;
import tw4.c1;

/* loaded from: classes10.dex */
public class e implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f306006a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ScannerHistoryUI f306007b;

    public e(ScannerHistoryUI scannerHistoryUI, int i16) {
        this.f306007b = scannerHistoryUI;
        this.f306006a = i16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        if (i16 != 0) {
            return;
        }
        ScannerHistoryUI scannerHistoryUI = this.f306007b;
        ln3.a aVar = (ln3.a) scannerHistoryUI.f149405g.getItem(this.f306006a);
        if (aVar != null) {
            l1.da().fa().delete(aVar, new String[0]);
            scannerHistoryUI.K6();
            scannerHistoryUI.f149405g.f();
        }
    }
}
