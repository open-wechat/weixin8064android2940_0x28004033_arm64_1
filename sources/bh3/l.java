package bh3;

import android.view.View;
import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ComposeUI f16042d;

    public l(ComposeUI composeUI) {
        this.f16042d = composeUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/ComposeUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ComposeUI composeUI = this.f16042d;
        composeUI.f145631r.getText().clear();
        composeUI.f145631r.requestFocus();
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/ComposeUI$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
