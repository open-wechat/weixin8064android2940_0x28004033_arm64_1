package qz0;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMContactVerifyUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class x1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMContactVerifyUI f341165d;

    public x1(BindMContactVerifyUI bindMContactVerifyUI) {
        this.f341165d = bindMContactVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMContactVerifyUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMContactVerifyUI bindMContactVerifyUI = this.f341165d;
        bindMContactVerifyUI.hideVKB();
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("bindmcontact_mobile", bindMContactVerifyUI.f68771g);
        bundle.putInt("voice_verify_type", 4);
        intent.putExtras(bundle);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.u(bindMContactVerifyUI, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactVerifyUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
