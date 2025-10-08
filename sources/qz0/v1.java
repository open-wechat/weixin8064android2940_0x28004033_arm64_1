package qz0;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.account.bind.ui.BindMContactVerifyUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMContactVerifyUI f341149d;

    public v1(BindMContactVerifyUI bindMContactVerifyUI) {
        this.f341149d = bindMContactVerifyUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMContactVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindMContactVerifyUI bindMContactVerifyUI = this.f341149d;
        String strTrim = bindMContactVerifyUI.f68770f.getText().toString().trim();
        if (x8.K0(strTrim)) {
            tw4.e1.i(bindMContactVerifyUI, R.string.ahp, R.string.yv);
            ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        bindMContactVerifyUI.hideVKB();
        sz0.l1 l1Var = sz0.l1.BINDMOBILE;
        if (bindMContactVerifyUI.f68777p == 3) {
            l1Var = sz0.l1.CHANGEMOBILE;
        }
        if (bindMContactVerifyUI.f68778q == null) {
            bindMContactVerifyUI.f68778q = new sz0.m1(l1Var, bindMContactVerifyUI, new a2(bindMContactVerifyUI));
        }
        sz0.m1 m1Var = bindMContactVerifyUI.f68778q;
        m1Var.f359760o = bindMContactVerifyUI.f68773i;
        int i16 = bindMContactVerifyUI.f68777p;
        m1Var.f359759n = i16 == 0 || i16 == 3;
        m1Var.e(bindMContactVerifyUI.f68771g, strTrim, 2, "");
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMContactVerifyUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
