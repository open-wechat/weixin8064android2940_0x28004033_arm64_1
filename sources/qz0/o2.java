package qz0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class o2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileUI f341090d;

    public o2(BindMobileUI bindMobileUI) {
        this.f341090d = bindMobileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        BindMobileUI bindMobileUI = this.f341090d;
        intent.putExtra("country_name", bindMobileUI.f68806o);
        intent.putExtra("couttry_code", bindMobileUI.f68807p);
        ((ur.d) ((vr.v1) bv4.n0.c(vr.v1.class))).f375172d.l(intent, bindMobileUI, 100);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
