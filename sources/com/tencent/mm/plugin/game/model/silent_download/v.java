package com.tencent.mm.plugin.game.model.silent_download;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;

/* loaded from: classes9.dex */
public class v extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f132031d = {l0.getCreateSQLs(n.f132021p0, "GameSilentDownload")};

    public v(i0 i0Var) {
        super(i0Var, n.f132021p0, "GameSilentDownload", null);
    }

    public boolean G0(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateBatteryState: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_lowBattery = false;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateBatteryState, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean O0(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateDelayState: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_continueDelay = false;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateDelayState, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean R0(String str, int i16) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateForceUpdateFlag: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_forceUpdateFlag = i16;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateForceUpdateFlag, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean S0(String str, boolean z16) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateRunningState: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_isRunning = z16;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateRunningState, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean d1(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateSdcardAvailableState: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_noSdcard = false;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateSdcardAvailableState, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean e1(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateSdcardSpaceState: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_noEnoughSpace = false;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateSdcardSpaceState, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public boolean g1(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "updateWifiState: appid is null", null);
            return false;
        }
        n nVarX0 = x0(str);
        if (nVarX0 == null) {
            return false;
        }
        nVarX0.field_noWifi = false;
        boolean zUpdate = super.update(nVarX0, new String[0]);
        m2.j("MicroMsg.GameSilentDownloadStorage", "updateWifiState, ret:%b", Boolean.valueOf(zUpdate));
        return zUpdate;
    }

    public n x0(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "getDownloadInfo: appid is null", null);
            return null;
        }
        Cursor cursorRawQuery = rawQuery(String.format("select * from %s where %s=?", "GameSilentDownload", "appId"), str);
        if (cursorRawQuery == null) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "cursor is null", null);
            return null;
        }
        if (!cursorRawQuery.moveToFirst()) {
            m2.j("MicroMsg.GameSilentDownloadStorage", "getDownloadInfo appid:%s, no record in DB", str);
            cursorRawQuery.close();
            return null;
        }
        n nVar = new n();
        nVar.convertFrom(cursorRawQuery);
        cursorRawQuery.close();
        return nVar;
    }
}
