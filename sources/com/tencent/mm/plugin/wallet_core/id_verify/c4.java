package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifySuccessUI f169331d;

    public c4(WcPayRealnameVerifySuccessUI wcPayRealnameVerifySuccessUI) {
        this.f169331d = wcPayRealnameVerifySuccessUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifySuccessUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = this.f169331d.getInput().getString("realname_verify_process_finish_confirm_btn_url");
        if (x8.K0(string)) {
            com.tencent.mm.wallet_core.a.c(this.f169331d.getContext(), this.f169331d.getInput(), 0);
        } else {
            com.tencent.mm.wallet_core.a.c(this.f169331d.getContext(), this.f169331d.getInput(), 0);
            rd5.u0 u0Var = rd5.t0.f344539d;
            b4 b4Var = new b4(this, string);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(b4Var, 10L, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifySuccessUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
