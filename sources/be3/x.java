package be3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.palm.ui.PalmPrintMainUI;

/* loaded from: classes13.dex */
public final class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ y f14803d;

    public x(y yVar) {
        this.f14803d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar;
        y yVar = this.f14803d;
        AppCompatActivity activity = yVar.getActivity();
        PalmPrintMainUI palmPrintMainUI = activity instanceof PalmPrintMainUI ? (PalmPrintMainUI) activity : null;
        if (palmPrintMainUI != null && (fVar = palmPrintMainUI.f144079r) != null) {
            fVar.x("pageExit");
        }
        yVar.onPause();
    }
}
