package ee1;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.numberpad.BaseNumberKeyboardView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseNumberKeyboardView f220586d;

    public a(BaseNumberKeyboardView baseNumberKeyboardView) {
        this.f220586d = baseNumberKeyboardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/input/numberpad/BaseNumberKeyboardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        BaseNumberKeyboardView baseNumberKeyboardView = this.f220586d;
        if (baseNumberKeyboardView.f86313u == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/numberpad/BaseNumberKeyboardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view.getId() != R.id.tenpay_keyboard_x) {
            int i16 = view.getId() == R.id.tenpay_keyboard_1 ? 8 : view.getId() == R.id.tenpay_keyboard_2 ? 9 : view.getId() == R.id.tenpay_keyboard_3 ? 10 : view.getId() == R.id.tenpay_keyboard_4 ? 11 : view.getId() == R.id.tenpay_keyboard_5 ? 12 : view.getId() == R.id.tenpay_keyboard_6 ? 13 : view.getId() == R.id.tenpay_keyboard_7 ? 14 : view.getId() == R.id.tenpay_keyboard_8 ? 15 : view.getId() == R.id.tenpay_keyboard_9 ? 16 : view.getId() == R.id.tenpay_keyboard_0 ? 7 : view.getId() == R.id.tenpay_keyboard_d ? 67 : 0;
            baseNumberKeyboardView.f86313u.dispatchKeyEvent(new KeyEvent(0, i16));
            baseNumberKeyboardView.f86313u.dispatchKeyEvent(new KeyEvent(1, i16));
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/numberpad/BaseNumberKeyboardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i17 = baseNumberKeyboardView.f86300e;
        if (i17 == 1) {
            baseNumberKeyboardView.f86313u.dispatchKeyEvent(new KeyEvent(0, 59));
            baseNumberKeyboardView.f86313u.dispatchKeyEvent(new KeyEvent(0, 52));
            baseNumberKeyboardView.f86313u.dispatchKeyEvent(new KeyEvent(1, 59));
        } else if (i17 == 2) {
            baseNumberKeyboardView.f86313u.dispatchKeyEvent(new KeyEvent(0, 56));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/input/numberpad/BaseNumberKeyboardView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
