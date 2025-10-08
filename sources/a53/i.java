package a53;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.ui.widget.dialog.y0;
import w80.g2;

/* loaded from: classes3.dex */
public final class i implements y0 {

    /* renamed from: d */
    public final /* synthetic */ k f1239d;

    public i(k kVar) {
        this.f1239d = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.y0
    public final void onDismiss() {
        k kVar = this.f1239d;
        kVar.f1241d = null;
        g2 g2Var = kVar.f1242e;
        if (g2Var != null) {
            ((ScanCodeSheetItemLogic) g2Var).n();
        }
        z43.a aVar = (z43.a) kVar.J3(z43.a.class);
        if (aVar != null) {
            aVar.cancel();
        }
    }
}
