package com.tencent.luggage.game.jsapi.keyboard;

import android.text.Editable;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.widget.input.l5;
import y45.b2;

/* loaded from: classes12.dex */
public class l extends b2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f28761d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f28762e;

    public l(r rVar, t8 t8Var) {
        this.f28762e = rVar;
        this.f28761d = t8Var;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (l5.d(editable)) {
            return;
        }
        this.f28762e.f28781g.x(editable.toString(), this.f28761d);
    }
}
