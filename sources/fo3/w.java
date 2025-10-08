package fo3;

import android.view.View;
import com.tencent.mm.plugin.scanner.model.m2;
import com.tencent.mm.plugin.scanner.ui.widget.ScanCodeMaskView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ScanCodeMaskView f232493d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f232494e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f232495f;

    public w(ScanCodeMaskView scanCodeMaskView, int i16, kotlin.jvm.internal.h0 h0Var) {
        this.f232493d = scanCodeMaskView;
        this.f232494e = i16;
        this.f232495f = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$showSuccessView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ScanCodeMaskView scanCodeMaskView = this.f232493d;
        int i16 = this.f232494e;
        scanCodeMaskView.R = i16;
        m2 m2Var = scanCodeMaskView.Q;
        if (m2Var != null) {
            m2Var.a(i16, (View) this.f232495f.f292782d);
        }
        Iterator<T> it = scanCodeMaskView.getSuccessMarkViewList().iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/scanner/ui/widget/ScanCodeMaskView$showSuccessView$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
