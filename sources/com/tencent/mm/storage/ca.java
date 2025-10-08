package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes6.dex */
public class ca extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f183305e = {ht4.l0.getCreateSQLs(ba.f183290r, "UserOpenIdInApp")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183306d;

    public ca(ht4.i0 i0Var) {
        super(i0Var, ba.f183290r, "UserOpenIdInApp", null);
        this.f183306d = i0Var;
        i0Var.i("UserOpenIdInApp", "CREATE INDEX IF NOT EXISTS userOpenIdInAppAppIdUsernameIndex ON UserOpenIdInApp ( appId,username )");
        i0Var.i("UserOpenIdInApp", "CREATE INDEX IF NOT EXISTS userOpenIdInAppOpenIdIndex ON UserOpenIdInApp ( openId )");
    }

    public ba G0(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        ht4.i0 i0Var = this.f183306d;
        com.tencent.mm.sdk.platformtools.x8.n(str);
        Cursor cursorK = i0Var.k("UserOpenIdInApp", null, "openId=?", new String[]{str}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.UserOpenIdInAppStorage", "get null with openId:".concat(str), null);
            cursorK.close();
            return null;
        }
        ba baVar = new ba();
        baVar.convertFrom(cursorK);
        cursorK.close();
        return baVar;
    }

    @Override // ht4.l0
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public boolean replace(ba baVar) {
        if (baVar == null || com.tencent.mm.sdk.platformtools.x8.K0(baVar.field_appId) || com.tencent.mm.sdk.platformtools.x8.K0(baVar.field_openId) || com.tencent.mm.sdk.platformtools.x8.K0(baVar.field_username)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.UserOpenIdInAppStorage", "wrong argument", null);
            return false;
        }
        return this.f183306d.d("UserOpenIdInApp", ba.f183290r.f264826b, baVar.convertTo()) > 0;
    }

    public ba x0(String str, String str2) {
        if (str == null || str.length() <= 0 || str2 == null || str2.length() <= 0) {
            return null;
        }
        ht4.i0 i0Var = this.f183306d;
        com.tencent.mm.sdk.platformtools.x8.n(str);
        com.tencent.mm.sdk.platformtools.x8.n(str2);
        Cursor cursorK = i0Var.k("UserOpenIdInApp", null, "appId=? and username=? ", new String[]{str, str2}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.scanner.UserOpenIdInAppStorage", "get null with appId-%s, username-%s:", str, str2);
            cursorK.close();
            return null;
        }
        ba baVar = new ba();
        baVar.convertFrom(cursorK);
        cursorK.close();
        return baVar;
    }
}
