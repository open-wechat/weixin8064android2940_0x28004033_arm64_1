package dw4;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class v0 extends View.AccessibilityDelegate {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f216915a;

    public v0() {
        this.f216915a = false;
        this.f216915a = b.f216875a.h();
    }

    @Override // android.view.View.AccessibilityDelegate
    public void sendAccessibilityEvent(View view, int i16) {
        CharSequence contentDescription;
        c cVar = b.f216875a;
        if (cVar.g(true)) {
            boolean z16 = this.f216915a;
            m2.j("MicroMsg.MMSecureAccessibilityAndroidRDelegate", "shouldSpeakPassWord: %s, sendAccessibilityEvent eventType:%s", Boolean.valueOf(z16), Integer.valueOf(i16));
            if (i16 == 32768) {
                super.sendAccessibilityEvent(view, i16);
                return;
            }
            if (!z16) {
                if (view != null) {
                    if (i16 == 128 || i16 == 1) {
                        cVar.e(view);
                        return;
                    }
                    return;
                }
                return;
            }
            if (view != null) {
                if (i16 == 128 || i16 == 1) {
                    if (view instanceof EditText) {
                        EditText editText = (EditText) view;
                        contentDescription = !x8.J0(editText.getText()) ? editText.getText() : !x8.J0(editText.getContentDescription()) ? editText.getContentDescription() : editText.getHint() != null ? editText.getHint() : null;
                    } else {
                        contentDescription = ((view instanceof TextView) && x8.J0(view.getContentDescription())) ? ((TextView) view).getText() : view.getContentDescription();
                    }
                    if (x8.J0(contentDescription)) {
                        return;
                    }
                    cVar.i(view, contentDescription.toString());
                }
            }
        }
    }
}
