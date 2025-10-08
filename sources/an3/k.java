package an3;

import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4686d;

    public k(BaseBoxDialogView baseBoxDialogView) {
        this.f4686d = baseBoxDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/box/BaseBoxDialogView$initDialogBg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseBoxDialogView baseBoxDialogView = this.f4686d;
        if (!baseBoxDialogView.f149360r1) {
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView$initDialogBg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            baseBoxDialogView.c(3);
            ie0.a.h(this, "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView$initDialogBg$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
