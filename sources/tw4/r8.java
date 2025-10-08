package tw4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.ui.base.MMVisiblePasswordEditText;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class r8 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMVisiblePasswordEditText f367784d;

    public r8(MMVisiblePasswordEditText mMVisiblePasswordEditText) {
        this.f367784d = mMVisiblePasswordEditText;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/MMVisiblePasswordEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMVisiblePasswordEditText mMVisiblePasswordEditText = this.f367784d;
        if (mMVisiblePasswordEditText.getCompoundDrawables()[2] == null) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMVisiblePasswordEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getAction() != 1) {
            ie0.a.i(false, this, "com/tencent/mm/ui/base/MMVisiblePasswordEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
            return false;
        }
        if (motionEvent.getX() > (mMVisiblePasswordEditText.getWidth() - mMVisiblePasswordEditText.getPaddingRight()) - mMVisiblePasswordEditText.f186040d.getIntrinsicWidth()) {
            mMVisiblePasswordEditText.f186042f = !mMVisiblePasswordEditText.f186042f;
            mMVisiblePasswordEditText.b();
        }
        ie0.a.i(false, this, "com/tencent/mm/ui/base/MMVisiblePasswordEditText$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
