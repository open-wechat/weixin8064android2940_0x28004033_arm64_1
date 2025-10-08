package bh3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ComposeUI f16103d;

    public s(ComposeUI composeUI) {
        this.f16103d = composeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ComposeUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ComposeUI composeUI = this.f16103d;
        tw4.e1.g(composeUI, null, new String[]{composeUI.getString(R.string.hjx), composeUI.getString(R.string.hju), composeUI.getString(R.string.hjv)}, null, new r(this));
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$15", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
