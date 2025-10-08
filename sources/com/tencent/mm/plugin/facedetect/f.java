package com.tencent.mm.plugin.facedetect;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class f implements e65.e {
    public f(e eVar) {
    }

    @Override // e65.e
    public void a(Object obj) {
        h65.b bVar = (h65.b) obj;
        if (bVar == null) {
            m2.e("MicroMsg.PluginFace", "hy: null in on interrupt", null);
            return;
        }
        int iJ1 = x8.j1((Integer) bVar.a(0), -1);
        String str = (String) bVar.a(1);
        if (str == null) {
            str = Platform.UNKNOWN;
        }
        m2.e("MicroMsg.PluginFace", "hy: onInterrupt errCode: %d, errMsg: %s", Integer.valueOf(iJ1), str);
    }
}
