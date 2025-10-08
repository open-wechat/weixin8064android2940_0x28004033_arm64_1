package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import wq4.m74;

/* loaded from: classes10.dex */
public class v implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ay2.d f224597a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCheckPwdUI f224598b;

    public v(HoneyPayCheckPwdUI honeyPayCheckPwdUI, ay2.d dVar) {
        this.f224598b = honeyPayCheckPwdUI;
        this.f224597a = dVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m74 m74Var = this.f224597a.f10315r.f413996g;
        HoneyPayCheckPwdUI honeyPayCheckPwdUI = this.f224598b;
        if (m74Var != null) {
            tw4.e1.B(honeyPayCheckPwdUI, m74Var.f404739d, "", m74Var.f404741f, m74Var.f404740e, false, new u(this), null);
            honeyPayCheckPwdUI.hideProgress();
        } else {
            EditHintPasswdView editHintPasswdView = honeyPayCheckPwdUI.f133838g;
            if (editHintPasswdView != null) {
                editHintPasswdView.a();
            }
            honeyPayCheckPwdUI.hideProgress();
        }
    }
}
