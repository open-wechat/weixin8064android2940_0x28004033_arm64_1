package xi4;

import android.database.Cursor;
import com.tencent.mm.plugin.game.commlib.util.m;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import com.tencent.wcdb.core.Database;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;

/* loaded from: classes.dex */
public class d extends l0 {

    /* renamed from: d */
    public static final String[] f424042d = {l0.getCreateSQLs(a.B, "WebViewData")};

    public d(i0 i0Var) {
        super(i0Var, a.B, "WebViewData", null);
    }

    public static String d1() {
        return m.d() + "datastore/";
    }

    public void G0(String str, JSONArray jSONArray) {
        if (x8.K0(str) || jSONArray == null || jSONArray.length() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < jSONArray.length(); i16++) {
            arrayList.add(R0(str, jSONArray.optString(i16)));
        }
        Iterator it = arrayList.iterator();
        long j16 = 0;
        while (it.hasNext()) {
            String str2 = (String) it.next();
            a aVar = new a();
            aVar.field_appIdKey = str2;
            super.get(aVar, new String[0]);
            if (!x8.K0(aVar.field_localFile)) {
                z7 z7VarA = z7.a(d1() + aVar.field_localFile);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                m2.j("MicroMsg.WebViewDataStorage", "clearData(), delete data file:%s, ret:%b", aVar.field_localFile, Boolean.valueOf(z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)));
            }
            m2.j("MicroMsg.WebViewDataStorage", "clearData(), delete data appIdKey:%s, ret:%b", aVar.field_appIdKey, Boolean.valueOf(super.delete(aVar, new String[0])));
            j16 += aVar.field_size;
        }
        long jS0 = S0(str) - j16;
        m2.j("MicroMsg.WebViewDataStorage", "clearData(), currSize:%d", Long.valueOf(jS0));
        e1(str, jS0 >= 0 ? jS0 : 0L);
    }

    public long O0(String str, long j16) {
        Cursor cursorRawQuery = rawQuery(String.format("select * from %s where appId='%s' order by weight,timeStamp", "WebViewData", str), new String[0]);
        if (cursorRawQuery == null) {
            return 0L;
        }
        LinkedList<String> linkedList = new LinkedList();
        long j17 = j16;
        if (cursorRawQuery.moveToFirst()) {
            do {
                String string = cursorRawQuery.getString(1);
                long j18 = cursorRawQuery.getLong(6);
                linkedList.add(string);
                j17 -= j18;
                if (!cursorRawQuery.moveToNext()) {
                    break;
                }
            } while (j17 > 0);
        }
        cursorRawQuery.close();
        for (String str2 : linkedList) {
            a aVar = new a();
            aVar.field_appIdKey = str2;
            super.get(aVar, new String[0]);
            if (!x8.K0(aVar.field_localFile)) {
                z7 z7VarA = z7.a(d1() + aVar.field_localFile);
                String str3 = z7VarA.f199965f;
                if (str3 != null) {
                    String strK = e8.k(str3, false, false);
                    if (!str3.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                z2 z2VarO = a3.f199467a.o(z7VarA, null);
                m2.j("MicroMsg.WebViewDataStorage", "deleteSize(), delete data file:%s, size:%d, ret:%b", aVar.field_localFile, Long.valueOf(aVar.field_size), Boolean.valueOf(z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)));
            }
            m2.j("MicroMsg.WebViewDataStorage", "deleteSize(), delete data appIdKey:%s, size:%d, ret:%b", aVar.field_appIdKey, Long.valueOf(aVar.field_size), Boolean.valueOf(super.delete(aVar, new String[0])));
        }
        return j16 - j17;
    }

    public final String R0(String str, String str2) {
        return str + "_" + str2;
    }

    public long S0(String str) {
        Cursor cursorRawQuery = rawQuery(String.format("select %s from %s where %s=\"%s\"", "size", "WebViewData", "appIdKey", str + "_###@@@@TOTAL@@@###SIZE####"), new String[0]);
        if (cursorRawQuery != null) {
            j = cursorRawQuery.moveToFirst() ? cursorRawQuery.getLong(0) : 0L;
            cursorRawQuery.close();
        }
        return j;
    }

    public void e1(String str, long j16) {
        a aVar = new a();
        aVar.field_appId = str;
        aVar.field_appIdKey = str + "_###@@@@TOTAL@@@###SIZE####";
        aVar.field_expireTime = Database.DictDefaultMatchValue;
        aVar.field_size = j16;
        replace(aVar);
    }

    public void g1(String str, String str2, String str3, String str4, long j16, String str5) {
        a aVar = new a();
        aVar.field_appId = str;
        aVar.field_appIdKey = R0(str, str2);
        aVar.field_value = str3;
        aVar.field_weight = str4;
        aVar.field_expireTime = j16 + (System.currentTimeMillis() / 1000);
        aVar.field_size = str2.getBytes().length + str3.getBytes().length;
        aVar.field_timeStamp = System.currentTimeMillis() / 1000;
        aVar.field_localFile = str5;
        replace(aVar);
    }

    public void x0(String str) {
        Cursor cursorRawQuery = rawQuery(String.format("select * from %s where %s=\"%s\"", "WebViewData", "appId", str), new String[0]);
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                do {
                    a aVar = new a();
                    aVar.convertFrom(cursorRawQuery);
                    if (!x8.K0(aVar.field_localFile)) {
                        z7 z7VarA = z7.a(d1() + aVar.field_localFile);
                        String str2 = z7VarA.f199965f;
                        if (str2 != null) {
                            String strK = e8.k(str2, false, false);
                            if (!str2.equals(strK)) {
                                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                            }
                        }
                        z2 z2VarO = a3.f199467a.o(z7VarA, null);
                        m2.j("MicroMsg.WebViewDataStorage", "clearAllData(), delete data file:%s, ret:%b", aVar.field_localFile, Boolean.valueOf(z2VarO.a() && z2VarO.f199952a.e(z2VarO.f199953b)));
                    }
                    m2.j("MicroMsg.WebViewDataStorage", "clearAllData(), delete data appIdKey:%s, ret:%b", aVar.field_appIdKey, Boolean.valueOf(super.delete(aVar, new String[0])));
                } while (cursorRawQuery.moveToNext());
            }
            cursorRawQuery.close();
        }
    }
}
