package f03;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.keyboard.LiteAppNumberKeyboardView;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LiteAppNumberKeyboardView f224864d;

    public m0(LiteAppNumberKeyboardView liteAppNumberKeyboardView) {
        this.f224864d = liteAppNumberKeyboardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/keyboard/LiteAppNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiteAppNumberKeyboardView liteAppNumberKeyboardView = this.f224864d;
        if (liteAppNumberKeyboardView.f135238z == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/lite/keyboard/LiteAppNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i16 = view.getId() == R.id.tenpay_keyboard_0 ? 7 : view.getId() == R.id.tenpay_keyboard_1 ? 8 : view.getId() == R.id.tenpay_keyboard_2 ? 9 : view.getId() == R.id.tenpay_keyboard_3 ? 10 : view.getId() == R.id.tenpay_keyboard_4 ? 11 : view.getId() == R.id.tenpay_keyboard_5 ? 12 : view.getId() == R.id.tenpay_keyboard_6 ? 13 : view.getId() == R.id.tenpay_keyboard_7 ? 14 : view.getId() == R.id.tenpay_keyboard_8 ? 15 : view.getId() == R.id.tenpay_keyboard_9 ? 16 : (view.getId() == R.id.tenpay_keyboard_x && liteAppNumberKeyboardView.f135236x == 2) ? 56 : 0;
        if (i16 == 0) {
            if (view.getId() == R.id.tenpay_keyboard_x && liteAppNumberKeyboardView.f135236x == 1) {
                liteAppNumberKeyboardView.f135238z.sendKeyEvent(new KeyEvent(0L, 0L, 0, 52, 0, 64));
                liteAppNumberKeyboardView.f135238z.sendKeyEvent(new KeyEvent(0L, 0L, 1, 52, 0, 64));
                str = "(Landroid/view/View;)V";
            }
            ie0.a.h(this, "com/tencent/mm/plugin/lite/keyboard/LiteAppNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", str);
        }
        liteAppNumberKeyboardView.f135238z.sendKeyEvent(new KeyEvent(0, i16));
        liteAppNumberKeyboardView.f135238z.sendKeyEvent(new KeyEvent(1, i16));
        str = "(Landroid/view/View;)V";
        ie0.a.h(this, "com/tencent/mm/plugin/lite/keyboard/LiteAppNumberKeyboardView$2", "android/view/View$OnClickListener", "onClick", str);
    }
}
