package com.tencent.mm.modelavatar;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes11.dex */
public class n0 extends ht4.q0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f66394e = {"CREATE TABLE IF NOT EXISTS hdheadimginfo ( username text  PRIMARY KEY , imgwidth int  , imgheigth int  , imgformat text  , totallen int  , startpos int  , headimgtype int  , reserved1 text  , reserved2 text  , reserved3 int  , reserved4 int  ) "};

    /* renamed from: d, reason: collision with root package name */
    public final xu4.a0 f66395d;

    public n0(xu4.a0 a0Var) {
        this.f66395d = a0Var;
    }

    public m0 e0(String str) {
        StringBuilder sb6 = new StringBuilder("select hdheadimginfo.username,hdheadimginfo.imgwidth,hdheadimginfo.imgheigth,hdheadimginfo.imgformat,hdheadimginfo.totallen,hdheadimginfo.startpos,hdheadimginfo.headimgtype,hdheadimginfo.reserved1,hdheadimginfo.reserved2,hdheadimginfo.reserved3,hdheadimginfo.reserved4 from hdheadimginfo   where hdheadimginfo.username = \"");
        String str2 = "" + str;
        x8.n(str2);
        sb6.append(str2);
        sb6.append("\"");
        m0 m0Var = null;
        Cursor cursorA = this.f66395d.a(sb6.toString(), null, 2);
        if (cursorA == null) {
            return null;
        }
        if (cursorA.moveToFirst()) {
            m0Var = new m0();
            m0Var.f66378a = cursorA.getString(0);
            m0Var.f66379b = cursorA.getInt(1);
            m0Var.f66380c = cursorA.getInt(2);
            m0Var.f66381d = cursorA.getString(3);
            m0Var.f66382e = cursorA.getInt(4);
            m0Var.f66383f = cursorA.getInt(5);
            m0Var.f66384g = cursorA.getInt(6);
            m0Var.f66385h = cursorA.getString(7);
            m0Var.f66386i = cursorA.getString(8);
            m0Var.f66387j = cursorA.getInt(9);
            m0Var.f66388k = cursorA.getInt(10);
        }
        cursorA.close();
        return m0Var;
    }
}
