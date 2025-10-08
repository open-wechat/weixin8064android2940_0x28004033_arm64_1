package com.tencent.mm.plugin.game.model;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;
import gl.l5;

/* loaded from: classes4.dex */
public class p1 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f131969d = {ht4.l0.getCreateSQLs(l5.f250762n, "GameMsgRelativeContent")};

    public p1(ht4.i0 i0Var) {
        super(i0Var, l5.f250762n, "GameMsgRelativeContent", null);
    }

    public l5 x0(String str) {
        l5 l5Var = null;
        if (x8.K0(str)) {
            return null;
        }
        Cursor cursorRawQuery = rawQuery("select * from GameMsgRelativeContent where contentId = \"" + str + "\"", new String[0]);
        if (cursorRawQuery == null) {
            return null;
        }
        if (cursorRawQuery.moveToFirst()) {
            l5Var = new l5();
            l5Var.convertFrom(cursorRawQuery);
        }
        cursorRawQuery.close();
        return l5Var;
    }
}
