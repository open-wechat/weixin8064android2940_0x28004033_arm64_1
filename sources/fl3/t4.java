package fl3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class t4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231485d;

    public t4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231485d = repairerPatchDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerPatchDemoUI repairerPatchDemoUI = this.f231485d;
        co.a.makeText((Context) repairerPatchDemoUI, (CharSequence) "\u89e6\u53d1\u624b\u52a8\u5b89\u88c5\u5f39\u7a97", 1).show();
        com.tencent.mm.sdk.platformtools.x3.i(new s4(repairerPatchDemoUI), 100L);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
