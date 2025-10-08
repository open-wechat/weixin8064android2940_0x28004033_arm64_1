package com.tencent.mm.storage;

import android.database.Cursor;

/* loaded from: classes7.dex */
public class x9 extends ht4.l0 implements s53.n0 {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f183898f = {ht4.l0.getCreateSQLs(v9.f183847v, "Stranger")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f183899d;

    /* renamed from: e, reason: collision with root package name */
    public final ht4.t0 f183900e;

    public x9(ht4.i0 i0Var) {
        super(i0Var, v9.f183847v, "Stranger", null);
        this.f183900e = new w9(this);
        this.f183899d = i0Var;
    }

    public v9 G0(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        v9 v9Var = new v9();
        Cursor cursorK = this.f183899d.k("Stranger", null, "encryptUsername = ?", new String[]{str}, null, null, null, 2);
        if (cursorK.moveToFirst()) {
            v9Var.convertFrom(cursorK);
        }
        cursorK.close();
        return v9Var;
    }

    @Override // ht4.l0, ht4.g0
    public boolean insert(ht4.f0 f0Var) {
        v9 v9Var = (v9) f0Var;
        if (v9Var == null) {
            return false;
        }
        boolean zInsert = super.insert(v9Var);
        if (!zInsert) {
            return zInsert;
        }
        ht4.t0 t0Var = this.f183900e;
        if (!t0Var.d(v9Var)) {
            return zInsert;
        }
        t0Var.c();
        return zInsert;
    }

    @Override // ht4.l0
    public boolean replace(ht4.f0 f0Var) {
        v9 v9Var = (v9) f0Var;
        nh5.a.g("stranger NULL !", v9Var != null);
        String str = v9Var.field_encryptUsername;
        if (!(this.f183899d.d("Stranger", "", v9Var.convertTo()) > 0)) {
            return false;
        }
        ht4.t0 t0Var = this.f183900e;
        if (!t0Var.d(v9Var)) {
            return true;
        }
        t0Var.c();
        return true;
    }

    public int x0(String str) {
        int iDelete = this.f183899d.delete("Stranger", "(encryptUsername=?)", new String[]{"" + str});
        if (iDelete > 0) {
            doNotify();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StrangerStorage", "delByEncryptUsername:" + str + " result:" + iDelete, null);
        return iDelete;
    }
}
