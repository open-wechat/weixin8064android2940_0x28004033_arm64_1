package qz0;

import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMobileUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileUI f341071d;

    public m2(BindMobileUI bindMobileUI) {
        this.f341071d = bindMobileUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BindMobileUI.C;
        this.f341071d.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
