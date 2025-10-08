package fq;

import android.view.View;
import com.tencent.mm.emoji.panel.SmileyPanelView;
import com.tencent.mm.pluginsdk.ui.k0;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class e implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SmileyPanelView f232686d;

    public e(SmileyPanelView smileyPanelView) {
        this.f232686d = smileyPanelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/SmileyPanelView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 textOperationListener = this.f232686d.getTextOperationListener();
        if (textOperationListener != null) {
            textOperationListener.d();
        }
        ie0.a.h(this, "com/tencent/mm/emoji/panel/SmileyPanelView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
