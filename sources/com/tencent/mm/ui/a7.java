package com.tencent.mm.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.ui.RegByMobileSetPwdUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class a7 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ f7 f185530d;

    public a7(f7 f7Var) {
        this.f185530d = f7Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.GlobalAlertMgr", "summeralert onSceneEnd " + i16 + " errCode " + i17 + " errMsg " + str + "  " + n1Var.getType(), null);
        f7 f7Var = this.f185530d;
        ProgressDialog progressDialog = f7Var.f195466g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            f7Var.f195466g = null;
        }
        if (n1Var.getType() == 255) {
            nt0.n8.e().s(255, f7Var.f195468i);
            if (i16 == 0 && i17 == 0) {
                f7Var.d(true);
                return;
            } else {
                if (ic.a(f7Var.f195460a, i16, i17, str, 4)) {
                    return;
                }
                f7Var.d(false);
                return;
            }
        }
        if (n1Var.getType() == 384) {
            if (i16 != 0 || i17 != 0) {
                f7Var.f195467h = true;
                tw4.e1.m(f7Var.f195460a, R.string.iun, R.string.yv, new z6(this));
                return;
            }
            nt0.n8.b().q().w(77830, ((com.tencent.mm.modelsimple.m1) n1Var).K());
            Intent intent = new Intent(f7Var.f195460a, (Class<?>) RegByMobileSetPwdUI.class);
            intent.putExtra("kintent_hint", f7Var.c(R.string.itc));
            MMFragmentActivity mMFragmentActivity = f7Var.f195460a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(mMFragmentActivity, arrayList.toArray(), "com/tencent/mm/ui/GlobalAlertMgr$7", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            mMFragmentActivity.startActivity((Intent) arrayList.get(0));
            ie0.a.f(mMFragmentActivity, "com/tencent/mm/ui/GlobalAlertMgr$7", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}
