package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;
import android.view.inputmethod.BaseInputConnection;

/* loaded from: classes12.dex */
public final class n extends e4 {

    /* renamed from: d, reason: collision with root package name */
    public final String f86285d;

    /* renamed from: e, reason: collision with root package name */
    public final BaseInputConnection f86286e;

    public n(String str, BaseInputConnection baseInputConnection) {
        super(null);
        this.f86285d = str;
        this.f86286e = baseInputConnection;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.u4
    public String a() {
        Editable editable;
        BaseInputConnection baseInputConnection = this.f86286e;
        if (baseInputConnection == null || (editable = baseInputConnection.getEditable()) == null) {
            return null;
        }
        return editable.toString();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.u4
    public String getInputType() {
        return this.f86285d;
    }
}
