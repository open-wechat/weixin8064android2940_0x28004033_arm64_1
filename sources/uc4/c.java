package uc4;

import android.view.View;
import com.tencent.mm.plugin.vlog.ui.widget.PagInputView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PagInputView f372120d;

    public c(PagInputView pagInputView) {
        this.f372120d = pagInputView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/widget/PagInputView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.l lVar = this.f372120d.textChangeCallback;
        if (lVar != null) {
            lVar.invoke(Boolean.TRUE);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/widget/PagInputView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
