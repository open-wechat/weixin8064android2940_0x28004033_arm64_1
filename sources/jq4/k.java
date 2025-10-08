package jq4;

import android.view.View;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.pluginsdk.ui.tools.o1;
import com.tencent.mm.pluginsdk.ui.tools.t2;
import com.tencent.mm.ui.widget.button.WeButton;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f282330d;

    public k(m mVar) {
        this.f282330d = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        i iVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/FileSelectorBottomBarUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f282330d;
        WeButton weButton = mVar.f282333e;
        boolean z16 = false;
        if (weButton != null && weButton.isEnabled()) {
            z16 = true;
        }
        if (z16 && (iVar = mVar.f282338m) != null) {
            o1 o1Var = FileSelectorUI.E;
            ((t2) iVar).f181439a.N6();
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/fs/album/uic/FileSelectorBottomBarUIC$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
