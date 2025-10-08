package qz0;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMobileVerifyUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindMobileVerifyUI f341150d;

    public v2(BindMobileVerifyUI bindMobileVerifyUI) {
        this.f341150d = bindMobileVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileVerifyUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMobileVerifyUI bindMobileVerifyUI = this.f341150d;
        bindMobileVerifyUI.hideVKB();
        Intent intent = new Intent();
        Bundle bundle = new Bundle();
        bundle.putString("bindmcontact_mobile", bindMobileVerifyUI.f68819g);
        bundle.putInt("voice_verify_type", 4);
        intent.putExtras(bundle);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.u(bindMobileVerifyUI, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileVerifyUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
