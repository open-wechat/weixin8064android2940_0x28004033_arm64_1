package fq;

import android.view.View;
import com.tencent.mm.emoji.panel.SmileyPanelView;
import com.tencent.mm.pluginsdk.ui.k0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SmileyPanelView f232685d;

    public d(SmileyPanelView smileyPanelView) {
        this.f232685d = smileyPanelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/SmileyPanelView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 textOperationListener = this.f232685d.getTextOperationListener();
        if (textOperationListener != null) {
            textOperationListener.b();
        }
        ie0.a.h(this, "com/tencent/mm/emoji/panel/SmileyPanelView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
