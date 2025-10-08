package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;

/* loaded from: classes12.dex */
public class y3 extends Editable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d4 f86462a;

    public y3(d4 d4Var) {
        this.f86462a = d4Var;
    }

    @Override // android.text.Editable.Factory
    public Editable newEditable(CharSequence charSequence) {
        return this.f86462a.s(super.newEditable(charSequence));
    }
}
