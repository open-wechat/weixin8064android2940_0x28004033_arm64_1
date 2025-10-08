package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import android.content.ContentValues;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.i5;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes6.dex */
public final class w0 extends bv4.w implements i5 {

    /* renamed from: d, reason: collision with root package name */
    public static final w0 f71438d = new w0();

    @Override // com.tencent.mm.plugin.appbrand.service.i5
    public boolean C4(String str, int i16) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.i5
    public w8 L5(String str, int i16, int i17) {
        ContentValues contentValues;
        if ((str == null || str.length() == 0) || (contentValues = (ContentValues) df0.a.d(new WxaPkgStorageExportServiceIPC$PkgParams(str, i16, i17, null, 8, null), r0.f71431a)) == null) {
            return null;
        }
        w8 w8Var = new w8();
        w8Var.convertFrom(contentValues, true);
        return w8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.i5
    public w8 ag(String str, int i16) {
        ContentValues contentValues;
        if ((str == null || str.length() == 0) || (contentValues = (ContentValues) df0.a.d(new WxaPkgStorageExportServiceIPC$PkgParams(str, i16, 0, null, 12, null), s0.f71432a)) == null) {
            return null;
        }
        w8 w8Var = new w8();
        w8Var.convertFrom(contentValues, true);
        return w8Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.i5
    public void ve(String str, int i16) {
        if (str == null || str.length() == 0) {
            return;
        }
        df0.a.c(new WxaPkgStorageExportServiceIPC$PkgParams(str, 0, i16, null, 10, null), v0.f71436d, null, 4, null);
    }
}
