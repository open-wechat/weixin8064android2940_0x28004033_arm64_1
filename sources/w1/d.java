package w1;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f388283a = new d();

    public final AutofillId a(ViewStructure structure) {
        o.g(structure, "structure");
        return structure.getAutofillId();
    }

    public final boolean b(AutofillValue value) {
        o.g(value, "value");
        return value.isDate();
    }

    public final boolean c(AutofillValue value) {
        o.g(value, "value");
        return value.isList();
    }

    public final boolean d(AutofillValue value) {
        o.g(value, "value");
        return value.isText();
    }

    public final boolean e(AutofillValue value) {
        o.g(value, "value");
        return value.isToggle();
    }

    public final void f(ViewStructure structure, String[] hints) {
        o.g(structure, "structure");
        o.g(hints, "hints");
        structure.setAutofillHints(hints);
    }

    public final void g(ViewStructure structure, AutofillId parent, int i16) {
        o.g(structure, "structure");
        o.g(parent, "parent");
        structure.setAutofillId(parent, i16);
    }

    public final void h(ViewStructure structure, int i16) {
        o.g(structure, "structure");
        structure.setAutofillType(i16);
    }

    public final CharSequence i(AutofillValue value) {
        o.g(value, "value");
        CharSequence textValue = value.getTextValue();
        o.f(textValue, "value.textValue");
        return textValue;
    }
}
