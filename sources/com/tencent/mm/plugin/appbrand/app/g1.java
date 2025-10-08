package com.tencent.mm.plugin.appbrand.app;

import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;

@cv4.b
/* loaded from: classes8.dex */
public final class g1 extends bv4.w implements ie.i {
    @Override // ie.i
    public Drawable i7() {
        return com.tencent.mm.sdk.platformtools.a3.f181960a.getDrawable(R.drawable.bhm);
    }

    @Override // ie.i
    public void y1(ie.h callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, IPCVoid.f64407d, d1.class, new f1(this, callback));
    }

    @Override // ie.i
    public String zg() {
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(com.tencent.mm.sdk.platformtools.z9.f182649a, IPCVoid.f64407d, e1.class);
        if (iPCString != null) {
            return iPCString.f64406d;
        }
        return null;
    }
}
