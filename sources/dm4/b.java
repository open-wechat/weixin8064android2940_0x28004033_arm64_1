package dm4;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import gl.xb;
import ht4.i0;
import ht4.l0;
import rg0.j1;

/* loaded from: classes6.dex */
public class b extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static b f214999f;

    /* renamed from: d, reason: collision with root package name */
    public final i0 f215001d;

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f214998e = {l0.getCreateSQLs(a.B, "WePkgDiffPackage")};

    /* renamed from: g, reason: collision with root package name */
    public static final Object f215000g = new Object();

    public b(i0 i0Var) {
        super(i0Var, a.B, "WePkgDiffPackage", xb.f253658p);
        this.f215001d = i0Var;
    }

    public static b G0() {
        if (f214999f == null) {
            synchronized (f215000g) {
                b bVar = f214999f;
                if (bVar != null) {
                    if (!(bVar.f215001d != null)) {
                    }
                }
                f214999f = new b(j1.u().f345459f);
            }
        }
        return f214999f;
    }

    public boolean e(String str) {
        if (!(this.f215001d != null) || x8.K0(str)) {
            return false;
        }
        return execSQL("WePkgDiffPackage", String.format("delete from %s where %s=%s", "WePkgDiffPackage", "pkgId", "'" + str + "'"));
    }

    public a x0(String str) {
        if (!(this.f215001d != null) || x8.K0(str)) {
            return null;
        }
        Cursor cursorRawQuery = rawQuery(String.format("select * from %s where %s=%s", "WePkgDiffPackage", "pkgId", "'" + str + "'"), new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        if (!cursorRawQuery.moveToFirst()) {
            cursorRawQuery.close();
            return null;
        }
        a aVar = new a();
        aVar.convertFrom(cursorRawQuery);
        cursorRawQuery.close();
        return aVar;
    }
}
