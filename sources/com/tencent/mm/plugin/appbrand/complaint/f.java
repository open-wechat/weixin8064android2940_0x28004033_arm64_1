package com.tencent.mm.plugin.appbrand.complaint;

import bv4.w;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.LinkedHashSet;
import java.util.Set;
import wk5.i0;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes6.dex */
public final class f extends w implements s {

    /* renamed from: d, reason: collision with root package name */
    public static final f f72761d = new f();

    /* renamed from: e, reason: collision with root package name */
    public static final Set f72762e = new LinkedHashSet();

    /* renamed from: f, reason: collision with root package name */
    public static final String f72763f;

    static {
        r6 r6Var;
        try {
            r6Var = r6.j(a3.f181960a.getExternalCacheDir());
        } catch (Exception unused) {
            r6Var = null;
        }
        if (r6Var == null) {
            r6Var = new r6(a3.f181960a.getCacheDir());
        }
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        if (!i0.l(strO, "/", false)) {
            strO = strO.concat("/");
        }
        String str = strO + "wxacomplaint";
        if (w6.v(str)) {
            f72763f = str;
        }
    }

    public void aa() {
        d0.d(z9.f182649a, new IPCVoid(), d.f72759d.getClass(), null);
    }

    public void da(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        d0.d(z9.f182649a, new IPCString(path), e.f72760d.getClass(), null);
    }
}
