package ap2;

import android.text.Editable;
import android.text.TextWatcher;
import wk5.n0;

/* loaded from: classes6.dex */
public final class a implements TextWatcher {

    /* renamed from: d */
    public int f8486d = -1;

    /* renamed from: e */
    public final /* synthetic */ w f8487e;

    public a(w wVar) {
        this.f8487e = wVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int i16 = this.f8486d;
        w wVar = this.f8487e;
        if (i16 != -1) {
            r rVar = (r) wVar.f8566e.get(i16);
            String string = n0.q0(String.valueOf(editable)).toString();
            rVar.getClass();
            kotlin.jvm.internal.o.g(string, "<set-?>");
            rVar.f8556a = string;
        }
        wVar.v();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
