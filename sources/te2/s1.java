package te2;

import android.content.res.Resources;
import android.text.Editable;
import android.widget.EditText;

/* loaded from: classes6.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f364061d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(o2 o2Var) {
        super(0);
        this.f364061d = o2Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        String string;
        Editable text;
        o2 o2Var = this.f364061d;
        EditText editText = o2Var.f364004o;
        if (editText == null || (text = editText.getText()) == null || (string = text.toString()) == null) {
            string = "";
        }
        f fVar = o2Var.f363997f;
        if (fVar != null) {
            x0 x0Var = (x0) fVar;
            x0Var.f364112m = j42.k.b(string);
            x0Var.f(x0Var.f364110h, false);
        }
        return oh5.f0.f319900a;
    }
}
