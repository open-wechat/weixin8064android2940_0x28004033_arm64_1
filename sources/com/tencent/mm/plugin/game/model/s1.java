package com.tencent.mm.plugin.game.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;

/* loaded from: classes6.dex */
public class s1 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f132003d = {ht4.l0.getCreateSQLs(r1.f131994p, "GamePBCache")};

    public s1(ht4.i0 i0Var) {
        super(i0Var, r1.f131994p, "GamePBCache", null);
    }

    public boolean G0(String str) {
        if (x8.K0(str)) {
            return false;
        }
        r1 r1Var = new r1();
        r1Var.field_key = str;
        return super.delete(r1Var, new String[0]);
    }

    public byte[] O0(String str) {
        if (x8.K0(str) || !com.tencent.mm.sdk.platformtools.k2.d().equals(com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("game_center_pref", 0).getString("game_center_pref_lang", com.tencent.mm.sdk.platformtools.k2.d()))) {
            return null;
        }
        r1 r1Var = new r1();
        r1Var.field_key = str;
        if (super.get(r1Var, new String[0])) {
            return r1Var.field_value;
        }
        return null;
    }

    public boolean R0(String str, com.tencent.mm.protobuf.f fVar) {
        if (!x8.K0(str) && fVar != null) {
            try {
                return S0(str, fVar.toByteArray());
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBCacheStorage", "Saving Failed: %s", e16.getMessage());
            }
        }
        return false;
    }

    public boolean S0(String str, byte[] bArr) {
        boolean zInsert;
        if (bArr == null) {
            return false;
        }
        r1 r1Var = new r1();
        r1Var.field_key = str;
        if (super.get(r1Var, new String[0])) {
            r1Var.field_value = bArr;
            zInsert = super.update(r1Var, new String[0]);
        } else {
            r1Var.field_value = bArr;
            zInsert = super.insert(r1Var);
        }
        if (!zInsert) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GamePBCacheStorage", "Saving cache failed (update or insert)", null);
        }
        return zInsert;
    }

    public void x0(String str) {
        String str2 = "delete from GamePBCache where key like '%" + str + "'";
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GamePBCacheStorage", "deleteDataWithSuffix, ret:%b, sql: %s", Boolean.valueOf(execSQL("GameHaowanMedia", str2)), str2);
    }
}
