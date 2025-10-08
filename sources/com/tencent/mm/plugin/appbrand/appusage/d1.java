package com.tencent.mm.plugin.appbrand.appusage;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class d1 extends ht4.l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f72005e = {ht4.l0.getCreateSQLs(b.f71983r, "AppBrandAppLaunchUsernameDuplicateRecord2")};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f72006d;

    public d1(ht4.i0 i0Var) {
        super(i0Var, b.f71983r, "AppBrandAppLaunchUsernameDuplicateRecord2", gl.r.f252119h);
        this.f72006d = i0Var;
    }

    public boolean G0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        b bVar = new b();
        bVar.field_username = str;
        bVar.field_usernameHash = str.hashCode();
        return super.delete(bVar, "usernameHash");
    }

    public final boolean O0(String str, long j16) {
        if (x8.K0(str)) {
            return false;
        }
        b bVar = new b();
        bVar.field_usernameHash = str.hashCode();
        bVar.field_username = str;
        boolean z16 = get(bVar, new String[0]);
        bVar.field_updateTime = j16;
        return z16 ? update(bVar, new String[0]) : insert(bVar);
    }

    public boolean x0(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        b bVar = new b();
        bVar.field_usernameHash = str.hashCode();
        if (!get(bVar, "usernameHash") || (str2 = bVar.field_username) == null || !str2.equals(str)) {
            bVar = null;
        }
        return bVar != null && bVar.field_updateTime > 0;
    }
}
