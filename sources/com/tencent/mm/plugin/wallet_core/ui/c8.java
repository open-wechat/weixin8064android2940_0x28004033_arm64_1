package com.tencent.mm.plugin.wallet_core.ui;

import android.view.View;
import com.tencent.mm.pluginsdk.wallet.PayInfo;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c8 implements bq2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n8 f170145a;

    public c8(n8 n8Var) {
        this.f170145a = n8Var;
    }

    @Override // bq2.a
    public void onAuthCancel() {
        View view = this.f170145a.f170487d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$6", "onAuthCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$6", "onAuthCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // bq2.a
    public void onAuthFail(int i16) {
        Integer numValueOf = Integer.valueOf(i16);
        n8 n8Var = this.f170145a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "face id auth fail: %s, %s", numValueOf, Integer.valueOf(n8Var.X.D));
        View view = n8Var.f170487d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$6", "onAuthFail", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$6", "onAuthFail", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        n8Var.M.setVisibility(8);
        n8Var.d();
        n8Var.X.D++;
    }

    @Override // bq2.a
    public void onAuthSuccess(int i16, int i17) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "face id auth success", null);
        n8 n8Var = this.f170145a;
        PayInfo payInfo = n8Var.X;
        payInfo.f181665x = 1;
        payInfo.A = "";
        payInfo.B = "";
        try {
            JSONObject jSONObject = new JSONObject(((fq2.a) rg0.j1.s(fq2.a.class)).x9());
            jSONObject.put("soter_type", ((pb0.a3) bv4.n0.c(pb0.a3.class)).Ma().G());
            n8Var.X.G = jSONObject.toString();
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WalletPwdDialog", e16, "", new Object[0]);
        }
        PayInfo payInfo2 = n8Var.X;
        payInfo2.C = i16;
        payInfo2.D = i17;
        n8Var.e();
    }
}
