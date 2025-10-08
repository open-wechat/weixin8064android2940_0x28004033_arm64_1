package cl3;

import com.tencent.mm.plugin.repairer.ui.BaseRepairerPrefUI;
import com.tencent.mm.plugin.repairer.ui.RepairerMainUI;

/* loaded from: classes.dex */
public final class d implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseRepairerPrefUI f24788a;

    public d(BaseRepairerPrefUI baseRepairerPrefUI) {
        this.f24788a = baseRepairerPrefUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            v55.c1 c1Var = v55.c1.f378898a;
            v55.c1.f378899b.clear();
            com.tencent.mm.sdk.platformtools.r4 r4Var = v55.c1.f378900c;
            if (r4Var != null) {
                r4Var.e();
            }
            com.tencent.mm.sdk.platformtools.r4 r4Var2 = v55.c1.f378900c;
            if (r4Var2 != null) {
                r4Var2.d();
            }
            RepairerMainUI repairerMainUI = this.f24788a;
            repairerMainUI.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            repairerMainUI.finish();
        }
    }
}
