package ke1;

import android.widget.EditText;
import android.widget.NumberPicker;

/* loaded from: classes12.dex */
public abstract class b0 {
    public static void a(NumberPicker numberPicker) {
        if (numberPicker == null) {
            return;
        }
        try {
            EditText editText = (EditText) new xn.b(numberPicker, "mInputText", null).a();
            if (editText != null) {
                editText.setEditableFactory(new a0());
            }
        } catch (Exception unused) {
        }
    }
}
