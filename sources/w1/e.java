package w1;

import android.view.View;
import android.view.autofill.AutofillManager;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e extends AutofillManager.AutofillCallback {

    /* renamed from: a, reason: collision with root package name */
    public static final e f388284a = new e();

    public final void a(a autofill) {
        o.g(autofill, "autofill");
        autofill.f388281c.registerCallback(this);
    }

    public final void b(a autofill) {
        o.g(autofill, "autofill");
        autofill.f388281c.unregisterCallback(this);
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(View view, int i16, int i17) {
        o.g(view, "view");
        super.onAutofillEvent(view, i16, i17);
    }
}
