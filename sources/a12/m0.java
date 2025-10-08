package a12;

import android.view.View;
import com.tencent.mm.plugin.fav.ui.MaxHeightFrameLayout;
import com.tencent.mm.plugin.fav.ui.h7;
import com.tencent.mm.plugin.fav.ui.q7;
import com.tencent.mm.plugin.fav.ui.widget.FavTopTagPanel;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FavTopTagPanel f476d;

    public m0(FavTopTagPanel favTopTagPanel) {
        this.f476d = favTopTagPanel;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/widget/FavTopTagPanel$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.FavTopTagPanel", "core editTextView onClick", null);
        String str = FavTopTagPanel.f95874q1;
        FavTopTagPanel favTopTagPanel = this.f476d;
        favTopTagPanel.getEditTextView().setCursorVisible(true);
        z zVar = favTopTagPanel.U;
        if (zVar != null) {
            m2.j("MicroMsg.FavTopFilter", "[on input panel edit text click]", null);
            q7 q7Var = ((h7) zVar).f95496a;
            if (q7Var.f95684k.getVisibility() == 0) {
                MaxHeightFrameLayout maxHeightFrameLayout = q7Var.f95686m;
                if (maxHeightFrameLayout == null) {
                    kotlin.jvm.internal.o.o("mFlRvContains");
                    throw null;
                }
                maxHeightFrameLayout.startAnimation(q7.b(q7Var));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fav/ui/widget/FavTopTagPanel$init$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
