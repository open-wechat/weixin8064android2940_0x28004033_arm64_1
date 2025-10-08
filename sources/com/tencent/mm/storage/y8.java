package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;

/* loaded from: classes6.dex */
public class y8 extends ht4.l0 {

    /* renamed from: e */
    public static final String[] f184799e = {ht4.l0.getCreateSQLs(x8.f183897x, "OpenMsgListener")};

    /* renamed from: d */
    public final ht4.i0 f184800d;

    public y8(ht4.i0 i0Var) {
        super(i0Var, x8.f183897x, "OpenMsgListener", null);
        this.f184800d = i0Var;
        i0Var.i("OpenMsgListener", "CREATE INDEX IF NOT EXISTS openMsgListenerAppIdIndex ON OpenMsgListener ( appId )");
        i0Var.i("OpenMsgListener", "CREATE INDEX IF NOT EXISTS openMsgListenerStatusIndex ON OpenMsgListener ( status )");
    }

    public int G0(String str, x8 x8Var) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || x8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x8Var.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenMsgListenerStorage", "wrong argument", null);
            return 0;
        }
        ContentValues contentValuesConvertTo = x8Var.convertTo();
        if (contentValuesConvertTo.size() <= 0) {
            return 0;
        }
        com.tencent.mm.sdk.platformtools.x8.n(str);
        return this.f184800d.e("OpenMsgListener", contentValuesConvertTo, "appId=?", new String[]{str});
    }

    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var) {
        x8 x8Var = (x8) f0Var;
        if (x8Var == null || com.tencent.mm.sdk.platformtools.x8.K0(x8Var.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenMsgListenerStorage", "wrong argument", null);
            return false;
        }
        return this.f184800d.d("OpenMsgListener", x8.f183897x.f264826b, x8Var.convertTo()) > 0;
    }

    public x8 x0(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        ht4.i0 i0Var = this.f184800d;
        com.tencent.mm.sdk.platformtools.x8.n(str);
        Cursor cursorK = i0Var.k("OpenMsgListener", null, "appId=?", new String[]{str}, null, null, null, 2);
        if (!cursorK.moveToFirst()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.OpenMsgListenerStorage", "get null with appId:".concat(str), null);
            cursorK.close();
            return null;
        }
        x8 x8Var = new x8();
        x8Var.convertFrom(cursorK);
        cursorK.close();
        return x8Var;
    }
}
