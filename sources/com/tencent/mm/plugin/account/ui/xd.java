package com.tencent.mm.plugin.account.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class xd implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean[] f69953d;

    /* renamed from: e */
    public final /* synthetic */ RegByMobileRegAIOUI f69954e;

    public xd(RegByMobileRegAIOUI regByMobileRegAIOUI, boolean[] zArr) {
        this.f69954e = regByMobileRegAIOUI;
        this.f69953d = zArr;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f69953d;
        boolean z16 = zArr[0];
        RegByMobileRegAIOUI regByMobileRegAIOUI = this.f69954e;
        if (z16) {
            zArr[0] = false;
        } else {
            regByMobileRegAIOUI.T = xc3.l.a(1);
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.ia("ce_reg", "<Reg>", regByMobileRegAIOUI.T);
            rVar.r2("ce_reg", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_reg");
        }
        regByMobileRegAIOUI.f69273x.d();
        if (!regByMobileRegAIOUI.f69273x.b()) {
            ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        a45.f fVarB = a45.f.b(regByMobileRegAIOUI.D.getContentEditText());
        fVarB.f1004f = 1;
        fVarB.f1003e = 32;
        fVarB.f999a = true;
        fVarB.d(new wd(this));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/RegByMobileRegAIOUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
