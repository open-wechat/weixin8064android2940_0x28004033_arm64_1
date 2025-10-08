package ub4;

import android.text.Editable;
import android.text.TextWatcher;
import wq4.vp;

/* loaded from: classes7.dex */
public final class u implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public int f371982d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f371983e;

    public u(x xVar) {
        this.f371983e = xVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (editable != null) {
            vp vpVar = (vp) this.f371983e.f371991e.get(this.f371982d);
            byte[] bytes = editable.toString().getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            vpVar.f412712d = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
