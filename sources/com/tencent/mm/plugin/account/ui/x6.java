package com.tencent.mm.plugin.account.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class x6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f69944d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginUI f69945e;

    public x6(LoginUI loginUI, boolean[] zArr) {
        this.f69945e = loginUI;
        this.f69944d = zArr;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f69944d;
        boolean z16 = zArr[0];
        LoginUI loginUI = this.f69945e;
        if (z16) {
            zArr[0] = false;
        } else {
            loginUI.G = xc3.l.a(2);
            xc3.r rVar = xc3.r.INSTANCE;
            rVar.ia("ce_login_id", "<LoginByID>", loginUI.G);
            rVar.r2("ce_login_id", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
            rVar.G9("ce_login_id");
        }
        int i16 = LoginUI.I;
        loginUI.M6();
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
