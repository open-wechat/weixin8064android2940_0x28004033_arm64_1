package ap2;

import android.text.Editable;
import android.text.TextWatcher;
import java.util.List;
import ph5.n0;

/* loaded from: classes6.dex */
public final class v implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ w f8564d;

    public v(w wVar) {
        this.f8564d = wVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        List list = this.f8564d.f8566e;
        kotlin.jvm.internal.o.f(list, "access$getDataList$p(...)");
        r rVar = (r) n0.X(list);
        s sVar = rVar != null ? rVar.f8557b : null;
        if (sVar == null) {
            return;
        }
        sVar.f8561c = wk5.n0.q0(String.valueOf(editable)).toString();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
