package com.tencent.mm.plugin.appbrand.jsapi.appdownload;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.ipc.MMToClientEvent;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class i extends com.tencent.mm.plugin.appbrand.jsapi.n0 {
    public static final int CTRL_INDEX = 662;
    public static final String NAME = "onDownloadAppStateChangeForNative";

    /* renamed from: m, reason: collision with root package name */
    public static final HashMap f74497m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public static final Set f74498n = new HashSet();

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.ipc.i0 f74499i;

    public i(t8 t8Var) {
        e eVar = new e(this, t8Var);
        this.f74499i = eVar;
        MMToClientEvent.x(t8Var.getAppId(), eVar);
        t8Var.getRuntime().M.a(new f(this, t8Var));
    }

    public static void x(t8 t8Var, i iVar) {
        f74497m.put(t8Var.getAppId(), iVar);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, new IPCString(t8Var.getAppId()), g.class, null);
    }

    public static void y(AppBrandDownloadState appBrandDownloadState) {
        Iterator it = ((HashSet) f74498n).iterator();
        while (it.hasNext()) {
            com.tencent.mm.plugin.appbrand.ipc.j0.b((String) it.next(), appBrandDownloadState);
        }
    }
}
