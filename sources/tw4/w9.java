package tw4;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.ui.base.WeAgreementCheckBox;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class w9 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeAgreementCheckBox f367862d;

    public w9(WeAgreementCheckBox weAgreementCheckBox) {
        this.f367862d = weAgreementCheckBox;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/WeAgreementCheckBox$initListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (motionEvent.getAction() == 1) {
            WeAgreementCheckBox weAgreementCheckBox = this.f367862d;
            TextView textViewB = weAgreementCheckBox.getBinding().b();
            kotlin.jvm.internal.o.f(textViewB, "getTvText(...)");
            if (!weAgreementCheckBox.c(textViewB, motionEvent)) {
                weAgreementCheckBox.getBinding().a().toggle();
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/ui/base/WeAgreementCheckBox$initListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
