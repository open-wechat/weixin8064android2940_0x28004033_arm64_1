package be3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.palm.ui.PalmPrintMainUI;

/* loaded from: classes13.dex */
public final class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14770d;

    public o(y yVar) {
        this.f14770d = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar;
        AppCompatActivity activity = this.f14770d.getActivity();
        PalmPrintMainUI palmPrintMainUI = activity instanceof PalmPrintMainUI ? (PalmPrintMainUI) activity : null;
        if (palmPrintMainUI == null || (fVar = palmPrintMainUI.f144079r) == null) {
            return;
        }
        fVar.x("palmFound");
    }
}
