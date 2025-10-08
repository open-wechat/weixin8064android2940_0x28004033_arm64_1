package te2;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes.dex */
public final class b3 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ c3 f363876d;

    /* renamed from: e */
    public final /* synthetic */ u2 f363877e;

    public b3(c3 c3Var, u2 u2Var) {
        this.f363876d = c3Var;
        this.f363877e = u2Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        c3 c3Var = this.f363876d;
        Object obj = c3Var.v().get(this.f363877e.getAdapterPosition());
        kotlin.jvm.internal.o.f(obj, "get(...)");
        t2 t2Var = (t2) obj;
        Integer numG = wk5.h0.g(p06.toString());
        int iIntValue = numG != null ? numG.intValue() : 0;
        if (t2Var.f364071c.getInteger(1) != iIntValue) {
            t2Var.f364071c.set(1, Integer.valueOf(iIntValue));
            di5.a aVar = c3Var.f363887e;
            if (aVar != null) {
                aVar.invoke();
            }
            c3Var.notifyDataSetChanged();
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
