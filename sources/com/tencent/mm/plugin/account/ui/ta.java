package com.tencent.mm.plugin.account.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class ta implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean[] f69836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MobileInputUI f69837e;

    public ta(MobileInputUI mobileInputUI, boolean[] zArr) {
        this.f69837e = mobileInputUI;
        this.f69836d = zArr;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/MobileInputUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean[] zArr = this.f69836d;
        boolean z16 = zArr[0];
        MobileInputUI mobileInputUI = this.f69837e;
        if (z16) {
            zArr[0] = false;
        } else {
            int i16 = MobileInputUI.T;
            boolean zO6 = mobileInputUI.O6();
            xc3.r rVar = xc3.r.INSTANCE;
            if (zO6) {
                String strA = xc3.l.a(1);
                mobileInputUI.P = strA;
                rVar.ia("ce_reg", "<Reg>", strA);
                rVar.r2("ce_reg", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                rVar.G9("ce_reg");
            }
            if (mobileInputUI.N6()) {
                String strA2 = xc3.l.a(2);
                mobileInputUI.Q = strA2;
                rVar.ia("ce_login_id", "<Login>", strA2);
                rVar.r2("ce_login_id", MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535));
                rVar.G9("ce_login_id");
            }
        }
        int i17 = MobileInputUI.T;
        mobileInputUI.hideVKB();
        mobileInputUI.S.a(mobileInputUI, new xa(mobileInputUI));
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/MobileInputUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
