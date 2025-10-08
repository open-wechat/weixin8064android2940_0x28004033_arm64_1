package com.tencent.mm.plugin.appbrand.backgroundfetch;

import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;

/* loaded from: classes4.dex */
public class b0 extends ht4.l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f72386d = {ht4.l0.getCreateSQLs(a0.f72385p, "AppBrandBackgroundFetchDataToken")};

    public b0(ht4.i0 i0Var) {
        super(i0Var, a0.f72385p, "AppBrandBackgroundFetchDataToken", null);
    }

    public boolean e(String str) {
        if (x8.K0(str)) {
            return true;
        }
        a0 a0Var = new a0();
        a0Var.field_username = str;
        return super.delete(a0Var, d4.COL_USERNAME);
    }

    public AppBrandBackgroundFetchDataTokenParcel get(String str) {
        if (x8.K0(str)) {
            return null;
        }
        a0 a0Var = new a0();
        a0Var.field_username = str;
        if (!super.get(a0Var, d4.COL_USERNAME)) {
            return null;
        }
        AppBrandBackgroundFetchDataTokenParcel appBrandBackgroundFetchDataTokenParcel = new AppBrandBackgroundFetchDataTokenParcel();
        appBrandBackgroundFetchDataTokenParcel.f72378d = a0Var.field_username;
        appBrandBackgroundFetchDataTokenParcel.f72379e = a0Var.field_token;
        return appBrandBackgroundFetchDataTokenParcel;
    }

    public boolean x2(String str, String str2) {
        if (x8.K0(str) || str2 == null) {
            return true;
        }
        ht4.f0 f0Var = null;
        if (!x8.K0(str)) {
            a0 a0Var = new a0();
            a0Var.field_username = str;
            if (super.get(a0Var, d4.COL_USERNAME)) {
                f0Var = a0Var;
            }
        }
        if (str2.isEmpty()) {
            if (f0Var == null) {
                return true;
            }
            return super.delete(f0Var, d4.COL_USERNAME);
        }
        a0 a0Var2 = new a0();
        a0Var2.field_username = str;
        a0Var2.field_token = str2;
        return f0Var == null ? super.insert(a0Var2) : super.update(a0Var2, d4.COL_USERNAME);
    }
}
