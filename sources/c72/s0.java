package c72;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* loaded from: classes13.dex */
public final class s0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y0 f20156d;

    /* renamed from: e */
    public final /* synthetic */ EditText f20157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(y0 y0Var, EditText editText) {
        super(0);
        this.f20156d = y0Var;
        this.f20157e = editText;
    }

    @Override // di5.a
    public Object invoke() {
        String string;
        Editable text;
        Editable text2;
        y0 y0Var = this.f20156d;
        View view = y0Var.f20200h;
        EditText editText = this.f20157e;
        if (view != null) {
            String string2 = (editText == null || (text2 = editText.getText()) == null) ? null : text2.toString();
            view.setEnabled(!(string2 == null || string2.length() == 0));
        }
        y0.e(editText, y0Var);
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        ld2.u.p(y0Var.f20193a, null, null, new x0(y0Var, string, null), 3, null);
        return oh5.f0.f319900a;
    }
}
