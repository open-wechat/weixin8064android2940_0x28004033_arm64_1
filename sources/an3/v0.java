package an3;

import android.view.View;
import com.tencent.mm.plugin.scanner.box.ScanOCRDialogBackgroundOpView;
import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanOCRDialogBackgroundOpView f4718d;

    public v0(ScanOCRDialogBackgroundOpView scanOCRDialogBackgroundOpView) {
        this.f4718d = scanOCRDialogBackgroundOpView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/box/ScanOCRDialogBackgroundOpView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        p pVar = this.f4718d.f149379d;
        if (pVar != null) {
            ((qn3.g) pVar).onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/box/ScanOCRDialogBackgroundOpView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
