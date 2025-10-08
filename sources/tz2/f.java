package tz2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.label.ui.widget.InputClearablePreference;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class f implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ InputClearablePreference f368269d;

    public f(InputClearablePreference inputClearablePreference) {
        this.f368269d = inputClearablePreference;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/label/ui/widget/InputClearablePreference$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        MMEditText mMEditText = this.f368269d.R;
        if (mMEditText != null) {
            mMEditText.clearFocus();
        }
        ie0.a.i(false, this, "com/tencent/mm/plugin/label/ui/widget/InputClearablePreference$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
