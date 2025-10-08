package ui4;

import android.view.View;
import com.tencent.mm.plugin.websearch.widget.SOSEditTextView;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SOSEditTextView f373276d;

    public a(SOSEditTextView sOSEditTextView) {
        this.f373276d = sOSEditTextView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/websearch/widget/SOSEditTextView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SOSEditTextView sOSEditTextView = this.f373276d;
        if (sOSEditTextView.getEditText() != null) {
            sOSEditTextView.getEditText().requestFocus();
            sOSEditTextView.r();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/websearch/widget/SOSEditTextView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
