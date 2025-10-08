package com.tencent.mm.plugin.finder.storage;

import android.content.ContentValues;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes8.dex */
public final class uc0 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f120503e = {ht4.l0.getCreateSQLs(tc0.f120451z, "FinderSnsKeyWordsJumpConfig")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f120504d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc0(ht4.i0 db6) {
        super(db6, tc0.f120451z, "FinderSnsKeyWordsJumpConfig", gl.x4.f253547o);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = tc0.f120451z;
        this.f120504d = db6;
    }

    public final int G0(boolean z16) {
        int iDelete = this.f120504d.delete("FinderSnsKeyWordsJumpConfig", null, null);
        if (z16) {
            doNotify("SnsHotWord remove data");
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSnsKeyWordsStorage", "removeAllInfo , result:" + iDelete, null);
        return iDelete;
    }

    public final void x0(tc0 info) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(info, "info");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSnsKeyWordsStorage", "insert, localId:" + info.field_localId, null);
        String str = "select *, rowid from FinderSnsKeyWordsJumpConfig where localId = '" + info.field_localId + "' ";
        ht4.i0 i0Var = this.f120504d;
        Cursor cursorJ = i0Var.j(str, null);
        try {
            boolean z16 = cursorJ.getCount() > 0;
            ai5.b.a(cursorJ, null);
            if (!z16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSnsKeyWordsStorage", "insert, result:" + super.insertNotify(info, false), null);
                return;
            }
            ContentValues contentValuesConvertTo = info.convertTo();
            contentValuesConvertTo.remove("rowid");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSnsKeyWordsStorage", "update, result:" + i0Var.e("FinderSnsKeyWordsJumpConfig", contentValuesConvertTo, "localId=?", new String[]{"" + info.field_localId}), null);
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(cursorJ, th6);
                throw th7;
            }
        }
    }
}
