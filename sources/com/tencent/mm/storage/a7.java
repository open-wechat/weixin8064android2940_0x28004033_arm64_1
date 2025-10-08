package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class a7 extends ht4.l0 implements s53.t {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f183229f = {ht4.l0.getCreateSQLs(y6.f184796r, "FriendUser")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183230d;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.t0 f183231e;

    public a7(ht4.i0 i0Var) {
        super(i0Var, y6.f184796r, "FriendUser", null);
        this.f183231e = new z6(this);
        this.f183230d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        y6 y6Var = (y6) f0Var;
        if (y6Var == null) {
            return false;
        }
        boolean zInsert = super.insert(y6Var);
        if (!zInsert) {
            return zInsert;
        }
        ht4.t0 t0Var = this.f183231e;
        if (!t0Var.d(y6Var)) {
            return zInsert;
        }
        t0Var.c();
        return zInsert;
    }

    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var) {
        y6 y6Var = (y6) f0Var;
        nh5.a.g("FriendUser NULL !", y6Var != null);
        String str = y6Var.field_encryptUsername;
        if (!(this.f183230d.d("FriendUser", "", y6Var.convertTo()) > 0)) {
            return false;
        }
        ht4.t0 t0Var = this.f183231e;
        if (!t0Var.d(y6Var)) {
            return true;
        }
        t0Var.c();
        return true;
    }

    public y6 x0(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        y6 y6Var = new y6();
        Cursor cursorK = this.f183230d.k("FriendUser", null, "encryptUsername = ?", new String[]{str}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            y6Var.convertFrom(cursorK);
        }
        cursorK.close();
        return y6Var;
    }
}
