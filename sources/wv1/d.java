package wv1;

import android.database.Cursor;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import ht4.i0;
import ht4.l0;
import rj.k;

/* loaded from: classes7.dex */
public class d extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417590e = {l0.getCreateSQLs(vv1.d.B, "HardDeviceRankInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f417591d;

    public d(i0 i0Var) {
        super(i0Var, vv1.d.B, "HardDeviceRankInfo", null);
        this.f417591d = i0Var;
        i0Var.i("HardDeviceRankInfo", "CREATE INDEX IF NOT EXISTS ExdeviceRankInfoRankIdAppNameIndex ON HardDeviceRankInfo ( rankID, appusername )");
    }

    public boolean G0(vv1.d dVar, boolean z16) {
        if (S0(dVar, z16)) {
            return true;
        }
        insert(dVar);
        if (z16) {
            l3.Na().a("HardDeviceRankInfo", new uv1.d(dVar.field_rankID, dVar.field_appusername, dVar.field_username));
        }
        return true;
    }

    public boolean O0(String str) {
        r4 r4VarH = r4.H(k.g(str.getBytes()).toString() + "FileSelectorUI_LastSelectedTab");
        boolean zI = r4VarH.i("MMKV_KEY_NEED_DELETE_DB", false);
        r4VarH.C("MMKV_KEY_NEED_DELETE_DB", false);
        m2.j("MicroMsg.ExdeviceRankInfoStg", "isNeedDeleteAllData() called result:%s", Boolean.valueOf(zI));
        return zI;
    }

    public void R0(String str) {
        m2.j("MicroMsg.ExdeviceRankInfoStg", "markNeedDeleteAllData() called", null);
        r4.H(k.g(str.getBytes()).toString() + "FileSelectorUI_LastSelectedTab").C("MMKV_KEY_NEED_DELETE_DB", true);
    }

    public boolean S0(vv1.d dVar, boolean z16) {
        nh5.a.g(null, dVar != null);
        vv1.d dVarX0 = x0(new uv1.d(dVar.field_rankID, dVar.field_appusername, dVar.field_username));
        if (dVarX0 == null) {
            return false;
        }
        dVarX0.field_likecount = dVar.field_likecount;
        dVarX0.field_selfLikeState = dVar.field_selfLikeState;
        update(dVarX0, "rankID", d4.COL_USERNAME);
        if (z16) {
            l3.Na().a("HardDeviceRankInfo", new uv1.d(dVar.field_rankID, dVar.field_appusername, dVar.field_username));
        }
        return true;
    }

    public vv1.d x0(uv1.d dVar) {
        vv1.d dVar2 = null;
        if (dVar == null) {
            m2.e("MicroMsg.ExdeviceRankInfoStg", "hy: param error", null);
            return null;
        }
        String str = String.format("select *, rowid from %s where %s = ? and %s = ? limit 1", "HardDeviceRankInfo", "rankID", d4.COL_USERNAME);
        String[] strArr = new String[2];
        boolean z16 = x8.f182599a;
        String str2 = dVar.f376236a;
        if (str2 == null) {
            str2 = "";
        }
        strArr[0] = str2;
        String str3 = dVar.f376237b;
        strArr[1] = str3 != null ? str3 : "";
        Cursor cursorA = this.f417591d.a(str, strArr, 2);
        if (cursorA == null) {
            m2.e("MicroMsg.ExdeviceRankInfoStg", "Get no rank in DB", null);
            return null;
        }
        if (cursorA.moveToFirst()) {
            dVar2 = new vv1.d();
            dVar2.convertFrom(cursorA);
        }
        cursorA.close();
        return dVar2;
    }
}
