package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class p implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ComposeUI f16071d;

    public p(ComposeUI composeUI) {
        this.f16071d = composeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ComposeUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ComposeUI composeUI = this.f16071d;
        composeUI.f145622h.setVisibility(8);
        composeUI.f145623i.setVisibility(0);
        composeUI.f145627o.setVisibility(0);
        composeUI.f145622h.post(new o(this));
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
