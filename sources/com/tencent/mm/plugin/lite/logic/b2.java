package com.tencent.mm.plugin.lite.logic;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
final class b2 implements com.tencent.mm.ipcinvoker.j {
    private b2() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("shortAppId");
        String string2 = bundle.getString("type");
        String string3 = bundle.getString("param");
        long j16 = bundle.getLong("timeout");
        if (j16 <= 0) {
            j16 = 20000;
        }
        bundle.getInt("from");
        bundle.getBoolean("syncCheckUpdate");
        z0.r().p();
        if (!string2.equals("game")) {
            rVar.a(new IPCBoolean(false));
            return;
        }
        ec0.g gVar = (ec0.g) bv4.n0.c(ec0.g.class);
        a2 a2Var = new a2(this, rVar);
        dc0.v vVar = (dc0.v) gVar;
        vVar.getClass();
        cm4.d0.b(string3, string, j16 / 1000, true, new dc0.u(vVar, a2Var));
    }
}
