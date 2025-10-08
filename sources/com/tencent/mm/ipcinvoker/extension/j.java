package com.tencent.mm.ipcinvoker.extension;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.v0;

/* loaded from: classes6.dex */
class j implements k0 {
    private j() {
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        XIPCInvoker$WrapperParcelable xIPCInvoker$WrapperParcelable = (XIPCInvoker$WrapperParcelable) obj;
        Object obj2 = xIPCInvoker$WrapperParcelable.f64344e;
        String str = xIPCInvoker$WrapperParcelable.f64343d;
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.XIPCInvoker", "proxy SyncInvoke failed, class is null or nil.", new Object[0]);
            return new XIPCInvoker$WrapperParcelable(null, null);
        }
        k0 k0Var = (k0) v0.b(str, k0.class);
        if (k0Var != null) {
            return new XIPCInvoker$WrapperParcelable(null, k0Var.invoke(obj2));
        }
        af0.c.c("IPC.XIPCInvoker", "proxy SyncInvoke failed, newInstance(%s) return null.", str);
        return new XIPCInvoker$WrapperParcelable(null, null);
    }
}
