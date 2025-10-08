package wl1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z7;
import java.util.Iterator;
import java.util.List;
import xl1.h;

/* loaded from: classes10.dex */
public interface c {
    static boolean a(List list, i8 i8Var, String str, int i16) {
        return c(list, i8Var, str, i16, 0, null);
    }

    static boolean c(List list, i8 i8Var, String str, int i16, int i17, String str2) {
        x1 x1VarN = w6.n(str);
        if (x1VarN == null) {
            return false;
        }
        h hVar = new h();
        hVar.field_msgId = i8Var.getMsgId();
        hVar.field_msgType = i8Var.getType();
        hVar.field_username = i8Var.V0();
        hVar.field_msgtime = i8Var.getCreateTime();
        hVar.field_flags = i8Var.J0() == 1 ? 1L : 0L;
        hVar.field_msgSubType = i16;
        b3 b3Var = a3.f199467a;
        z7 z7VarA = z7.a(str);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z7 z7VarD = b3Var.d(z7VarA);
        if (z7VarD != null) {
            String str4 = z7VarD.f199965f;
            if (str4 != null) {
                String strK2 = e8.k(str4, false, false);
                if (!str4.equals(strK2)) {
                    z7VarD = new z7(z7VarD.f199963d, z7VarD.f199964e, strK2, z7VarD.f199966g, z7VarD.f199967h);
                }
            }
            hVar.field_path = z7VarD.toString();
        } else {
            hVar.field_path = str;
        }
        hVar.field_size = x1VarN.f199919c;
        hVar.field_diskSpace = x1VarN.f199920d;
        hVar.field_subIdx = i17;
        hVar.field_detail = str2;
        String str5 = hVar.field_path;
        if (str5 == null || str5.startsWith("wcf://c2c_origin_image/") || hVar.field_path.startsWith("wcf://c2c_origin_video/")) {
            return false;
        }
        if (x1VarN instanceof k5) {
            try {
                hVar.G0(((k5) x1VarN).f199715h);
            } catch (Exception e16) {
                int i18 = uk.b.f373543a;
                m2.n("MicroMsg.CalcWxNewService", e16, "Failed to set UUID", new Object[0]);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (e8.e(((h) it.next()).field_path, hVar.field_path)) {
                return false;
            }
        }
        list.add(hVar);
        return true;
    }

    List b(i8 i8Var);
}
