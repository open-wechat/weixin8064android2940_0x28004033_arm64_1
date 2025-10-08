package fo3;

import android.view.View;
import com.tencent.mm.plugin.scanner.ui.widget.ScanSharedMaskView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanSharedMaskView f232497d;

    public w1(ScanSharedMaskView scanSharedMaskView) {
        this.f232497d = scanSharedMaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f232497d.f150428t;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/ScanSharedMaskView$init$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
