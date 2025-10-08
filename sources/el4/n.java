package el4;

import android.content.Context;
import bv4.w;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl4.x;
import dl4.y;
import fl4.v;
import java.util.HashMap;
import lv0.b0;
import r53.i3;
import rg0.j1;
import s53.h0;
import wq4.av3;
import wq4.bv3;

@cv4.b
/* loaded from: classes9.dex */
public class n extends w implements v {
    public n(Context context) {
        new HashMap();
    }

    public boolean aa(String str) {
        jl4.a aVarB = dl4.q.f214902c.b(str);
        StringBuilder sb6 = new StringBuilder("hitExp ");
        sb6.append(str);
        sb6.append(", ");
        sb6.append(aVarB.I0());
        m2.j("LabAppLifeService", sb6.toString(), null);
        return aVarB.I0();
    }

    public boolean da(String str) {
        jl4.a aVarB = dl4.q.f214902c.b(str);
        StringBuilder sb6 = new StringBuilder("isOnline ");
        sb6.append(str);
        sb6.append(", ");
        sb6.append(aVarB.G0());
        m2.j("LabAppLifeService", sb6.toString(), null);
        return aVarB.G0();
    }

    public boolean fa(String str) {
        if (dl4.q.f214902c.b(str).field_Switch == 2) {
            m2.j("LabAppLifeService", "appid %s is open ", str);
            return true;
        }
        m2.j("LabAppLifeService", "appid %s is close", str);
        return false;
    }

    public void ga(String str) {
        jl4.a aVarB = dl4.q.f214902c.b(str);
        x xVar = new x();
        xVar.f214913a = str;
        xVar.f214914b = aVarB.field_expId;
        xVar.f214916d = System.currentTimeMillis();
        xVar.f214915c = 3;
        y.a(xVar);
    }

    public void ma(String str, boolean z16) {
        m2.j("LabAppLifeService", "switchEntry " + str + "," + z16, null);
        dl4.q qVar = dl4.q.f214902c;
        jl4.a aVarB = qVar.b(str);
        int i16 = z16 ? 2 : 1;
        if (aVarB.field_Switch != i16) {
            aVarB.field_Switch = i16;
            qVar.c().update(aVarB, new String[0]);
            bv3 bv3Var = new bv3();
            av3 av3Var = new av3();
            av3Var.f395121d = aVarB.field_bItemFromXExpt == 1 ? 0 : x8.D1(aVarB.field_expId, 0);
            av3Var.f395122e = aVarB.field_LabsAppId;
            av3Var.f395123f = aVarB.field_Switch != 2 ? 2 : 1;
            bv3Var.f395941d.add(av3Var);
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(207, bv3Var));
            y.b(str, aVarB.field_Switch == 2 ? 4 : 5, false);
        }
    }
}
