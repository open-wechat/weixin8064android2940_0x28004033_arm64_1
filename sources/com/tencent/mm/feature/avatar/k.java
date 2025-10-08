package com.tencent.mm.feature.avatar;

import android.os.Looper;
import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import kotlin.Metadata;
import rd5.t0;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0004\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00000\u0000\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCString;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class k<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public static final k f62062d = new k();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str == null || str.length() == 0) {
            m2.j("MicroMsg.AnyProcessAvatarAttacher", "invoke#IPCAsyncInvokeTask, username is empty", null);
            rVar.a(new IPCString(""));
            return;
        }
        r rVar2 = r.f62074a;
        j jVar = new j(rVar);
        if (((wf1.p) ((rt.b0) n0.c(rt.b0.class))).Ia(str)) {
            m2.j("MicroMsg.AnyProcessAvatarAttacher", "getAvatarPathMainProcessAsync, " + str + " use new avatar loader", null);
            LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
            if (lifecycleScope != null) {
                us4.i.d(lifecycleScope, null, new o(str, jVar, null), 1, null);
                return;
            }
            return;
        }
        h hVar = new h(null, 1, null);
        g gVarA = rVar2.a(str, hVar);
        jVar.invoke(hVar.f62057a);
        m2.j("MicroMsg.AnyProcessAvatarAttacher", "getAvatarPathMainProcessAsync, dispatchResult: " + gVarA, null);
        if (g.f62054e == gVarA) {
            if (d3.E4(str)) {
                m2.j("MicroMsg.AnyProcessAvatarAttacher", "getAvatarPathMainProcessAsync, " + str + " is chat room, do not need to fetch hd avatar", null);
                return;
            }
            if (Looper.myLooper() == null) {
                ((t0) t0.f344539d).B(new p(str));
                return;
            }
            ((w) ((rt.a0) n0.c(rt.a0.class))).getClass();
            com.tencent.mm.modelavatar.l0 l0Var = new com.tencent.mm.modelavatar.l0();
            l0Var.a(str, new q(l0Var));
        }
    }
}
