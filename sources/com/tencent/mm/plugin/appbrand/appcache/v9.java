package com.tencent.mm.plugin.appbrand.appcache;

import android.database.Cursor;
import com.google.android.gms.dynamite.ProviderConstants;
import java.util.Locale;

/* loaded from: classes8.dex */
public class v9 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w8 f71610d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z9 f71611e;

    public v9(z9 z9Var, w8 w8Var) {
        this.f71611e = z9Var;
        this.f71610d = w8Var;
    }

    @Override // di5.a
    public Object invoke() {
        z9 z9Var = this.f71611e;
        z9Var.getClass();
        w8 w8Var = this.f71610d;
        z9Var.h(w8Var.field_appId);
        Cursor cursorJ = z9Var.f71696d.j(String.format(Locale.ENGLISH, "select count(%s) from %s where %s=? and %s=? and %s=?", "appId", "AppBrandWxaPkgManifestRecord", "appId", "debugType", ProviderConstants.API_COLNAME_FEATURE_VERSION), new String[]{w8Var.field_appId, w8Var.field_debugType + "", w8Var.field_version + ""});
        boolean z16 = false;
        if (cursorJ != null) {
            try {
                if (cursorJ.moveToNext()) {
                    if (cursorJ.getInt(0) > 0) {
                        z16 = true;
                    }
                }
            } catch (Throwable th6) {
                try {
                    cursorJ.close();
                } catch (Throwable th7) {
                    th6.addSuppressed(th7);
                }
                throw th6;
            }
        }
        if (cursorJ != null) {
            cursorJ.close();
        }
        y9 y9Var = z9Var.f71697e;
        if (z16) {
            boolean zUpdate = y9Var.update(w8Var, w8.I);
            if (zUpdate && com.tencent.mm.vfs.w6.k(w8Var.field_pkgPath)) {
                ((y8) ((w3) bv4.n0.c(w3.class))).aa(w8Var.field_pkgPath);
            }
            return Boolean.valueOf(zUpdate);
        }
        boolean zInsert = y9Var.insert(w8Var);
        if (zInsert && com.tencent.mm.vfs.w6.k(w8Var.field_pkgPath)) {
            ((y8) ((w3) bv4.n0.c(w3.class))).aa(w8Var.field_pkgPath);
        }
        return Boolean.valueOf(zInsert);
    }
}
