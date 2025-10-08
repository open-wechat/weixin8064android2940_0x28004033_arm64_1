package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import vn.v1;

/* loaded from: classes10.dex */
public class f implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        String str;
        if (h.f80875c) {
            m2.j("MicroMsg.Record.AppBrandRecordClientService", "update device info done!", null);
            return;
        }
        m2.j("MicroMsg.Record.AppBrandRecordClientService", "to do update device info!", null);
        h.f80875c = true;
        IPCString iPCString = (IPCString) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, null, g.class);
        if (iPCString == null || (str = iPCString.f64406d) == null) {
            return;
        }
        v1.a(str);
        m2.j("MicroMsg.Record.AppBrandRecordClientService", "update device info success!", null);
    }
}
