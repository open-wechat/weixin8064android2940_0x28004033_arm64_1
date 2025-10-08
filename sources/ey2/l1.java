package ey2;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardDetailUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayReceiveCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hl3;

/* loaded from: classes4.dex */
public class l1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.e f224554a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayReceiveCardUI f224555b;

    public l1(HoneyPayReceiveCardUI honeyPayReceiveCardUI, ay2.e eVar) {
        this.f224555b = honeyPayReceiveCardUI;
        this.f224554a = eVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ay2.e eVar = this.f224554a;
        hl3 hl3Var = eVar.f10316r.f412315f;
        HoneyPayReceiveCardUI honeyPayReceiveCardUI = this.f224555b;
        if (hl3Var != null) {
            m2.j(honeyPayReceiveCardUI.f133794e, "do real name", null);
            Bundle bundle = new Bundle();
            bundle.putString("realname_verify_process_jump_activity", ".ui.HoneyPayReceiveCardUI");
            dy2.h.i(honeyPayReceiveCardUI, bundle, eVar.f10316r.f412315f, false);
        } else {
            int i18 = HoneyPayReceiveCardUI.F;
            m2.j(honeyPayReceiveCardUI.f133794e, "go to honey pay card detail", null);
            Intent intent = new Intent(honeyPayReceiveCardUI, (Class<?>) HoneyPayCardDetailUI.class);
            intent.putExtra("key_scene", 0);
            intent.putExtra("key_card_no", honeyPayReceiveCardUI.A);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(honeyPayReceiveCardUI, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayReceiveCardUI", "gotoHoneyPayCardDetailUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            honeyPayReceiveCardUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(honeyPayReceiveCardUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayReceiveCardUI", "gotoHoneyPayCardDetailUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            dy2.h.e(1, honeyPayReceiveCardUI.A);
            honeyPayReceiveCardUI.finish();
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(875L, 4L, 1L);
        if (honeyPayReceiveCardUI.C) {
            honeyPayReceiveCardUI.C = false;
            g0Var.c(24522, 2, 2);
        }
    }
}
