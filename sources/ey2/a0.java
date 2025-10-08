package ey2;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayMainUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.kn3;

/* loaded from: classes4.dex */
public class a0 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ay2.c f224514a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCheckPwdUI f224515b;

    public a0(HoneyPayCheckPwdUI honeyPayCheckPwdUI, ay2.c cVar) {
        this.f224515b = honeyPayCheckPwdUI;
        this.f224514a = cVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        m2.j("MicroMsg.HoneyPayCheckPwdUI", "create success", null);
        HoneyPayCheckPwdUI honeyPayCheckPwdUI = this.f224515b;
        Intent intent = new Intent(honeyPayCheckPwdUI.getContext(), (Class<?>) HoneyPayMainUI.class);
        intent.putExtra("key_create_succ", true);
        ay2.c cVar = this.f224514a;
        kn3 kn3Var = cVar.f10314r.f405415f;
        if (kn3Var != null) {
            intent.putExtra("key_card_no", kn3Var.f403270d);
            intent.putExtra("key_card_type", cVar.f10314r.f405415f.f403282s);
        }
        co.a.makeText(honeyPayCheckPwdUI.getContext(), R.string.fwt, 1).show();
        HoneyPayCheckPwdUI honeyPayCheckPwdUI2 = this.f224515b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(honeyPayCheckPwdUI2, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCheckPwdUI$5", "onCallback", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        honeyPayCheckPwdUI2.startActivity((Intent) arrayList.get(0));
        ie0.a.f(honeyPayCheckPwdUI2, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayCheckPwdUI$5", "onCallback", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(875L, 2L, 1L);
    }
}
