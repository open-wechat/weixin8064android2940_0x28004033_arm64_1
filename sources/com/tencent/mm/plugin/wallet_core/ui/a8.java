package com.tencent.mm.plugin.wallet_core.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public class a8 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n8 f170107d;

    public a8(n8 n8Var) {
        this.f170107d = n8Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n8 n8Var = this.f170107d;
        n8Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletPwdDialog", "do req face id", null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(15817, 3);
        cq2.e1 e1Var = (cq2.e1) bv4.n0.c(cq2.e1.class);
        Bundle bundle = new Bundle();
        bundle.putInt("face_auth_scene", 1);
        View view2 = n8Var.f170487d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "reqFaceIdAuth", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog", "reqFaceIdAuth", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((cq2.j2) e1Var).aa((MMActivity) n8Var.Z, new c8(n8Var), bundle);
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletPwdDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
