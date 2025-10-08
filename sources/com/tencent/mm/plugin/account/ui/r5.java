package com.tencent.mm.plugin.account.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class r5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ boolean[] f69793d;

    /* renamed from: e */
    public final /* synthetic */ LoginPasswordUI f69794e;

    public r5(LoginPasswordUI loginPasswordUI, boolean[] zArr) {
        this.f69794e = loginPasswordUI;
        this.f69793d = zArr;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginPasswordUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f69793d;
        boolean z16 = zArr[0];
        LoginPasswordUI loginPasswordUI = this.f69794e;
        if (z16) {
            zArr[0] = false;
        } else {
            loginPasswordUI.f69104p0 = xc3.l.a(2);
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.ia("ce_login_id", "<LoginByID>", loginPasswordUI.f69104p0);
            rVar.r2("ce_login_id", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_login_id");
        }
        loginPasswordUI.P6();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginPasswordUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
