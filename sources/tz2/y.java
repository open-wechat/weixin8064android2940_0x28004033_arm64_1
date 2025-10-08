package tz2;

import android.view.View;
import com.tencent.mm.plugin.label.ui.widget.MMLabelPanel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMLabelPanel f368311d;

    public y(MMLabelPanel mMLabelPanel) {
        this.f368311d = mMLabelPanel;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/MMLabelPanel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        MMLabelPanel mMLabelPanel = this.f368311d;
        z zVar = mMLabelPanel.T;
        if (zVar != null) {
            zVar.a(mMLabelPanel.R);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/label/ui/widget/MMLabelPanel$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
