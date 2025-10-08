package dm4;

import android.database.Cursor;
import com.tencent.mm.plugin.wepkg.model.WepkgPreloadFile;
import com.tencent.mm.plugin.wepkg.utils.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.cc;
import ht4.l0;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;
import xu4.a0;

/* loaded from: classes6.dex */
public class d extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f215002f = {l0.getCreateSQLs(c.N, "WepkgPreloadFiles")};

    /* renamed from: g, reason: collision with root package name */
    public static volatile d f215003g = null;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f215004d;

    /* renamed from: e, reason: collision with root package name */
    public final a0 f215005e;

    public d(a0 a0Var) {
        super(a0Var, c.N, "WepkgPreloadFiles", cc.f248792v);
        this.f215005e = a0Var;
        boolean z16 = a0Var != null;
        this.f215004d = z16;
        if (z16) {
            return;
        }
        m2.e("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "storage can not work!!!", null);
    }

    public static d R0() {
        if (!j1.a()) {
            return new d(null);
        }
        if (f215003g == null) {
            synchronized (d.class) {
                if (f215003g == null || !f215003g.f215004d) {
                    f215003g = new d(j1.u().f345459f);
                }
            }
        }
        return f215003g;
    }

    public List G0(String str) {
        if (!this.f215004d && x8.K0(str)) {
            return null;
        }
        String str2 = String.format("select * from %s where %s=? and %s=0", "WepkgPreloadFiles", "pkgId", "completeDownload");
        Cursor cursorRawQuery = rawQuery(str2, str);
        m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "getNeedDownloadPreLoadFileList queryStr:%s", str2);
        if (cursorRawQuery == null) {
            m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "cursor is null", null);
            return null;
        }
        if (!cursorRawQuery.moveToFirst()) {
            cursorRawQuery.close();
            m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "no record", null);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        do {
            WepkgPreloadFile wepkgPreloadFile = new WepkgPreloadFile();
            c cVar = new c();
            cVar.convertFrom(cursorRawQuery);
            wepkgPreloadFile.b(cVar);
            arrayList.add(wepkgPreloadFile);
        } while (cursorRawQuery.moveToNext());
        cursorRawQuery.close();
        m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "record list size:%s", Integer.valueOf(arrayList.size()));
        return arrayList;
    }

    public c O0(String str, String str2) {
        if (this.f215004d && !x8.K0(str) && !x8.K0(str2)) {
            Cursor cursorRawQuery = rawQuery(String.format("select * from %s where %s=?", "WepkgPreloadFiles", "key"), n.c(str, str2));
            if (cursorRawQuery.moveToFirst()) {
                c cVar = new c();
                cVar.convertFrom(cursorRawQuery);
                cursorRawQuery.close();
                m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "getRecordByRid exist record in DB, pkgid:%s, rid:%s, version:%s", cVar.field_pkgId, cVar.field_rid, cVar.field_version);
                return cVar;
            }
            m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "getRecordByRid pkgid:%s, rid:%s, no record in DB", str, str2);
            cursorRawQuery.close();
        }
        return null;
    }

    public boolean S0(String str, String str2, String str3, boolean z16) {
        c cVarO0;
        if (!this.f215004d || x8.K0(str) || x8.K0(str2) || (cVarO0 = O0(str, str2)) == null) {
            return false;
        }
        cVarO0.field_completeDownload = z16;
        cVarO0.field_filePath = str3;
        boolean zUpdate = super.update(cVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "updateDownloadCompleteState pkgid:%s, rid:%s, completeDownload:%s, filePath:%s, ret:%s", str, str2, Boolean.valueOf(z16), str3, Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean x0(String str) {
        if (!this.f215004d || x8.K0(str)) {
            return false;
        }
        c cVar = new c();
        cVar.field_pkgId = str;
        boolean zDelete = super.delete(cVar, "pkgId");
        m2.j("MicroMsg.Wepkg.WepkgPreloadFilesStorage", "deleteRecordByPkgid pkgid:%s, ret:%s", str, Boolean.valueOf(zDelete));
        return zDelete;
    }
}
