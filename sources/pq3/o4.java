package pq3;

import android.util.Base64;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.net.URLEncoder;
import wq4.q06;
import wq4.s06;
import wq4.t06;

@cv4.b
/* loaded from: classes4.dex */
public class o4 extends bv4.w implements cw3.k0 {
    public void aa(String str, nt0.i2 i2Var, i8 i8Var) {
        rn0.q qVarU;
        SnsMethodCalculate.markStartTimeMs("dealWith", "com.tencent.mm.plugin.sns.SnsStatService");
        SnsMethodCalculate.markStartTimeMs("dealWith", "com.tencent.mm.modelstat.SnsStatExtUtil");
        if (i8Var.n2() && (qVarU = rn0.q.u(i8Var.j())) != null && !x8.K0(qVarU.V1)) {
            i2Var.i(str, qVarU.V1);
        }
        SnsMethodCalculate.markEndTimeMs("dealWith", "com.tencent.mm.modelstat.SnsStatExtUtil");
        SnsMethodCalculate.markEndTimeMs("dealWith", "com.tencent.mm.plugin.sns.SnsStatService");
    }

    public String da(String str, PString pString) {
        SnsMethodCalculate.markStartTimeMs("getADExtStr", "com.tencent.mm.plugin.sns.SnsStatService");
        SnsMethodCalculate.markStartTimeMs("getADExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
        String str2 = "";
        if (x8.K0(str)) {
            SnsMethodCalculate.markEndTimeMs("getADExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
        } else {
            byte[] bArrDecode = Base64.decode(str, 0);
            s06 s06Var = new s06();
            try {
                s06Var.parseFrom(bArrDecode);
                t06 t06Var = s06Var.f409490d;
                String str3 = String.format("snsId=%s&uxInfo=%s&source=%d&snsStatExt=%s", URLEncoder.encode(t06Var.f410368f, rv.f32703b), URLEncoder.encode(t06Var.f410367e, rv.f32703b), Integer.valueOf(s06Var.f409490d.f410369g), URLEncoder.encode(com.tencent.mm.modelstat.n0.g(s06Var.f409490d), rv.f32703b));
                q06 q06Var = s06Var.f409492f;
                pString.value = q06Var == null ? "" : q06Var.f407875d;
                SnsMethodCalculate.markEndTimeMs("getADExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
                str2 = str3;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SnsStatExtUtil", e16, "", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("getADExtStr", "com.tencent.mm.modelstat.SnsStatExtUtil");
            }
        }
        SnsMethodCalculate.markEndTimeMs("getADExtStr", "com.tencent.mm.plugin.sns.SnsStatService");
        return str2;
    }
}
