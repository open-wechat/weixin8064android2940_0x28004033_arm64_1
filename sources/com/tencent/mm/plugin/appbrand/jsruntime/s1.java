package com.tencent.mm.plugin.appbrand.jsruntime;

import android.os.Environment;
import android.util.Pair;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.vfs.w6;
import nt0.s7;

/* loaded from: classes.dex */
public final class s1 extends s7 {
    @Override // nt0.s7
    public String a() {
        return "MicroMsg.AppBrand.V8CodeCacheDirectoryTransfer";
    }

    @Override // nt0.s7
    public boolean b(int i16) {
        return !PluginAppBrand.getProcessSharedPrefs().getBoolean("MicroMsg.AppBrand.V8CodeCacheDirectoryTransfer_transfer_finished", false);
    }

    @Override // nt0.s7
    public void c(int i16) {
        IPCString iPCString;
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (!absolutePath.endsWith("/")) {
            absolutePath = absolutePath.concat("/");
        }
        w6.f(absolutePath + "tencent/MicroMsg/wxajscache");
        try {
            iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, IPCVoid.f64407d, t1.class);
        } catch (Exception e16) {
            m2.e("MicroMsg.V8CodeCachePathRetriever", "retrieve ipc ex = %s", e16);
            iPCString = null;
        }
        String str = iPCString == null ? null : iPCString.f64406d;
        if (str != null) {
            String strB = u1.b();
            if (w6.k(str) && !w6.k(strB)) {
                Pair pairA = com.tencent.mm.plugin.appbrand.appstorage.h1.a(str, strB);
                if (!((Boolean) pairA.first).booleanValue()) {
                    m2.e("MicroMsg.AppBrand.V8CodeCacheDirectoryTransfer", "FileMove error: " + pairA.second, null);
                    w6.v(strB);
                    w6.b(str, strB);
                }
            }
            w6.f(str);
        }
        PluginAppBrand.getProcessSharedPrefs().edit().putBoolean("MicroMsg.AppBrand.V8CodeCacheDirectoryTransfer_transfer_finished", true).commit();
    }
}
