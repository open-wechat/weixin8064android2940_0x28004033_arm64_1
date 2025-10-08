package com.tencent.mm.model.gdpr;

import com.tencent.mm.ipcinvoker.extension.l;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public abstract class g {
    public static boolean a() {
        boolean zQ = a3.q();
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (zQ) {
            return new f(null).invoke(iPCVoid).f64400d;
        }
        IPCBoolean iPCBoolean = (IPCBoolean) l.b(z9.f182649a, iPCVoid, f.class);
        return iPCBoolean != null && iPCBoolean.f64400d;
    }
}
