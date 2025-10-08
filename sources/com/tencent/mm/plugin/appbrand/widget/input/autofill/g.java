package com.tencent.mm.plugin.appbrand.widget.input.autofill;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes12.dex */
public class g implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public boolean f86068d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f86069e;

    public g(k kVar) {
        this.f86069e = kVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z16 = this.f86068d;
        k kVar = this.f86069e;
        if (!z16 || kVar.f86074b.b()) {
            if (!kVar.f86074b.b()) {
                kVar.d();
            }
            kVar.b(editable);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        this.f86068d = this.f86069e.f86074b.b();
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
