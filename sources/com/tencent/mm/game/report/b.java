package com.tencent.mm.game.report;

import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.ipcinvoker.r;
import java.io.UnsupportedEncodingException;

@ve0.a
/* loaded from: classes6.dex */
class b implements com.tencent.mm.ipcinvoker.j {
    private b() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) throws UnsupportedEncodingException {
        c.f((GameWebPerformanceInfo) obj);
        if (rVar != null) {
            rVar.a(null);
        }
    }
}
