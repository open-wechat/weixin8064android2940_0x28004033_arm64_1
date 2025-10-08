package ey2;

import android.content.Intent;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayProxyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.kn3;
import wq4.q45;

/* loaded from: classes4.dex */
public class e1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.l f224530a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayProxyUI f224531b;

    public e1(HoneyPayProxyUI honeyPayProxyUI, ay2.l lVar) {
        this.f224531b = honeyPayProxyUI;
        this.f224530a = lVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        ay2.l lVar = this.f224530a;
        kn3 kn3Var = lVar.f10325r.f408005f;
        HoneyPayProxyUI honeyPayProxyUI = this.f224531b;
        if (kn3Var != null) {
            m2.j(honeyPayProxyUI.f133794e, "state: %s", Integer.valueOf(kn3Var.f403273g));
        }
        q45 q45Var = lVar.f10325r;
        int i18 = HoneyPayProxyUI.f133894i;
        String str2 = honeyPayProxyUI.f133794e;
        m2.j(str2, "go to manager ui", null);
        Intent intent = new Intent(honeyPayProxyUI, (Class<?>) HoneyPayCardManagerUI.class);
        intent.putExtra("key_card_no", honeyPayProxyUI.f133896h);
        try {
            byte[] byteArray = q45Var.toByteArray();
            intent.putExtra("key_scene", 1);
            intent.putExtra("key_qry_response", byteArray);
        } catch (IOException e16) {
            m2.n(str2, e16, "", new Object[0]);
            intent.putExtra("key_scene", 0);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(honeyPayProxyUI, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayProxyUI", "gotoManagerUI", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        honeyPayProxyUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(honeyPayProxyUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayProxyUI", "gotoManagerUI", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyPayerDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        honeyPayProxyUI.finish();
    }
}
