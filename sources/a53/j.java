package a53;

import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import com.tencent.mm.ui.widget.dialog.x0;
import w80.g2;

/* loaded from: classes3.dex */
public final class j implements x0 {

    /* renamed from: a */
    public final /* synthetic */ k f1240a;

    public j(k kVar) {
        this.f1240a = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.x0
    public final void a() {
        k kVar = this.f1240a;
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
