package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import gl.sc;

/* loaded from: classes4.dex */
public final class nb extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f71293e;

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f71294d;

    static {
        ht4.e0 e0Var = mb.f71283r;
        f71293e = mb.f71284s;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(ht4.i0 db6) {
        super(db6, mb.f71283r, "WxaVersionTemplateIdMapping", sc.f252536h);
        kotlin.jvm.internal.o.g(db6, "db");
        ht4.e0 e0Var = mb.f71283r;
        this.f71294d = db6;
    }

    public final boolean G0(String str, int i16, long j16) {
        if (str == null || str.length() == 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaVersionTemplateIdMappingStorage", "setTemplateId(appId:" + str + ", appVersion:" + i16 + ", templateId:" + j16 + ')', null);
        synchronized (this) {
            Cursor cursorJ = this.f71294d.j("select count(*) from " + getTableName() + " where appId=? and appVersion=? and templateId=?", new String[]{str, String.valueOf(i16), String.valueOf(j16)});
            if (cursorJ != null) {
                try {
                    i = cursorJ.moveToFirst() ? cursorJ.getInt(0) : 0;
                    ai5.b.a(cursorJ, null);
                } finally {
                }
            }
            if (i > 0) {
                return true;
            }
            mb mbVar = new mb();
            mbVar.field_appId = str;
            mbVar.field_appVersion = i16;
            mbVar.field_templateId = j16;
            return super.insertNotify(mbVar, true);
        }
    }

    public final int x0(String str, int i16) {
        int iDelete;
        if (str == null || str.length() == 0) {
            return 0;
        }
        synchronized (this) {
            iDelete = this.f71294d.delete(getTableName(), "appId=? and appVersion<?", new String[]{str, String.valueOf(i16)});
        }
        return iDelete;
    }
}
