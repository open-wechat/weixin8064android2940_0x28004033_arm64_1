package com.tencent.mm.plugin.wepkg.model;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class t0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCString f178255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f178256e;

    public t0(u0 u0Var, IPCString iPCString, com.tencent.mm.ipcinvoker.r rVar) {
        this.f178255d = iPCString;
        this.f178256e = rVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        WepkgVersion wepkgVersionE = o0.e(this.f178255d.f64406d);
        if (wepkgVersionE == null) {
            m2.e("MicroMsg.Wepkg.WepkgUpdater", "updateLiteApp, wepkgVersion is null", null);
            this.f178256e.a(new IPCBoolean(false));
            return;
        }
        if (x8.K0(wepkgVersionE.f178161g)) {
            m2.e("MicroMsg.Wepkg.WepkgUpdater", "pkgPath is null", null);
            this.f178256e.a(new IPCBoolean(false));
            return;
        }
        r6 r6Var = new r6(wepkgVersionE.f178161g);
        if (!r6Var.m()) {
            m2.e("MicroMsg.Wepkg.WepkgUpdater", "file not exists", null);
            this.f178256e.a(new IPCBoolean(false));
            return;
        }
        o oVar = new o(r6Var);
        if (!oVar.f178231b) {
            this.f178256e.a(new IPCBoolean(false));
            return;
        }
        Iterator it = oVar.c().iterator();
        while (it.hasNext()) {
            j.a((k) it.next());
        }
        this.f178256e.a(new IPCBoolean(true));
    }
}
