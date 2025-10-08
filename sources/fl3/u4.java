package fl3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerPatchDemoUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerPatchDemoUI f231493d;

    public u4(RepairerPatchDemoUI repairerPatchDemoUI) {
        this.f231493d = repairerPatchDemoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f231493d;
        co.a.makeText(context, "\u89e6\u53d1\u624b\u52a8\u66f4\u65b0", 1).show();
        ((ma4.e) bv4.n0.c(ma4.e.class)).getClass();
        ((la4.o) ((ma4.e) bv4.n0.c(ma4.e.class))).Ta(2, context);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/demo/RepairerPatchDemoUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
