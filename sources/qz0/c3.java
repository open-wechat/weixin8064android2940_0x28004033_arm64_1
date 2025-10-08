package qz0;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.account.bind.ui.BindQQUI;
import com.tencent.mm.plugin.account.bind.ui.VerifyQQUI;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BindQQUI f340985d;

    public c3(BindQQUI bindQQUI) {
        this.f340985d = bindQQUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/account/bind/ui/BindQQUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BindQQUI bindQQUI = this.f340985d;
        MMWizardActivity.O6(bindQQUI, new Intent(bindQQUI, (Class<?>) VerifyQQUI.class));
        ie0.a.h(this, "com/tencent/mm/plugin/account/bind/ui/BindQQUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
