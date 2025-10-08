package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public abstract class s {
    public static final String a(int i16, int i17) {
        if (a3.q()) {
            return p.c().b(i16, i17);
        }
        try {
            IPCString iPCString = (IPCString) df0.a.d(new CheckResUpdateIPCUtils$QueryArgs(i16, i17), r.f179335a);
            if (iPCString != null) {
                return iPCString.f64406d;
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.CheckResUpdateIPCUtils", "getCachedFilePath(" + i16 + ',' + i17 + "), get exception:" + e16, null);
        }
        return null;
    }
}
