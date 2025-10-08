package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;

/* loaded from: classes8.dex */
public final class l extends e4 {

    /* renamed from: d, reason: collision with root package name */
    public final String f86268d;

    /* renamed from: e, reason: collision with root package name */
    public final o4 f86269e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(String str, o4 inputComponent) {
        super(Integer.valueOf(inputComponent.e()));
        kotlin.jvm.internal.o.g(inputComponent, "inputComponent");
        this.f86268d = str;
        this.f86269e = inputComponent;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.u4
    public String a() {
        Editable editableCurrentValue = this.f86269e.currentValue();
        if (editableCurrentValue != null) {
            return editableCurrentValue.toString();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.u4
    public String getInputType() {
        return this.f86268d;
    }
}
