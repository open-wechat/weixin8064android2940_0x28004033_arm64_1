package com.tencent.mm.plugin.game.chatroom.ui;

import android.text.Editable;
import android.text.TextWatcher;
import androidx.lifecycle.d1;
import pu2.x;
import wk5.n0;

/* loaded from: classes9.dex */
public final class n implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ x f130449d;

    /* renamed from: e */
    public final /* synthetic */ t f130450e;

    public n(x xVar, t tVar) {
        this.f130449d = xVar;
        this.f130450e = tVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string = n0.q0(String.valueOf(editable)).toString();
        boolean z16 = string.length() == 0;
        x xVar = this.f130449d;
        if (z16 || !(!n0.K(string))) {
            fu2.b bVar = (fu2.b) xVar.f330780d.getValue();
            if (bVar != null) {
                q.a(q.f130453a, bVar, this.f130450e, false);
                return;
            }
            return;
        }
        xVar.getClass();
        String str = xVar.f330782f;
        if (str != null) {
            kotlinx.coroutines.l.d(d1.a(xVar), (th5.l) xVar.f330787n.getValue(), null, new pu2.v(xVar, string, str, null), 2, null);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
