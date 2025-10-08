package ey2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCheckPwdUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayGiveCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class f0 extends z1 {

    /* renamed from: d */
    public final /* synthetic */ HoneyPayGiveCardUI f224533d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(HoneyPayGiveCardUI honeyPayGiveCardUI) {
        super(false);
        this.f224533d = honeyPayGiveCardUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        HoneyPayGiveCardUI honeyPayGiveCardUI = this.f224533d;
        String str = honeyPayGiveCardUI.f133794e;
        if (!HoneyPayGiveCardUI.M6(honeyPayGiveCardUI)) {
            m2.s(honeyPayGiveCardUI.f133794e, "over limit when click", null);
            return;
        }
        honeyPayGiveCardUI.hideTenpayKB();
        m2.j(honeyPayGiveCardUI.f133794e, "go to pwd ui", null);
        long jL0 = com.tencent.mm.wallet_core.ui.r1.l0(honeyPayGiveCardUI.f133850h.getText(), "100");
        String stringExtra = honeyPayGiveCardUI.getIntent().getStringExtra("key_take_message");
        Intent intent = new Intent(honeyPayGiveCardUI.getContext(), (Class<?>) HoneyPayCheckPwdUI.class);
        intent.putExtra("key_scene", 1);
        intent.putExtra("key_credit_line", jL0);
        intent.putExtra("key_take_message", stringExtra);
        intent.putExtra("key_username", honeyPayGiveCardUI.f133863x);
        intent.putExtra("key_wishing", honeyPayGiveCardUI.f133864y);
        intent.putExtra("key_cardtype", honeyPayGiveCardUI.A);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(honeyPayGiveCardUI, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayGiveCardUI", "gotoPwdUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        honeyPayGiveCardUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(honeyPayGiveCardUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayGiveCardUI", "gotoPwdUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
