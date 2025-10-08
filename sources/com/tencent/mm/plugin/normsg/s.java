package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes11.dex */
class s implements com.tencent.mm.ipcinvoker.j {
    private s() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        try {
            u.f143590f.post(new r(this, (Bundle) obj));
        } catch (Throwable th6) {
            m2.j("MicroMsg.NormsgSourceImpl", "run wkat failed:%s", th6.toString());
        }
    }
}
