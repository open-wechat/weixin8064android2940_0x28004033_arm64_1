package w1;

import android.view.View;
import android.view.autofill.AutofillManager;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public final View f388279a;

    /* renamed from: b, reason: collision with root package name */
    public final f f388280b;

    /* renamed from: c, reason: collision with root package name */
    public final AutofillManager f388281c;

    public a(View view, f autofillTree) {
        o.g(view, "view");
        o.g(autofillTree, "autofillTree");
        this.f388279a = view;
        this.f388280b = autofillTree;
        AutofillManager autofillManager = (AutofillManager) view.getContext().getSystemService(AutofillManager.class);
        if (autofillManager == null) {
            throw new IllegalStateException("Autofill service could not be located.".toString());
        }
        this.f388281c = autofillManager;
        view.setImportantForAutofill(1);
    }
}
