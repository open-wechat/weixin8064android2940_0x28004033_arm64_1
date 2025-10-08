package com.tencent.mm.plugin.topstory.ui.webview;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;

@ve0.a
/* loaded from: classes6.dex */
class n0 implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String strA = sj1.g0.a(((IPCString) obj).f64406d);
        if (x8.K0(strA)) {
            strA = "";
        }
        return new IPCString(strA);
    }
}
