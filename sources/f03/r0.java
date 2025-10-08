package f03;

import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.keyboard.LiteAppPayKeyboardView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppPayKeyboardView f224890d;

    public r0(LiteAppPayKeyboardView liteAppPayKeyboardView) {
        this.f224890d = liteAppPayKeyboardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/lite/keyboard/LiteAppPayKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LiteAppPayKeyboardView liteAppPayKeyboardView = this.f224890d;
        if (liteAppPayKeyboardView.f135258y == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/lite/keyboard/LiteAppPayKeyboardView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i16 = view.getId() == R.id.keyboard_0 ? 7 : view.getId() == R.id.keyboard_1 ? 8 : view.getId() == R.id.keyboard_2 ? 9 : view.getId() == R.id.keyboard_3 ? 10 : view.getId() == R.id.keyboard_4 ? 11 : view.getId() == R.id.keyboard_5 ? 12 : view.getId() == R.id.keyboard_6 ? 13 : view.getId() == R.id.keyboard_7 ? 14 : view.getId() == R.id.keyboard_8 ? 15 : view.getId() == R.id.keyboard_9 ? 16 : view.getId() == R.id.keyboard_del ? 67 : view.getId() == R.id.keyboard_dot ? liteAppPayKeyboardView.f135257x == 1 ? 52 : 56 : view.getId() == R.id.keyboard_action ? 66 : 0;
        boolean z16 = x8.f182599a;
        if (!(i16 == 0)) {
            view.performHapticFeedback(0, 2);
        }
        if (liteAppPayKeyboardView.f135257x == 1 && i16 == 52) {
            str = "(Landroid/view/View;)V";
            liteAppPayKeyboardView.f135258y.sendKeyEvent(new KeyEvent(0L, 0L, 0, 52, 0, 64));
            liteAppPayKeyboardView.f135258y.sendKeyEvent(new KeyEvent(0L, 0L, 1, 52, 0, 64));
        } else {
            str = "(Landroid/view/View;)V";
            liteAppPayKeyboardView.f135258y.sendKeyEvent(new KeyEvent(0, i16));
            liteAppPayKeyboardView.f135258y.sendKeyEvent(new KeyEvent(1, i16));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/lite/keyboard/LiteAppPayKeyboardView$2", "android/view/View$OnClickListener", "onClick", str);
    }
}
