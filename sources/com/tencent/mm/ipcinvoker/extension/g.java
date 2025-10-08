package com.tencent.mm.ipcinvoker.extension;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.v0;

/* loaded from: classes6.dex */
class g implements com.tencent.mm.ipcinvoker.j {
    private g() {
    }

    public /* synthetic */ g(f fVar) {
        this();
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        XIPCInvoker$WrapperParcelable xIPCInvoker$WrapperParcelable = (XIPCInvoker$WrapperParcelable) obj;
        Object obj2 = xIPCInvoker$WrapperParcelable.f64344e;
        String str = xIPCInvoker$WrapperParcelable.f64343d;
        if (str == null || str.length() == 0) {
            af0.c.a("IPC.IPCAsyncInvokeTaskProxy", "proxy AsyncInvoke failed, class is null or nil.", new Object[0]);
            return;
        }
        com.tencent.mm.ipcinvoker.j jVar = (com.tencent.mm.ipcinvoker.j) v0.b(str, com.tencent.mm.ipcinvoker.j.class);
        if (jVar == null) {
            af0.c.c("IPC.IPCAsyncInvokeTaskProxy", "proxy AsyncInvoke failed, newInstance(%s) return null.", str);
        } else {
            jVar.invoke(obj2, new i(rVar));
        }
    }
}
