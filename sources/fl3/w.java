package fl3;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerAccessibilityDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerAccessibilityDemoUI f231503d;

    public w(RepairerAccessibilityDemoUI repairerAccessibilityDemoUI) {
        this.f231503d = repairerAccessibilityDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerAccessibilityDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerAccessibilityDemoUI repairerAccessibilityDemoUI = this.f231503d;
        co.a.makeText((Context) repairerAccessibilityDemoUI, (CharSequence) "repairer_dischild_click_btn click!", 0).show();
        o60.c0 c0Var = (o60.c0) bv4.n0.c(o60.c0.class);
        AppCompatActivity context = repairerAccessibilityDemoUI.getContext();
        ((n60.k) c0Var).getClass();
        yx0.u.f440226a.b(context, "25984993448421345@kefu.openim");
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerAccessibilityDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
