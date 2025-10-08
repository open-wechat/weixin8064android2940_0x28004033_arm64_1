package com.tencent.mm.plugin.wallet_core.id_verify;

import android.view.View;
import com.tencent.mm.autogen.events.RequestFaceVerifyForPayEvent;
import dl.kr;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class p1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ WcPayRealnameVerifyBindcardEntranceUI f169438d;

    public p1(WcPayRealnameVerifyBindcardEntranceUI wcPayRealnameVerifyBindcardEntranceUI) {
        this.f169438d = wcPayRealnameVerifyBindcardEntranceUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyBindcardEntranceUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        WcPayRealnameVerifyBindcardEntranceUI wcPayRealnameVerifyBindcardEntranceUI = this.f169438d;
        boolean z16 = wcPayRealnameVerifyBindcardEntranceUI.getInput().getBoolean("realname_verify_process_need_face", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyBindcardEntranceUI", "need face : %s", Boolean.valueOf(z16));
        if (z16) {
            int i16 = WcPayRealnameVerifyBindcardEntranceUI.f169243i;
            wcPayRealnameVerifyBindcardEntranceUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyBindcardEntranceUI", "gotToFaceCheck", null);
            RequestFaceVerifyForPayEvent requestFaceVerifyForPayEvent = new RequestFaceVerifyForPayEvent();
            kr krVar = requestFaceVerifyForPayEvent.f52041g;
            krVar.f213443j = wcPayRealnameVerifyBindcardEntranceUI;
            krVar.f213434a = (int) wcPayRealnameVerifyBindcardEntranceUI.getInput().getLong("realname_verify_process_face_scene");
            krVar.f213435b = wcPayRealnameVerifyBindcardEntranceUI.getInput().getString("realname_verify_process_face_package");
            krVar.f213436c = wcPayRealnameVerifyBindcardEntranceUI.getInput().getString("realname_verify_process_face_package_sign");
            krVar.f213441h = 1;
            requestFaceVerifyForPayEvent.e();
        } else {
            wcPayRealnameVerifyBindcardEntranceUI.getInput().putBoolean("realname_verify_process_do_bind", false);
            com.tencent.mm.wallet_core.a.d(wcPayRealnameVerifyBindcardEntranceUI.getContext(), wcPayRealnameVerifyBindcardEntranceUI.getInput());
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/id_verify/WcPayRealnameVerifyBindcardEntranceUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
