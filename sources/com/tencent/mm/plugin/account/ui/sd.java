package com.tencent.mm.plugin.account.ui;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class sd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td f69819d;

    public sd(td tdVar) {
        this.f69819d = tdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        td tdVar = this.f69819d;
        View viewFindViewById = tdVar.f69845e.findViewById(R.id.mnr);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$8$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/account/ui/RegAffiliateAccountUI$8$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((ImageView) tdVar.f69845e.findViewById(R.id.mnp)).setImageBitmap(com.tencent.mm.graphics.e.c(tdVar.f69844d));
        com.tencent.mm.ui.widget.dialog.r3 r3Var = tdVar.f69845e.f69249o;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        tdVar.f69845e.f69249o.dismiss();
    }
}
