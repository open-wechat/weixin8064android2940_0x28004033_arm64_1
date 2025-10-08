package wv1;

import android.database.Cursor;
import com.tencent.mm.plugin.exdevice.model.l3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import ht4.i0;
import ht4.l0;

/* loaded from: classes7.dex */
public class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f417587e = {l0.getCreateSQLs(vv1.a.f386255r, "HardDeviceChampionInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final i0 f417588d;

    public b(i0 i0Var) {
        super(i0Var, vv1.a.f386255r, "HardDeviceChampionInfo", null);
        this.f417588d = i0Var;
        i0Var.i("HardDeviceChampionInfo", "CREATE INDEX IF NOT EXISTS ExdeviceRankChampionInfoRankIdAppNameIndex ON HardDeviceChampionInfo ( username )");
    }

    public boolean G0(vv1.a aVar, boolean z16) {
        nh5.a.g(null, aVar != null);
        if (update(aVar, d4.COL_USERNAME)) {
            if (z16) {
                l3.Na().a("HardDeviceChampionInfo", new uv1.d(null, null, aVar.field_username));
            }
            return true;
        }
        if (!insert(aVar)) {
            m2.s("MicroMsg.ExdeviceRankChampionStg", "hy: insert or update failed", null);
            return false;
        }
        if (z16) {
            l3.Na().a("HardDeviceChampionInfo", new uv1.d(null, null, aVar.field_username));
        }
        return true;
    }

    public vv1.a x0(String str) {
        String str2 = String.format("select *, rowid from %s where %s = ? limit 1", "HardDeviceChampionInfo", d4.COL_USERNAME);
        String[] strArr = new String[1];
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        strArr[0] = str;
        Cursor cursorA = this.f417588d.a(str2, strArr, 2);
        vv1.a aVar = null;
        if (cursorA == null) {
            m2.e("MicroMsg.ExdeviceRankChampionStg", "Get no rank in DB", null);
            return null;
        }
        if (cursorA.moveToFirst()) {
            aVar = new vv1.a();
            aVar.convertFrom(cursorA);
        }
        cursorA.close();
        return aVar;
    }
}
