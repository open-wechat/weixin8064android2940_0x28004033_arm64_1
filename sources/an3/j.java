package an3;

import android.view.View;
import com.tencent.mm.plugin.scanner.box.BaseBoxDialogView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ BaseBoxDialogView f4667d;

    public j(BaseBoxDialogView baseBoxDialogView) {
        this.f4667d = baseBoxDialogView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/box/BaseBoxDialogView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f4667d.c(4);
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/box/BaseBoxDialogView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
