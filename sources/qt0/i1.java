package qt0;

import android.database.Cursor;
import bu0.e2;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.storage.m7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.o7;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import nt0.n8;

/* loaded from: classes7.dex */
public class i1 implements m7 {
    @Override // com.tencent.mm.storage.m7
    public void c(p3 p3Var, o7 o7Var) {
        boolean z16;
        if (p3Var == null) {
            return;
        }
        if (d3.w4(p3Var.l1()) || d3.j4(p3Var.l1()) || d3.E3(p3Var.l1()) || b2.E(p3Var.l1()) || d3.d4(p3Var.l1())) {
            if (!d3.E3(p3Var.l1())) {
                if (d3.w4(p3Var.l1()) || d3.j4(p3Var.l1())) {
                    return;
                }
                ((bu0.b1) ((e2) bv4.n0.c(e2.class))).da().a(p3Var, o7Var);
                if ("@blacklist".equals(p3Var.Z0())) {
                    d3 d3VarN = ((o3) n8.b().r()).n(p3Var.l1(), true);
                    if (d3VarN == null || x8.K0(d3VarN.h1()) || d3VarN.r2()) {
                        return;
                    }
                    ((q3) n8.b().s()).R(new String[]{p3Var.l1()}, "");
                    return;
                }
                return;
            }
            q3 q3Var = (q3) o7Var;
            p3 p3VarP = q3Var.p("floatbottle");
            if (p3VarP == null) {
                p3VarP = new p3("floatbottle");
                z16 = true;
            } else {
                z16 = false;
            }
            p3VarP.r1(1);
            p3VarP.b2(nt0.c1.a());
            k8 k8Var = (k8) n8.b().v();
            List list = k8Var.f183571g;
            i8 i8Var = null;
            if (list == null) {
                m2.e("MicroMsg.MsgInfoStorage", "getLastMsg failed lstTable is null", null);
            } else {
                i8 i8Var2 = new i8();
                String strReplaceFirst = x8.K0(" and not ( type = 10000 and isSend != 2 ) ") ? "" : " and not ( type = 10000 and isSend != 2 ) ".replaceFirst("and", "where");
                int i16 = 0;
                long j16 = 0;
                while (true) {
                    LinkedList linkedList = (LinkedList) list;
                    if (i16 >= linkedList.size()) {
                        break;
                    }
                    if ((((s53.c0) linkedList.get(i16)).f351942c & 8) != 0) {
                        Cursor cursorA = k8Var.f183579r.a("select * from " + ((s53.c0) linkedList.get(i16)).f351943d + strReplaceFirst + "  order by createTime DESC limit 1", null, 2);
                        if (cursorA.moveToFirst()) {
                            long j17 = cursorA.getLong(cursorA.getColumnIndex("createTime"));
                            if (j16 < j17) {
                                i8Var2.convertFrom(cursorA);
                                j16 = j17;
                            }
                        }
                        cursorA.close();
                    }
                    i16++;
                }
                i8Var = i8Var2;
            }
            if (i8Var == null || i8Var.getMsgId() <= 0) {
                p3VarP.i2();
            } else {
                p3VarP.n2(i8Var);
                p3VarP.t1(d3.K4(i8Var.V0()) + ":" + i8Var.j());
                p3VarP.V1(Integer.toString(i8Var.getType()));
                if (q3Var.w() != null) {
                    PString pString = new PString();
                    PString pString2 = new PString();
                    PInt pInt = new PInt();
                    i8Var.G1("floatbottle");
                    i8Var.g1(p3VarP.j());
                    ql.a0.d(i8Var, pString, pString2, pInt, false);
                    p3VarP.v1(pString.value);
                    p3VarP.y1(pString2.value);
                    p3VarP.L1(pInt.value);
                }
            }
            if (z16) {
                q3Var.I(p3VarP);
            } else {
                q3Var.Y(p3VarP, p3VarP.l1());
            }
        }
    }
}
