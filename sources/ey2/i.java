package ey2;

import android.content.Intent;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import org.json.JSONObject;
import wq4.sv4;

/* loaded from: classes4.dex */
public class i implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f224542d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224543e;

    public i(HoneyPayCardManagerUI honeyPayCardManagerUI, int i16) {
        this.f224543e = honeyPayCardManagerUI;
        this.f224542d = i16;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224543e;
        String str = honeyPayCardManagerUI.f133794e;
        String str2 = honeyPayCardManagerUI.f133794e;
        intent.toString();
        if (i16 == this.f224542d && i17 == -1 && intent.getExtras() != null) {
            try {
                JSONObject jSONObject = new JSONObject(intent.getExtras().getString("card"));
                sv4 sv4Var = new sv4();
                sv4Var.f410230d = jSONObject.optString("bank_name");
                sv4Var.f410232f = jSONObject.optString("bank_type");
                sv4Var.f410233g = jSONObject.optString("bind_serial");
                sv4Var.f410234h = jSONObject.optString("bind_tail");
                sv4Var.f410231e = honeyPayCardManagerUI.I.f410231e;
                if (!x8.K0(sv4Var.f410233g)) {
                    honeyPayCardManagerUI.H = honeyPayCardManagerUI.N6(sv4Var.f410233g);
                }
                Bankcard bankcard = honeyPayCardManagerUI.H;
                if (bankcard != null && !x8.K0(bankcard.field_desc)) {
                    sv4Var.f410230d = honeyPayCardManagerUI.H.field_desc;
                }
                honeyPayCardManagerUI.f133820J = honeyPayCardManagerUI.I;
                honeyPayCardManagerUI.I = sv4Var;
                honeyPayCardManagerUI.P6();
                m2.j(str2, "do modify pay way", null);
                ay2.j jVar = new ay2.j(honeyPayCardManagerUI.I, honeyPayCardManagerUI.N, honeyPayCardManagerUI.M);
                jVar.N(honeyPayCardManagerUI);
                honeyPayCardManagerUI.doSceneProgress(jVar, false);
            } catch (Exception e16) {
                m2.n(str2, e16, "", new Object[0]);
            }
        }
    }
}
