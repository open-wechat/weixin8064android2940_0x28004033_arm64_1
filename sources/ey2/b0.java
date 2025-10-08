package ey2;

import android.content.Intent;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class b0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ay2.h f224518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCheckPwdUI f224519b;

    public b0(HoneyPayCheckPwdUI honeyPayCheckPwdUI, ay2.h hVar) {
        this.f224519b = honeyPayCheckPwdUI;
        this.f224518a = hVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.HoneyPayCheckPwdUI", "modify success", null);
        Intent intent = new Intent();
        intent.putExtra("key_modify_create_line_succ", true);
        intent.putExtra("key_credit_line", this.f224518a.f10320s);
        HoneyPayCheckPwdUI honeyPayCheckPwdUI = this.f224519b;
        honeyPayCheckPwdUI.setResult(-1, intent);
        honeyPayCheckPwdUI.finish();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(875L, 8L, 1L);
    }
}
