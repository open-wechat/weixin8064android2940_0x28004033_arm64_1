package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;

/* loaded from: classes7.dex */
public class h9 extends ht4.q0 implements s53.j0 {

    /* renamed from: e */
    public static final String[] f183461e = {"CREATE TABLE IF NOT EXISTS role_info ( id TEXT PRIMARY KEY, name TEXT, status INT, text_reserved1 TEXT, text_reserved2 TEXT, text_reserved3 TEXT, text_reserved4 TEXT, int_reserved1 INT, int_reserved2 INT, int_reserved3 INT, int_reserved4 INT )"};

    /* renamed from: d */
    public final ht4.i0 f183462d;

    public h9(xu4.a0 a0Var) {
        this.f183462d = null;
        this.f183462d = a0Var;
    }

    public void G0(g9 g9Var) {
        ContentValues contentValuesB = g9Var.b();
        if (contentValuesB.size() > 0) {
            if (((xu4.a0) this.f183462d).e("role_info", contentValuesB, "name like ?", new String[]{g9Var.f183412b}) > 0) {
                doNotify();
            }
        }
    }

    public void e(String str) {
        nh5.a.g(null, str.length() > 0);
        if (((xu4.a0) this.f183462d).delete("role_info", "name=?", new String[]{str}) > 0) {
            doNotify();
        }
    }

    public g9 e0(String str) {
        g9 g9Var = null;
        if (str != null && str.length() > 0) {
            g9 g9Var2 = new g9();
            Cursor cursorK = ((xu4.a0) this.f183462d).k("role_info", null, "name LIKE ?", new String[]{"%".concat(str)}, null, null, null, 2);
            if (cursorK.moveToFirst()) {
                g9Var2.a(cursorK);
                g9Var = g9Var2;
            }
            cursorK.close();
        }
        return g9Var;
    }

    public g9 q0(String str) {
        g9 g9Var = null;
        nh5.a.g(null, str != null && str.length() > 0);
        g9 g9Var2 = new g9();
        Cursor cursorK = ((xu4.a0) this.f183462d).k("role_info", null, "name= ?", new String[]{str}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            g9Var2.a(cursorK);
            g9Var = g9Var2;
        }
        cursorK.close();
        return g9Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x002a, code lost:
    
        if ((r0 == 13) != false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean s0(java.lang.String r5) {
        /*
            r4 = this;
            com.tencent.mm.storage.g9 r0 = r4.q0(r5)
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L2d
            int r0 = r0.f183415e
            r3 = 4
            if (r0 != r3) goto Lf
            r3 = r1
            goto L10
        Lf:
            r3 = r2
        L10:
            if (r3 != 0) goto L2c
            r3 = 5
            if (r0 != r3) goto L17
            r3 = r1
            goto L18
        L17:
            r3 = r2
        L18:
            if (r3 != 0) goto L2c
            r3 = 9
            if (r0 != r3) goto L20
            r3 = r1
            goto L21
        L20:
            r3 = r2
        L21:
            if (r3 != 0) goto L2c
            r3 = 13
            if (r0 != r3) goto L29
            r0 = r1
            goto L2a
        L29:
            r0 = r2
        L2a:
            if (r0 == 0) goto L2d
        L2c:
            return r1
        L2d:
            java.lang.String r0 = "@"
            int r0 = r5.indexOf(r0)
            java.lang.String r3 = ""
            if (r0 < 0) goto L3f
            r5.substring(r2, r0)
            java.lang.String r0 = r5.substring(r0)
            goto L40
        L3f:
            r0 = r3
        L40:
            if (r0 == 0) goto L43
            r3 = r0
        L43:
            com.tencent.mm.storage.g9 r0 = r4.e0(r3)
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.f183412b
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L52
            goto L53
        L52:
            r1 = r2
        L53:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.h9.s0(java.lang.String):boolean");
    }

    public final void t0(g9 g9Var) {
        g9Var.f183411a = 135;
        ContentValues contentValuesB = g9Var.b();
        if (contentValuesB.size() <= 0 || ((xu4.a0) this.f183462d).y("role_info", gl.d4.COL_ID, contentValuesB, false) == 0) {
            return;
        }
        doNotify();
    }

    public void x0(String str, int i16) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RoleStorage", "insert role info failed: empty user", null);
        } else if (q0(str) == null) {
            t0(new g9(str, true, true, i16));
        }
    }
}
