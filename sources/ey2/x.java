package ey2;

import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import wq4.m74;
import wq4.p96;
import wq4.x43;

/* loaded from: classes10.dex */
public class x implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ay2.d f224602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCheckPwdUI f224603b;

    public x(HoneyPayCheckPwdUI honeyPayCheckPwdUI, ay2.d dVar) {
        this.f224603b = honeyPayCheckPwdUI;
        this.f224602a = dVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        x43 x43Var = this.f224602a.f10315r;
        p96 p96Var = x43Var.f413995f;
        HoneyPayCheckPwdUI honeyPayCheckPwdUI = this.f224603b;
        honeyPayCheckPwdUI.f133847s = p96Var;
        m74 m74Var = x43Var.f413996g;
        if (m74Var == null) {
            HoneyPayCheckPwdUI.M6(honeyPayCheckPwdUI);
            return;
        }
        tw4.e1.B(honeyPayCheckPwdUI, m74Var.f404739d, "", m74Var.f404741f, m74Var.f404740e, false, new w(this), null);
        honeyPayCheckPwdUI.hideProgress();
    }
}
