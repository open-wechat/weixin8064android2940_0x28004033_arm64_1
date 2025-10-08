package fl3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerAnimationDemoUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerAnimationDemoUI f231352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f231353e;

    public f0(RepairerAnimationDemoUI repairerAnimationDemoUI, View view) {
        this.f231352d = repairerAnimationDemoUI;
        this.f231353e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View view2 = this.f231353e;
        RepairerAnimationDemoUI repairerAnimationDemoUI = this.f231352d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerAnimationDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        try {
            String string = ((MMEditText) repairerAnimationDemoUI.findViewById(R.id.m_8)).getText().toString();
            float f16 = !x8.K0(string) ? Float.parseFloat(string) : 1.0f;
            String string2 = ((MMEditText) repairerAnimationDemoUI.findViewById(R.id.m7x)).getText().toString();
            float f17 = !x8.K0(string2) ? Float.parseFloat(string2) : 0.0f;
            String string3 = ((MMEditText) repairerAnimationDemoUI.findViewById(R.id.ojj)).getText().toString();
            float f18 = x8.K0(string3) ? 0.0f : Float.parseFloat(string3);
            gw4.b.b(view2).o(new d0(view2)).j(e0.f231343a).f(1000L).d(f16).e(f16).l(f18).m(f18).c(f17).k();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s(repairerAnimationDemoUI.e, "start animation failed " + e16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerAnimationDemoUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
