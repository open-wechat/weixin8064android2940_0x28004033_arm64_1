package com.tencent.mm.feature.avatar;

import android.os.Looper;
import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.Metadata;
import rd5.t0;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "data", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class i<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {
    static {
        new i();
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.AnyProcessAvatarAttacher", "invoke#IPCSyncInvokeTask, username is empty", null);
            return new IPCString("");
        }
        r rVar = r.f62074a;
        h hVar = new h(null, 1, null);
        g gVarA = rVar.a(str, hVar);
        m2.j("MicroMsg.AnyProcessAvatarAttacher", "getAvatarPathMainProcess, dispatchResult: " + gVarA, null);
        if (g.f62054e == gVarA) {
            if (d3.E4(str)) {
                m2.j("MicroMsg.AnyProcessAvatarAttacher", "getAvatarPathMainProcess, " + str + " is chat room, do not need to fetch hd avatar", null);
            } else if (Looper.myLooper() != null) {
                ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
                com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
                l0Var.a(str, new n(l0Var));
            } else {
                ((t0) t0.f344539d).B(new m(str));
            }
        }
        return new IPCString(hVar.f62057a);
    }
}
