package com.tencent.mm.plugin.appbrand.widget.input;

import android.widget.EditText;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class u1 extends a45.f {
    public static u1 g(EditText editText) {
        return new u1(new WeakReference(editText));
    }

    @Override // a45.f
    public com.tencent.mm.ui.tools.q3 f(int i16, com.tencent.mm.ui.tools.o3 o3Var) {
        return new t1(this, i16, o3Var);
    }
}
