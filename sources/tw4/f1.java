package tw4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.MMAutoCompleteTextView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MMAutoCompleteTextView f367620d;

    public f1(MMAutoCompleteTextView mMAutoCompleteTextView) {
        this.f367620d = mMAutoCompleteTextView;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMAutoCompleteTextView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMAutoCompleteTextView mMAutoCompleteTextView = this.f367620d;
        if (mMAutoCompleteTextView.getCompoundDrawables()[2] == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMAutoCompleteTextView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMAutoCompleteTextView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getX() > (mMAutoCompleteTextView.getWidth() - mMAutoCompleteTextView.getPaddingRight()) - mMAutoCompleteTextView.f185708d.getIntrinsicWidth()) {
            mMAutoCompleteTextView.setText("");
            mMAutoCompleteTextView.setCompoundDrawables(mMAutoCompleteTextView.getCompoundDrawables()[0], mMAutoCompleteTextView.getCompoundDrawables()[1], null, mMAutoCompleteTextView.getCompoundDrawables()[3]);
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/MMAutoCompleteTextView$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
