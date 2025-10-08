package qz0;

import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindMobileStatusUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BindMobileStatusUI f341052d;

    public j2(BindMobileStatusUI bindMobileStatusUI) {
        this.f341052d = bindMobileStatusUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindMobileStatusUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = BindMobileStatusUI.A;
        this.f341052d.N6(1);
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindMobileStatusUI$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
