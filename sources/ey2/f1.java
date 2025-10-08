package ey2;

import android.content.Intent;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardDetailUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayProxyUI;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayReceiveCardUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.s45;

/* loaded from: classes4.dex */
public class f1 implements com.tencent.mm.wallet_core.model.x0 {

    /* renamed from: a */
    public final /* synthetic */ ay2.m f224534a;

    /* renamed from: b */
    public final /* synthetic */ HoneyPayProxyUI f224535b;

    public f1(HoneyPayProxyUI honeyPayProxyUI, ay2.m mVar) {
        this.f224535b = honeyPayProxyUI;
        this.f224534a = mVar;
    }

    @Override // com.tencent.mm.wallet_core.model.x0
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        HoneyPayProxyUI honeyPayProxyUI = this.f224535b;
        String str2 = honeyPayProxyUI.f133794e;
        ay2.m mVar = this.f224534a;
        m2.j(str2, "state: %s", Integer.valueOf(mVar.f10326r.f409597f.f404261g));
        s45 s45Var = mVar.f10326r;
        if (s45Var.f409597f.f404261g == 1) {
            int i18 = HoneyPayProxyUI.f133894i;
            String str3 = honeyPayProxyUI.f133794e;
            m2.j(str3, "go to receive card ui", null);
            Intent intent = new Intent(honeyPayProxyUI, (Class<?>) HoneyPayReceiveCardUI.class);
            intent.putExtra("key_card_no", honeyPayProxyUI.f133896h);
            try {
                byte[] byteArray = s45Var.toByteArray();
                intent.putExtra("key_scene", 1);
                intent.putExtra("key_qry_response", byteArray);
            } catch (IOException e16) {
                m2.n(str3, e16, "", new Object[0]);
                intent.putExtra("key_scene", 0);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(honeyPayProxyUI, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayProxyUI", "gotoReceiveCardUI", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyUserDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            honeyPayProxyUI.startActivity((Intent) arrayList.get(0));
            ie0.a.f(honeyPayProxyUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayProxyUI", "gotoReceiveCardUI", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyUserDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } else {
            int i19 = HoneyPayProxyUI.f133894i;
            String str4 = honeyPayProxyUI.f133794e;
            m2.j(str4, "go to card detail", null);
            Intent intent2 = new Intent(honeyPayProxyUI, (Class<?>) HoneyPayCardDetailUI.class);
            intent2.putExtra("key_card_no", honeyPayProxyUI.f133896h);
            intent2.putExtra("key_scene", 1);
            try {
                intent2.putExtra("key_qry_response", s45Var.toByteArray());
            } catch (IOException e17) {
                m2.n(str4, e17, "", new Object[0]);
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(honeyPayProxyUI, arrayList2.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPayProxyUI", "gotoCardDetailUI", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyUserDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            honeyPayProxyUI.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(honeyPayProxyUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPayProxyUI", "gotoCardDetailUI", "(Lcom/tencent/mm/protocal/protobuf/QryHoneyUserDetailResp;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        honeyPayProxyUI.finish();
    }
}
