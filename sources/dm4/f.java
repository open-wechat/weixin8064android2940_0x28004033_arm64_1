package dm4;

import android.database.Cursor;
import com.tencent.mm.plugin.wepkg.utils.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.dc;
import ht4.l0;
import rg0.j1;
import xu4.a0;

/* loaded from: classes6.dex */
public class f extends l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f215007f = {l0.getCreateSQLs(e.f215006v1, "WepkgVersion")};

    /* renamed from: g, reason: collision with root package name */
    public static volatile f f215008g = null;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f215009d;

    /* renamed from: e, reason: collision with root package name */
    public final a0 f215010e;

    public f(a0 a0Var) {
        super(a0Var, e.f215006v1, "WepkgVersion", dc.G);
        this.f215010e = a0Var;
        boolean z16 = a0Var != null;
        this.f215009d = z16;
        if (z16) {
            return;
        }
        m2.e("MicroMsg.Wepkg.WepkgVersionStorage", "storage can not work!!!", null);
    }

    public static f S0() {
        if (!j1.a()) {
            return new f(null);
        }
        if (f215008g == null) {
            synchronized (f.class) {
                if (f215008g == null || !f215008g.f215009d) {
                    f215008g = new f(j1.u().f345459f);
                }
            }
        }
        return f215008g;
    }

    public boolean G0(String str) {
        if (!this.f215009d || x8.K0(str)) {
            return false;
        }
        e eVar = new e();
        eVar.field_pkgId = str;
        boolean zDelete = super.delete(eVar, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "deleteRecordByPkgid pkgid:%s, ret:%s", str, Boolean.valueOf(zDelete));
        return zDelete;
    }

    public e O0(String str) {
        if (this.f215009d && !x8.K0(str)) {
            Cursor cursorRawQuery = rawQuery(String.format("select * from %s where %s=?", "WepkgVersion", "pkgId"), str);
            if (cursorRawQuery.moveToFirst()) {
                e eVar = new e();
                eVar.convertFrom(cursorRawQuery);
                cursorRawQuery.close();
                m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "getRecordByPkgid exist record in DB, pkgid:%s, version:%s", eVar.field_pkgId, eVar.field_version);
                return eVar;
            }
            m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "getRecordByPkgid pkgid:%s, no record in DB", str);
            cursorRawQuery.close();
        }
        return null;
    }

    public e R0(String str) {
        if (this.f215009d && !x8.K0(str)) {
            Cursor cursorRawQuery = rawQuery(String.format("select * from %s where %s=? and %s=0", "WepkgVersion", "pkgId", "disable"), str);
            if (cursorRawQuery.moveToFirst()) {
                e eVar = new e();
                eVar.convertFrom(cursorRawQuery);
                cursorRawQuery.close();
                m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "getRecordByPkgidWithAble exist record in DB, pkgid:%s, version:%s, disableWvCache:%s, clearPkgTime:%s, checkIntervalTime:%s, domain:%s, bigPackageReady:%s, preloadFilesReady:%s, preloadFilesAtomic:%s, disable:%s", eVar.field_pkgId, eVar.field_version, Boolean.valueOf(eVar.field_disableWvCache), Long.valueOf(eVar.field_clearPkgTime), Long.valueOf(eVar.field_checkIntervalTime), eVar.field_domain, Boolean.valueOf(eVar.field_bigPackageReady), Boolean.valueOf(eVar.field_preloadFilesReady), Boolean.valueOf(eVar.field_preloadFilesAtomic), Boolean.valueOf(eVar.field_disable));
                Object obj = n.f178285a;
                eVar.field_accessTime = x8.i1();
                super.update(eVar, new String[0]);
                return eVar;
            }
            m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "getRecordByPkgidWithAble pkgid:%s, no record in DB", str);
            cursorRawQuery.close();
        }
        return null;
    }

    public boolean d1(String str) {
        if (!this.f215009d || x8.K0(str)) {
            return false;
        }
        e eVarO0 = O0(str);
        if (eVarO0 == null) {
            return true;
        }
        eVarO0.field_disable = true;
        boolean zUpdate = super.update(eVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "setWepkgDisable pkgid:%s, ret:%s", str, Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean e1(String str, String str2, boolean z16) {
        e eVarO0;
        if (!this.f215009d || x8.K0(str) || (eVarO0 = O0(str)) == null) {
            return false;
        }
        eVarO0.field_bigPackageReady = z16;
        eVarO0.field_pkgPath = str2;
        boolean zUpdate = super.update(eVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "updateBigPackageReady pkgid:%s, pkgPath:%s, bigPackageReady:%b, ret:%s", str, str2, Boolean.valueOf(z16), Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean g1(String str) {
        e eVarO0;
        if (!this.f215009d || (eVarO0 = O0(str)) == null) {
            return false;
        }
        Object obj = n.f178285a;
        eVarO0.field_nextCheckTime = x8.i1() + eVarO0.field_checkIntervalTime;
        boolean zUpdate = super.update(eVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "updateCheckTime pkgid:%s, ret:%s", str, Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean m1(String str, boolean z16, long j16, long j17) {
        e eVarO0;
        if (!this.f215009d || (eVarO0 = O0(str)) == null) {
            return false;
        }
        eVarO0.field_disableWvCache = z16;
        eVarO0.field_clearPkgTime = j16;
        eVarO0.field_nextCheckTime = (eVarO0.field_nextCheckTime - eVarO0.field_checkIntervalTime) + j17;
        eVarO0.field_checkIntervalTime = j17;
        eVarO0.field_disable = false;
        boolean zUpdate = super.update(eVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "updateConfigInfo pkgid:%s, disableWvCache:%s, clearPkgTime:%s, checkIntervalTime:%s, ret:%s", str, Boolean.valueOf(z16), Long.valueOf(j16), Long.valueOf(j17), Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean r1(String str) {
        e eVarO0;
        if (!this.f215009d || x8.K0(str) || (eVarO0 = O0(str)) == null) {
            return false;
        }
        eVarO0.field_createTime = 0L;
        boolean zUpdate = super.update(eVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "updateCreateTimeToZero pkgid:%s, ret:%s", str, Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean v1(String str, boolean z16) {
        e eVarO0;
        if (!this.f215009d || x8.K0(str) || (eVarO0 = O0(str)) == null) {
            return false;
        }
        eVarO0.field_preloadFilesReady = z16;
        boolean zUpdate = super.update(eVarO0, new String[0]);
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "updatePreloadFilesReady pkgid:%s, preloadFilesReady:%b, ret:%s", str, Boolean.valueOf(z16), Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public final boolean x0(String str) {
        if (!this.f215009d || x8.K0(str)) {
            return false;
        }
        m2.j("MicroMsg.Wepkg.WepkgVersionStorage", "WepkgVersionRecord addAutoDownloadCount ret:%s", Boolean.valueOf(execSQL("WepkgVersion", String.format("update %s set %s=%s+1 where %s='%s'", "WepkgVersion", "autoDownloadCount", "autoDownloadCount", "pkgId", str))));
        return true;
    }
}
