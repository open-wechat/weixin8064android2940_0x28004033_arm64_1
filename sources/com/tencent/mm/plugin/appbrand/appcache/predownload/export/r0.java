package com.tencent.mm.plugin.appbrand.appcache.predownload.export;

import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.i5;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Landroid/content/ContentValues;", "it", "Lcom/tencent/mm/plugin/appbrand/appcache/predownload/export/WxaPkgStorageExportServiceIPC$PkgParams;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
final class r0<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f71431a = new r0();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        WxaPkgStorageExportServiceIPC$PkgParams wxaPkgStorageExportServiceIPC$PkgParams = (WxaPkgStorageExportServiceIPC$PkgParams) obj;
        String str = wxaPkgStorageExportServiceIPC$PkgParams.f71373d;
        bv4.m mVarC = bv4.n0.c(i5.class);
        kotlin.jvm.internal.o.e(mVarC, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.appcache.predownload.export.WxaPkgStorageExportServiceImpl");
        w8 w8VarL5 = ((f1) mVarC).L5(str, wxaPkgStorageExportServiceIPC$PkgParams.f71374e, wxaPkgStorageExportServiceIPC$PkgParams.f71375f);
        if (w8VarL5 == null) {
            return null;
        }
        return w8VarL5.convertTo();
    }
}
