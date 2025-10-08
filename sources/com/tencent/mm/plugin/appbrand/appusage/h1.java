package com.tencent.mm.plugin.appbrand.appusage;

import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class h1 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f72044e = {ht4.l0.getCreateSQLs(f1.f72022s, "AppBrandLocalUsageRecord")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f72045d;

    public h1(ht4.i0 i0Var) {
        super(i0Var, f1.f72022s, "AppBrandLocalUsageRecord", gl.a0.f248089h);
        this.f72045d = i0Var;
    }

    @Override // ht4.l0, ht4.g0
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public boolean delete(f1 f1Var, boolean z16, String... strArr) {
        if (z16) {
            return super.delete(f1Var, z16, strArr);
        }
        if (!get(f1Var, strArr)) {
            return false;
        }
        super.delete(f1Var, z16, strArr);
        return !get(f1Var, strArr);
    }

    public boolean x0(String str, int i16, g1 g1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandLocalUsageStorage", "addUsage, username %s, type %d, scene %s", str, Integer.valueOf(i16), g1Var);
        if (x8.K0(str)) {
            return false;
        }
        f1 f1Var = new f1();
        f1Var.field_username = str;
        f1Var.field_versionType = i16;
        String[] strArr = f1.f72021r;
        if (super.get(f1Var, strArr)) {
            f1Var.field_updateTime = x8.i1();
            boolean zUpdate = super.update(f1Var.systemRowid, f1Var, false);
            if (zUpdate) {
                doNotify("single", 3, null);
            }
            return zUpdate;
        }
        f1Var.field_updateTime = x8.i1();
        super.insertNotify(f1Var, false);
        boolean z16 = super.get(f1Var, strArr);
        if (z16) {
            this.f72045d.i("AppBrandLocalUsageRecord", "delete from AppBrandLocalUsageRecord where rowid not in ( select rowid from AppBrandLocalUsageRecord order by updateTime desc  limit " + AppBrandGlobalSystemConfig.b().f72799v + " offset 0)");
            doNotify("single", 2, null);
        }
        return z16;
    }
}
