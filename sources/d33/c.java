package d33;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import l23.a0;
import l23.b0;
import l23.x;
import qo4.m1;
import xp4.n3;

/* loaded from: classes.dex */
public final class c extends b0 {
    @Override // l23.c0
    public String f() {
        return "addContact";
    }

    @Override // l23.b0
    public void s(a0 data) {
        Activity activityB;
        kotlin.jvm.internal.o.g(data, "data");
        ((tk0.a0) ((tk0.r) n0.c(tk0.r.class))).aa(tk0.t.f365132i);
        int iOptInt = data.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String strOptString = data.optString(d4.COL_USERNAME);
        if (x8.K0(strOptString)) {
            m2.j("MicroMsg.MBJsApiAddContact", "username nil", null);
            r().invoke(i(x.f295370d));
            return;
        }
        qo4.a aVar = new qo4.a();
        aVar.f338459g = true;
        m1 m1Var = (m1) n0.c(m1.class);
        l23.e eVar = this.f295323a;
        n3 n3VarAa = ((xp4.p) m1Var).aa(eVar != null ? eVar.B() : null, strOptString, iOptInt, new b(this), aVar);
        l23.e eVar2 = this.f295323a;
        if (eVar2 == null || (activityB = eVar2.B()) == null) {
            return;
        }
        activityB.runOnUiThread(new a(n3VarAa));
    }
}
