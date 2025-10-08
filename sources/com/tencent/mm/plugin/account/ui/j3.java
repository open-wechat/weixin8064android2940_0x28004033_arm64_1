package com.tencent.mm.plugin.account.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class j3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LoginFaceUI f69626d;

    public j3(LoginFaceUI loginFaceUI) {
        this.f69626d = loginFaceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/ui/LoginFaceUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11557, 2);
        Intent intent = new Intent();
        LoginFaceUI loginFaceUI = this.f69626d;
        intent.putExtra("k_user_name", loginFaceUI.C);
        intent.putExtra("k_purpose", 2);
        intent.putExtra("k_need_signature", true);
        oq4.l.n(loginFaceUI.getContext(), "facedetect", ".ui.FaceDetectUI", intent, 1025);
        ie0.a.h(this, "com/tencent/mm/plugin/account/ui/LoginFaceUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
