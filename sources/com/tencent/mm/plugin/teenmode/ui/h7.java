package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class h7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TeenModeVerifyPwdUI f163121d;

    public h7(TeenModeVerifyPwdUI teenModeVerifyPwdUI) {
        this.f163121d = teenModeVerifyPwdUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/teenmode/ui/TeenModeVerifyPwdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TeenModeVerifyPwdUI.f163009q;
        TeenModeVerifyPwdUI teenModeVerifyPwdUI = this.f163121d;
        teenModeVerifyPwdUI.Q6("");
        teenModeVerifyPwdUI.hideVKB();
        rg0.j1.d().g(new com.tencent.mm.modelsimple.m1(1, teenModeVerifyPwdUI.f163013i.getText().toString(), "", "", "", false, teenModeVerifyPwdUI.f163017p));
        teenModeVerifyPwdUI.f163016o = tw4.e1.P(teenModeVerifyPwdUI, teenModeVerifyPwdUI.getString(R.string.yv), teenModeVerifyPwdUI.getString(R.string.yb), true, false, null);
        ie0.a.h(this, "com/tencent/mm/plugin/teenmode/ui/TeenModeVerifyPwdUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
