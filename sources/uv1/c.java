package uv1;

import android.database.Cursor;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.appbrand.jsapi.auth.v1;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import rg0.j1;
import tv1.l;
import tv1.o;
import tv1.p;

/* loaded from: classes7.dex */
public class c implements u0 {

    /* renamed from: d */
    public f f376235d;

    public c() {
        j1.n().f345592b.a(1042, this);
        j1.n().f345592b.a(v1.CTRL_INDEX, this);
        j1.n().f345592b.a(1043, this);
        j1.n().f345592b.a(1040, this);
    }

    public ArrayList a(String str) {
        ArrayList arrayList = null;
        if (x8.K0(str)) {
            m2.s("MicroMsg.ExdeviceRankInfoManager", "hy: param error", null);
            return null;
        }
        wv1.d dVarMa = l3.Ma();
        dVarMa.getClass();
        if (x8.K0(str)) {
            m2.e("MicroMsg.ExdeviceRankInfoStg", "hy: param error", null);
        } else {
            String str2 = String.format("select *, rowid from %s where %s = ? order by %s desc", "HardDeviceRankInfo", "rankID", oa.b.SCORE);
            String[] strArr = new String[1];
            if (str == null) {
                str = "";
            }
            strArr[0] = str;
            Cursor cursorA = dVarMa.f417591d.a(str2, strArr, 2);
            if (cursorA == null) {
                m2.e("MicroMsg.ExdeviceRankInfoStg", "Get no rank in DB", null);
            } else {
                if (cursorA.moveToFirst()) {
                    ArrayList arrayList2 = new ArrayList();
                    do {
                        vv1.d dVar = new vv1.d();
                        dVar.convertFrom(cursorA);
                        arrayList2.add(dVar);
                    } while (cursorA.moveToNext());
                    arrayList = arrayList2;
                }
                cursorA.close();
            }
        }
        return arrayList;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof l) {
            if (i16 == 0 && i17 == 0) {
                return;
            }
            m2.s("MicroMsg.ExdeviceRankInfoManager", "hy: scene error.", null);
            return;
        }
        if (n1Var instanceof o) {
            if (i16 == 0 && i17 == 0) {
                return;
            }
            m2.s("MicroMsg.ExdeviceRankInfoManager", "hy: scene error", null);
            return;
        }
        if (n1Var instanceof p) {
            if (i16 == 0 && i17 == 0) {
                return;
            }
            ql3.f.INSTANCE.idkeyStat(323L, 0L, 1L, false);
            m2.s("MicroMsg.ExdeviceRankInfoManager", "hy: scene error", null);
        }
    }
}
