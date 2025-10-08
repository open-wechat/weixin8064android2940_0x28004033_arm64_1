package y45;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.widget.MMClearEditText;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m0 implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ MMClearEditText f429881d;

    public m0(MMClearEditText mMClearEditText) {
        this.f429881d = mMClearEditText;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/widget/MMClearEditText$mOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMClearEditText mMClearEditText = this.f429881d;
        if (mMClearEditText.getCompoundDrawables()[2] == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/MMClearEditText$mOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/ui/widget/MMClearEditText$mOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getX() > (mMClearEditText.getWidth() - mMClearEditText.getPaddingRight()) - mMClearEditText.getImgX().getIntrinsicWidth()) {
            mMClearEditText.setText("");
            mMClearEditText.setCompoundDrawables(mMClearEditText.getCompoundDrawables()[0], mMClearEditText.getCompoundDrawables()[1], null, mMClearEditText.getCompoundDrawables()[3]);
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/widget/MMClearEditText$mOnTouchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
