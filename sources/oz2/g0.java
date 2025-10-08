package oz2;

import android.widget.EditText;
import com.tencent.mm.plugin.label.ui.ContactEditLabel;

/* loaded from: classes7.dex */
public final class g0 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactEditLabel f323312d;

    public g0(ContactEditLabel contactEditLabel) {
        this.f323312d = contactEditLabel;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        ContactEditLabel contactEditLabel = this.f323312d;
        EditText editText = contactEditLabel.E;
        if (editText == null) {
            kotlin.jvm.internal.o.o("searchET");
            throw null;
        }
        String query = editText.getText().toString();
        y yVar = contactEditLabel.B;
        if (yVar == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        kotlin.jvm.internal.o.g(query, "query");
        if (!wk5.i0.n(yVar.f323480q, query, true)) {
            yVar.f323480q = query;
        }
        yVar.s();
        com.tencent.mm.sdk.platformtools.m2.j(yVar.f323482s.f134716e, "query ".concat(query), null);
        return false;
    }
}
