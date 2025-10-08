package fo3;

import android.view.View;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeProductMergeMaskView;
import com.tencent.mm.plugin.scanner.ui.widget.ScanProductMaskDecorView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeProductMergeMaskView f232435d;

    public m0(ScanCodeProductMergeMaskView scanCodeProductMergeMaskView) {
        this.f232435d = scanCodeProductMergeMaskView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$switchScanProductViewExpand$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanProductMaskDecorView scanProductMaskDecorView = this.f232435d.f150361u1;
        if (scanProductMaskDecorView == null) {
            kotlin.jvm.internal.o.o("scanProductListView");
            throw null;
        }
        scanProductMaskDecorView.c();
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeProductMergeMaskView$switchScanProductViewExpand$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
