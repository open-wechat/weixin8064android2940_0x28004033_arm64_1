package wv1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import ht4.i0;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class a extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417585e = {l0.getCreateSQLs(vv1.c.f386257v, "HardDeviceRankFollowInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f417586d;

    public a(i0 i0Var) {
        super(i0Var, vv1.c.f386257v, "HardDeviceRankFollowInfo", null);
        this.f417586d = i0Var;
        i0Var.i("HardDeviceRankFollowInfo", "CREATE INDEX IF NOT EXISTS ExdeviceRankFollowRankIdAppNameIndex ON HardDeviceRankFollowInfo ( rankID, appusername )");
    }

    public boolean G0(String str) {
        vv1.c cVarO0 = O0(new uv1.b("hardcode_rank_id", "hardcode_app_name", str));
        if (cVarO0 == null) {
            return false;
        }
        delete(cVarO0, "rankID", "appusername", d4.COL_USERNAME);
        return true;
    }

    public vv1.c O0(uv1.b bVar) {
        vv1.c cVar = null;
        if (bVar == null) {
            m2.e("MicroMsg.ExdeviceFollowInfoStg", "ap: param error", null);
            return null;
        }
        String str = String.format("select *, rowid from %s where %s = ? and %s = ? and %s = ? limit 1", "HardDeviceRankFollowInfo", "rankID", d4.COL_USERNAME, "appusername");
        String[] strArr = new String[3];
        boolean z16 = x8.f182599a;
        String str2 = bVar.f376232a;
        if (str2 == null) {
            str2 = "";
        }
        strArr[0] = str2;
        String str3 = bVar.f376234c;
        if (str3 == null) {
            str3 = "";
        }
        strArr[1] = str3;
        String str4 = bVar.f376233b;
        strArr[2] = str4 != null ? str4 : "";
        Cursor cursorA = this.f417586d.a(str, strArr, 2);
        if (cursorA == null) {
            m2.e("MicroMsg.ExdeviceFollowInfoStg", "ap: Get no follow in DB", null);
            return null;
        }
        if (cursorA.moveToFirst()) {
            cVar = new vv1.c();
            cVar.convertFrom(cursorA);
        }
        cursorA.close();
        return cVar;
    }

    public ArrayList R0() {
        Cursor cursorA = this.f417586d.a(String.format("select *, rowid from %s where %s= ? and %s = ? order by rowid asc", "HardDeviceRankFollowInfo", "rankID", "appusername"), new String[]{"hardcode_rank_id", "hardcode_app_name"}, 2);
        ArrayList arrayList = null;
        if (cursorA == null) {
            m2.e("MicroMsg.ExdeviceFollowInfoStg", "ap: Get follows not in DB", null);
        } else {
            if (cursorA.moveToFirst()) {
                ArrayList arrayList2 = new ArrayList();
                do {
                    vv1.c cVar = new vv1.c();
                    cVar.convertFrom(cursorA);
                    cursorA.getColumnIndex("rowid");
                    cVar.toString();
                    arrayList2.add(cVar);
                } while (cursorA.moveToNext());
                arrayList2.size();
                arrayList2.toString();
                arrayList = arrayList2;
            }
            cursorA.close();
        }
        return arrayList;
    }

    public boolean S0(vv1.c cVar) {
        boolean z16 = false;
        nh5.a.g(null, cVar != null);
        vv1.c cVarO0 = O0(new uv1.b(cVar.field_rankID, cVar.field_appusername, cVar.field_username));
        if (cVarO0 != null) {
            cVarO0.field_step = cVar.field_step;
            update(cVarO0, "rankID", "appusername", d4.COL_USERNAME);
            z16 = true;
        }
        if (z16) {
            return true;
        }
        insert(cVar);
        return true;
    }

    public void d1(List list) {
        if (x8.K0("hardcode_rank_id") || x8.K0("hardcode_app_name")) {
            m2.e("MicroMsg.ExdeviceFollowInfoStg", "ap: delete follows,params is null", null);
        } else {
            this.f417586d.delete("HardDeviceRankFollowInfo", "rankID=? and appusername=?", new String[]{"hardcode_rank_id", "hardcode_app_name"});
        }
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                vv1.c cVar = (vv1.c) it.next();
                cVar.field_rankID = "hardcode_rank_id";
                cVar.field_appusername = "hardcode_app_name";
                S0(cVar);
            }
        }
    }

    public boolean x0(String str) {
        String str2 = String.format("select * from %s where %s=? and %s=? and %s=? limit 1", "HardDeviceRankFollowInfo", "rankID", "appusername", d4.COL_USERNAME);
        String[] strArr = new String[3];
        boolean z16 = x8.f182599a;
        strArr[0] = "hardcode_rank_id";
        strArr[1] = "hardcode_app_name";
        if (str == null) {
            str = "";
        }
        strArr[2] = str;
        Cursor cursorA = this.f417586d.a(str2, strArr, 2);
        if (cursorA == null) {
            m2.e("MicroMsg.ExdeviceFollowInfoStg", "ap: check follow not in DB", null);
            return false;
        }
        boolean zMoveToFirst = cursorA.moveToFirst();
        cursorA.close();
        return zMoveToFirst;
    }
}
