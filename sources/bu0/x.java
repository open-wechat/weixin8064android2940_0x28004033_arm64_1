package bu0;

import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.d4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import r53.i3;
import wq4.zi;

/* loaded from: classes7.dex */
public class x extends ht4.l0 {

    /* renamed from: f */
    public static final String[] f17966f = {ht4.l0.getCreateSQLs(vj.o.f383248y0, "bizinfo")};

    /* renamed from: g */
    public static final Map f17967g = new HashMap();

    /* renamed from: h */
    public static final String[] f17968h = {"CREATE  INDEX IF NOT EXISTS type_username_index ON bizinfo ( type,username ) ", "CREATE  INDEX IF NOT EXISTS  username_acceptType_index ON bizinfo ( username,acceptType ) "};

    /* renamed from: d */
    public final ht4.t0 f17969d;

    /* renamed from: e */
    public final s f17970e;

    public x(ht4.i0 i0Var) {
        super(i0Var, vj.o.f383248y0, "bizinfo", f17968h);
        this.f17969d = new r(this);
        this.f17970e = new s(this, null);
    }

    public final void G0(StringBuilder sb6, boolean z16) {
        sb6.append(" and (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("bitFlag");
        sb6.append(" & ");
        sb6.append(1);
        sb6.append(") ");
        sb6.append(z16 ? "!=" : "==");
        sb6.append(" 0 ");
    }

    public Cursor G1(String str, int i16) {
        StringBuilder sb6 = new StringBuilder();
        o2(sb6);
        e1(sb6);
        S0(sb6, str);
        G0(sb6, false);
        R0(sb6, true);
        sb6.append(" and (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("acceptType");
        sb6.append(" & ");
        sb6.append(i16);
        sb6.append(") > 0 ");
        sb6.append(" order by ");
        sb6.append("rcontact.showHead asc,  case when length(rcontact.conRemarkPYFull) > 0 then upper(rcontact.conRemarkPYFull)  else upper(rcontact.quanPin) end asc,  case when length(rcontact.conRemark) > 0 then upper(rcontact.conRemark)  else upper(rcontact.quanPin) end asc,  upper(rcontact.quanPin) asc,  upper(rcontact.nickname) asc,  upper(rcontact.username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseChildOfAcceptType sql %s", string);
        return rg0.j1.u().f345459f.a(string, null, 0);
    }

    public List J1() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append("select rcontact.username, bizinfo.enterpriseFather, bizinfo.bitFlag & 1");
        e1(sb6);
        O0(sb6);
        sb6.append(" and (");
        sb6.append(" (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("bitFlag");
        sb6.append(" & ");
        sb6.append(1);
        sb6.append(") != 0");
        sb6.append(" or ");
        sb6.append(" (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("acceptType");
        sb6.append(" & ");
        sb6.append(128);
        sb6.append(") > 0 ");
        sb6.append(" and (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("brandFlag");
        sb6.append(" & ");
        sb6.append(1);
        sb6.append(") == 0) ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseConnectorList sql %s", string);
        Cursor cursorA = rg0.j1.u().f345459f.a(string, null, 2);
        ArrayList arrayList = new ArrayList();
        if (cursorA == null) {
            return arrayList;
        }
        while (cursorA.moveToNext()) {
            arrayList.add(cursorA.getString((cursorA.getInt(2) > 0 ? 1 : 0) ^ 1));
        }
        cursorA.close();
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().H(arrayList);
    }

    public Cursor K1(String str, boolean z16) {
        List arrayList;
        StringBuilder sb6 = new StringBuilder();
        o2(sb6);
        e1(sb6);
        S0(sb6, str);
        R0(sb6, true);
        if (z16) {
            G0(sb6, false);
        }
        try {
            try {
                m mVarX0 = x2.Ia().x0(str);
                zi ziVar = new zi();
                ziVar.parseFrom(mVarX0.field_raw_attrs);
                arrayList = ziVar.f416030e;
            } catch (Throwable unused) {
                arrayList = new ArrayList(0);
            }
            if (!arrayList.isEmpty()) {
                x0(sb6, arrayList);
            }
        } catch (Throwable unused2) {
        }
        sb6.append(" order by ");
        sb6.append("rcontact.type & 2048 desc, rcontact.showHead asc,  case when length(rcontact.conRemarkPYFull) > 0 then upper(rcontact.conRemarkPYFull)  else upper(rcontact.quanPin) end asc,  case when length(rcontact.conRemark) > 0 then upper(rcontact.conRemark)  else upper(rcontact.quanPin) end asc,  upper(rcontact.quanPin) asc,  upper(rcontact.nickname) asc,  upper(rcontact.username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseEnableChild sql %s", string);
        return rg0.j1.u().f345459f.a(string, null, 0);
    }

    public List M1(int i16) {
        String str = String.format(Locale.US, "select %s from %s where %s & %d > 0", d4.COL_USERNAME, "bizinfo", "acceptType", Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getList: sql[%s]", str);
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Cursor cursorRawQuery = rawQuery(str, new String[0]);
        LinkedList linkedList = new LinkedList();
        if (cursorRawQuery == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getMyAcceptList: cursor not null, type[%d], use time[%d ms]", Integer.valueOf(i16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            return linkedList;
        }
        if (cursorRawQuery.moveToFirst()) {
            do {
                linkedList.add(cursorRawQuery.getString(0));
            } while (cursorRawQuery.moveToNext());
        }
        cursorRawQuery.close();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getMyAcceptList: type[%d], use time[%d ms]", Integer.valueOf(i16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().H(linkedList);
    }

    public final void O0(StringBuilder sb6) {
        sb6.append(" and ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" = ");
        sb6.append(3);
        sb6.append(" ");
    }

    public final void R0(StringBuilder sb6, boolean z16) {
        sb6.append(" and (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("brandFlag");
        sb6.append(" & ");
        sb6.append(1);
        sb6.append(") ");
        sb6.append(z16 ? "==" : "!=");
        sb6.append(" 0 ");
    }

    public final void S0(StringBuilder sb6, String str) {
        sb6.append(" and ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" = ");
        sb6.append(3);
        sb6.append(" and ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("enterpriseFather");
        sb6.append(" = '");
        sb6.append(str);
        sb6.append("' ");
    }

    public int X1(int i16) {
        List listM1 = M1(i16);
        if (x8.L0(listM1)) {
            return 0;
        }
        return ((LinkedList) listM1).size();
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: c2 */
    public boolean insert(vj.o oVar) {
        vj.f fVarE;
        oVar.field_updateTime = System.currentTimeMillis();
        oVar.y0();
        vj.n nVarK0 = oVar.K0(false);
        if (nVarK0 != null && (fVarE = nVarK0.e()) != null) {
            oVar.field_specialType = fVarE.f383037c;
        }
        boolean zInsert = super.insert(oVar);
        if (zInsert && !d3.E4(oVar.field_username)) {
            u uVar = new u();
            uVar.f17950b = oVar.field_username;
            oVar.S0();
            uVar.f17949a = t.INSTERT;
            uVar.f17951c = oVar;
            ht4.t0 t0Var = this.f17969d;
            t0Var.d(uVar);
            t0Var.c();
        }
        return zInsert;
    }

    public void d1(vj.o oVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "delete biz ret = %b, username = %s", Boolean.valueOf(super.delete(oVar, d4.COL_USERNAME)), oVar.field_username);
        u uVar = new u();
        uVar.f17950b = oVar.field_username;
        uVar.f17949a = t.DELETE;
        uVar.f17951c = oVar;
        ht4.t0 t0Var = this.f17969d;
        t0Var.d(uVar);
        t0Var.c();
    }

    public void e(String str) {
        vj.o oVar = new vj.o();
        oVar.field_username = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "delete biz ret = %b, username = %s", Boolean.valueOf(super.delete(oVar, d4.COL_USERNAME)), str);
        u uVar = new u();
        uVar.f17950b = str;
        uVar.f17949a = t.DELETE;
        uVar.f17951c = oVar;
        ht4.t0 t0Var = this.f17969d;
        t0Var.d(uVar);
        t0Var.c();
    }

    public final void e1(StringBuilder sb6) {
        sb6.append(" from ");
        sb6.append("rcontact");
        sb6.append(", ");
        sb6.append("bizinfo");
        sb6.append(" where ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append(d4.COL_USERNAME);
        sb6.append(" = ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append(d4.COL_USERNAME);
        sb6.append(" and (");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("verifyFlag");
        sb6.append(" & ");
        com.tencent.mm.sdk.platformtools.u2 u2Var = d3.F2;
        sb6.append(8);
        sb6.append(") != 0 ");
        sb6.append(" and (");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" & ");
        sb6.append(1);
        sb6.append(") != 0 ");
    }

    public vj.o g1(String str) {
        s sVar = this.f17970e;
        vj.o oVar = null;
        if (sVar.f17933b && str != null) {
            oVar = (vj.o) sVar.f17932a.a(str);
        }
        if (oVar != null) {
            return oVar;
        }
        vj.o oVar2 = new vj.o();
        oVar2.field_username = str;
        super.get(oVar2, new String[0]);
        if (sVar.f17933b) {
            sVar.f17932a.b(str, oVar2);
        }
        return oVar2;
    }

    @Override // ht4.l0
    /* renamed from: i2 */
    public boolean replace(vj.o oVar) {
        vj.f fVarE;
        oVar.field_updateTime = System.currentTimeMillis();
        oVar.y0();
        vj.n nVarK0 = oVar.K0(false);
        if (nVarK0 != null && (fVarE = nVarK0.e()) != null) {
            oVar.field_specialType = fVarE.f383037c;
        }
        boolean zReplace = super.replace(oVar);
        if (zReplace && !d3.E4(oVar.field_username)) {
            u uVar = new u();
            uVar.f17950b = oVar.field_username;
            oVar.S0();
            uVar.f17949a = t.UPDATE;
            uVar.f17951c = oVar;
            ht4.t0 t0Var = this.f17969d;
            t0Var.d(uVar);
            t0Var.c();
        }
        return zReplace;
    }

    public String m1(String str) {
        String string = null;
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizInfoStorage", "getBizChatBrandUserName userName is null", null);
            return null;
        }
        Map map = f17967g;
        if (map != null && ((HashMap) map).containsKey(str)) {
            String str2 = (String) ((HashMap) map).get(str);
            if (x8.K0(str2) || !nt0.b2.H(str2)) {
                return null;
            }
            return str2;
        }
        StringBuilder sb6 = new StringBuilder();
        v2(sb6);
        e1(sb6);
        S0(sb6, str);
        G0(sb6, true);
        String string2 = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseBizChatChild sql %s", string2);
        Cursor cursorA = rg0.j1.u().f345459f.a(string2, null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            string = cursorA.getString(0);
            ((HashMap) map).put(str, string);
        }
        cursorA.close();
        return string;
    }

    public final void o2(StringBuilder sb6) {
        sb6.append("select ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("brandIconURL");
        sb6.append(", ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("type");
        sb6.append(", ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("status");
        sb6.append(", ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("enterpriseFather");
        sb6.append(", ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("brandFlag");
        sb6.append(", ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append("extInfo");
        sb6.append(", ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append(d4.COL_USERNAME);
        sb6.append(", ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("conRemark");
        sb6.append(", ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("quanPin");
        sb6.append(", ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("nickname");
        sb6.append(", ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("alias");
        sb6.append(", ");
        sb6.append("rcontact");
        sb6.append(".");
        sb6.append("type");
        sb6.append(" ");
    }

    public Cursor r1(String str) {
        vj.g gVarD;
        List listV1 = v1(str);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listV1).iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                break;
            }
            String str3 = (String) it.next();
            vj.o oVarG1 = g1(str3);
            oVarG1.J0();
            vj.n nVar = oVarG1.f383250x0;
            if (nVar != null && (gVarD = nVar.d()) != null) {
                str2 = gVarD.f383063d;
            }
            if (!x8.K0(str2)) {
                arrayList.add(str3);
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        o2(sb6);
        e1(sb6);
        S0(sb6, str);
        R0(sb6, true);
        sb6.append(" and (");
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            String str4 = (String) arrayList.get(i16);
            if (i16 > 0) {
                sb6.append(" or ");
            }
            sb6.append("rcontact");
            sb6.append(".");
            sb6.append(d4.COL_USERNAME);
            sb6.append(" = '");
            sb6.append(str4);
            sb6.append("'");
        }
        sb6.append(") order by ");
        sb6.append("rcontact.type & 2048 desc, rcontact.showHead asc,  case when length(rcontact.conRemarkPYFull) > 0 then upper(rcontact.conRemarkPYFull)  else upper(rcontact.quanPin) end asc,  case when length(rcontact.conRemark) > 0 then upper(rcontact.conRemark)  else upper(rcontact.quanPin) end asc,  upper(rcontact.quanPin) asc,  upper(rcontact.nickname) asc,  upper(rcontact.username) asc ");
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseChatConnector sql %s", string);
        return rg0.j1.u().f345459f.a(string, null, 0);
    }

    public List v1(String str) {
        StringBuilder sb6 = new StringBuilder();
        v2(sb6);
        e1(sb6);
        S0(sb6, str);
        String string = sb6.toString();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizInfoStorage", "getEnterpriseChildNameList sql %s", string);
        Cursor cursorA = rg0.j1.u().f345459f.a(string, null, 2);
        if (cursorA == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (cursorA.moveToNext()) {
            arrayList.add(cursorA.getString(0));
        }
        cursorA.close();
        return arrayList;
    }

    public final void v2(StringBuilder sb6) {
        sb6.append("select ");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append(d4.COL_USERNAME);
        sb6.append(" ");
    }

    public final void x0(StringBuilder sb6, List list) {
        if (list.isEmpty()) {
            return;
        }
        sb6.append(" and (");
        sb6.append("bizinfo");
        sb6.append(".");
        sb6.append(d4.COL_USERNAME);
        sb6.append(" NOT IN (");
        int size = list.size();
        int i16 = size - 1;
        for (int i17 = 0; i17 < size; i17++) {
            String str = (String) list.get(i17);
            sb6.append("'");
            sb6.append(str);
            sb6.append("'");
            if (i17 != i16) {
                sb6.append(",");
            }
        }
        sb6.append(")) ");
    }
}
