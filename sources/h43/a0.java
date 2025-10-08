package h43;

import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import java.util.LinkedList;
import java.util.Map;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public class a0 {

    /* renamed from: a */
    public LinkedList f258992a;

    /* JADX WARN: Removed duplicated region for block: B:72:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 387
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h43.a0.a():void");
    }

    public final String b() {
        return j1.a() ? String.format("%s/masssend_%s.ini", j1.u().h(), k2.d()) : "";
    }

    public int c() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_mass_send_max_num, 500);
    }

    public void d(String str) {
        Map mapC;
        LinkedList linkedList;
        if (x8.K0(str) || (mapC = da.c(str, "Festivals", null)) == null) {
            return;
        }
        c0 c0Var = new c0();
        int i16 = 0;
        while (true) {
            StringBuilder sb6 = new StringBuilder(".Festivals.Festival");
            sb6.append(i16 == 0 ? "" : String.valueOf(i16));
            String string = sb6.toString();
            boolean zContainsKey = mapC.containsKey(string);
            linkedList = c0Var.f258997e;
            if (!zContainsKey) {
                break;
            }
            b0 b0Var = new b0();
            b0Var.f258994d = x8.Z((String) mapC.get(string + ".StartTime"), 0);
            b0Var.f258995e = x8.Z((String) mapC.get(string + ".EndTime"), 0) + Downloads.MAX_RETYR_AFTER;
            linkedList.add(b0Var);
            i16++;
        }
        c0Var.f258996d = linkedList.size();
        this.f258992a = linkedList;
        try {
            byte[] byteArray = c0Var.toByteArray();
            String strB = b();
            if (x8.K0(strB)) {
                m2.s("MicroMsg.MassSendService", "mass send config file path is null, return", null);
                return;
            }
            z7 z7VarA = z7.a(strB);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            z2 z2VarO = a3.f199467a.o(z7VarA, null);
            if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) || (!w6.q(z7VarA.toString()).equals(rj.k.g(byteArray)))) {
                n8.b().q().w(102408, Boolean.FALSE);
            }
            w6.T(strB, byteArray, 0, byteArray.length);
        } catch (Exception e16) {
            m2.n("MicroMsg.MassSendService", e16, "", new Object[0]);
        }
    }
}
