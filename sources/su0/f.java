package su0;

import android.content.ContentValues;
import gl.d4;
import ht4.q0;
import xu4.a0;

/* loaded from: classes7.dex */
public class f extends q0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f358979e = {"CREATE TABLE IF NOT EXISTS getcontactinfov2 ( username text  PRIMARY KEY , inserttime long  , type int  , lastgettime int  , reserved1 int  , reserved2 int  , reserved3 text  , reserved4 text  ) "};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f358980d;

    public f(a0 a0Var) {
        this.f358980d = a0Var;
    }

    public boolean e0(String str) {
        if (this.f358980d.delete("getcontactinfov2", "username= ?", new String[]{"" + str}) <= 0) {
            return false;
        }
        doNotify(str);
        return true;
    }

    public boolean q0(e eVar) {
        if (eVar == null) {
            return false;
        }
        eVar.f358978i = -1;
        ContentValues contentValues = new ContentValues();
        if ((eVar.f358978i & 1) != 0) {
            String str = eVar.f358970a;
            if (str == null) {
                str = "";
            }
            contentValues.put(d4.COL_USERNAME, str);
        }
        if ((eVar.f358978i & 2) != 0) {
            contentValues.put("inserttime", Long.valueOf(eVar.f358971b));
        }
        if ((eVar.f358978i & 4) != 0) {
            contentValues.put("type", Integer.valueOf(eVar.f358972c));
        }
        if ((eVar.f358978i & 8) != 0) {
            contentValues.put("lastgettime", Integer.valueOf(eVar.f358973d));
        }
        if ((eVar.f358978i & 16) != 0) {
            contentValues.put("reserved1", Integer.valueOf(eVar.f358974e));
        }
        if ((eVar.f358978i & 32) != 0) {
            contentValues.put("reserved2", Integer.valueOf(eVar.f358975f));
        }
        if ((eVar.f358978i & 64) != 0) {
            String str2 = eVar.f358976g;
            if (str2 == null) {
                str2 = "";
            }
            contentValues.put("reserved3", str2);
        }
        if ((eVar.f358978i & 128) != 0) {
            String str3 = eVar.f358977h;
            if (str3 == null) {
                str3 = "";
            }
            contentValues.put("reserved4", str3);
        }
        if (((int) this.f358980d.d("getcontactinfov2", d4.COL_USERNAME, contentValues)) == -1) {
            return false;
        }
        String str4 = eVar.f358970a;
        doNotify(str4 != null ? str4 : "");
        return true;
    }
}
