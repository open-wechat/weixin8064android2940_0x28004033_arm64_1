package fl3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerSetTextStatusDemoUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class o5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSetTextStatusDemoUI f231450d;

    public o5(RepairerSetTextStatusDemoUI repairerSetTextStatusDemoUI, String str) {
        this.f231450d = repairerSetTextStatusDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerSetTextStatusDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ja0.g0 g0Var = (ja0.g0) bv4.n0.c(ja0.g0.class);
        AppCompatActivity context = this.f231450d.getContext();
        s44.d1 d1Var = new s44.d1();
        d1Var.f218981e = "/storage/emulated/0/Android/data/com.tencent.mm/MicroMsg/2c691549c7f50ee66ebd332e8f270d6b/video/vsg_output_1622096801814";
        d1Var.f218980d.f219017f = 2;
        ((StatusThirdShareFeatureService) g0Var).ma(context, 3, d1Var);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerSetTextStatusDemoUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
