package com.tencent.mm.game.report;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.r;

@ve0.a
/* loaded from: classes6.dex */
class j implements com.tencent.mm.ipcinvoker.j {
    private j() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        Bundle bundle = (Bundle) obj;
        k.a(new td0.b(bundle.getInt(k.f64206c), bundle.getString(k.f64207d)));
        rVar.a(null);
    }
}
