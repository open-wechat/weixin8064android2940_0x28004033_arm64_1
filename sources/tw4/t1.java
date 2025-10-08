package tw4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class t1 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MMClearEditText f367799d;

    public t1(MMClearEditText mMClearEditText) {
        this.f367799d = mMClearEditText;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMClearEditText$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMClearEditText mMClearEditText = this.f367799d;
        if (mMClearEditText.getCompoundDrawables()[2] == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMClearEditText$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMClearEditText$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getX() > (mMClearEditText.getWidth() - mMClearEditText.getPaddingRight()) - mMClearEditText.f185724e.getIntrinsicWidth()) {
            mMClearEditText.setText("");
            mMClearEditText.d();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/MMClearEditText$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
