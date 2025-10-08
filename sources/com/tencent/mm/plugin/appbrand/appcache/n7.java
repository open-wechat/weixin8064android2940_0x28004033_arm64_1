package com.tencent.mm.plugin.appbrand.appcache;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.pointers.PString;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

/* loaded from: classes8.dex */
final class n7 implements com.tencent.mm.ipcinvoker.k0 {
    public static WxaPkgWrappingInfo d(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "getLib(release:%b)", Boolean.valueOf(z16));
        w8 w8VarC = z16 ? y6.f71673a.c(true) : y6.f71673a.c(false);
        if (w8VarC == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(w8VarC.field_version);
        String str = w8VarC.field_versionMd5;
        AssetReader assetReader = AssetReader.f71010m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "getLib(%b), record.version:%d, record.md5:%s, embed.version:%d", boolValueOf, numValueOf, str, Integer.valueOf(assetReader.i()));
        if (z16 && w8VarC.field_version < assetReader.i()) {
            return null;
        }
        if (com.tencent.mm.vfs.w6.k(w8VarC.field_pkgPath)) {
            return t7.c(w8VarC);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "getLib, file not found, path %s", w8VarC.field_pkgPath);
        return null;
    }

    public final void a(w8 w8Var) {
        String strD;
        if (w8Var != null) {
            String str = w8Var.field_pkgPath;
            String strG = n8.g(w8Var.field_appId, str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strG)) {
                if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !com.tencent.mm.vfs.w6.k(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "prepare to find lib in public pkg storage", str);
                    PString pString = new PString();
                    String strC = com.tencent.mm.plugin.appbrand.launching.v3.c(w8Var.field_appId, w8Var.field_version, new String[]{w8Var.field_versionMd5, w8Var.field_NewMd5}, pString);
                    if (strC != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "find lib in public pkg storage success", null);
                        if ((com.tencent.mm.sdk.platformtools.x8.K0(w8Var.field_versionMd5) || !w8Var.field_versionMd5.equals(pString.value)) && (com.tencent.mm.sdk.platformtools.x8.K0(w8Var.field_NewMd5) || !w8Var.field_NewMd5.equals(pString.value))) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "check md5 fail after find public file", null);
                            return;
                        } else {
                            w8Var.field_pkgPath = strC;
                            com.tencent.mm.plugin.appbrand.app.h9.ga().H(w8Var.field_appId, w8Var.field_debugType, w8Var.field_version, strC);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "prepare to move wxapkg to new dir, legacy path: %s", str);
            if (!com.tencent.mm.vfs.w6.y(str, strG, true)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "move wxapkg to new dir, move fail, new path: %s", strG);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "move wxapkg to new dir success", null);
            try {
                strD = WxaPkgWrappingInfo.d(new com.tencent.mm.vfs.r6(strG));
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "get file md5 fail", e16);
                strD = null;
            }
            if (strD == null) {
                strD = "";
            }
            if (!strD.equals(w8Var.field_versionMd5) && !strD.equals(w8Var.field_NewMd5)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "check md5 fail after file move", null);
            } else if (com.tencent.mm.plugin.appbrand.app.h9.ga().H(w8Var.field_appId, w8Var.field_debugType, w8Var.field_version, strG)) {
                w8Var.field_pkgPath = strG;
                ((y8) ((w3) bv4.n0.c(w3.class))).fa(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "update dir success", null);
            }
        }
    }

    public final WxaPkgWrappingInfo b() {
        z9 z9VarGa;
        try {
            z9VarGa = com.tencent.mm.plugin.appbrand.app.h9.ga();
        } catch (Exception unused) {
            z9VarGa = null;
        }
        if (z9VarGa == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "decideWhichLib, NULL == WxaPkgStorage", null);
            return null;
        }
        synchronized (p7.f71326c) {
            h7 h7Var = h7.f71173a;
            if (h7.f71175c) {
                WxaPkgWrappingInfo wxaPkgWrappingInfoD = d(false);
                if (wxaPkgWrappingInfoD != null) {
                    return wxaPkgWrappingInfoD;
                }
                return d(true);
            }
            WxaPkgWrappingInfo wxaPkgWrappingInfoC = c(z9VarGa, false);
            if (wxaPkgWrappingInfoC != null) {
                return wxaPkgWrappingInfoC;
            }
            return c(z9VarGa, true);
        }
    }

    public final WxaPkgWrappingInfo c(z9 z9Var, boolean z16) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        w8 w8VarB;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "getLib(release:%b)", Boolean.valueOf(z16));
        if (z16) {
            w8VarB = t7.b(z9Var, 0);
            a(w8VarB);
            if (w8VarB == null || w8VarB.field_version != z9Var.m("@LibraryAppId", 0)) {
                ((rd5.t0) rd5.t0.f344539d).h(new m7(this), "AppBrand$checkLibUnbrokenOrDownload_releaseLib(false)");
            }
        } else {
            w8VarB = t7.b(z9Var, 999);
            a(w8VarB);
        }
        if (w8VarB == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        Integer numValueOf = Integer.valueOf(w8VarB.field_version);
        String str = w8VarB.field_versionMd5;
        AssetReader assetReader = AssetReader.f71010m;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "getLib(%b), record.version:%d, record.md5:%s, embed.version:%d", boolValueOf, numValueOf, str, Integer.valueOf(assetReader.i()));
        if (z16 && w8VarB.field_version < assetReader.i()) {
            return null;
        }
        if (com.tencent.mm.vfs.w6.k(w8VarB.field_pkgPath)) {
            return t7.c(w8VarB);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "getLib, file not found, path %s", w8VarB.field_pkgPath);
        return null;
    }

    @Override // com.tencent.mm.ipcinvoker.k0
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Object invoke(IPCVoid iPCVoid) {
        AbsReader wxaCommLibRuntimeReader$PkgReader;
        Throwable th6;
        com.tencent.mm.plugin.appbrand.app.h9.aa().getClass();
        com.tencent.mm.plugin.appbrand.app.h9.Ra();
        if (!rg0.j1.a()) {
            return new WxaCommLibRuntimeReader$AccountNotReadyError();
        }
        try {
            WxaPkgWrappingInfo wxaPkgWrappingInfoB = b();
            if (wxaPkgWrappingInfoB != null && wxaPkgWrappingInfoB.f71038f) {
                wxaCommLibRuntimeReader$PkgReader = AssetReader.f71010m;
                try {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibRuntimeReader", "IPC_ReadLib use local pkg", null);
                } catch (Throwable th7) {
                    th6 = th7;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "IPC_ReadLib exception:%s", th6);
                        throw th6;
                    } catch (Throwable th8) {
                        Objects.requireNonNull(wxaCommLibRuntimeReader$PkgReader);
                        throw th8;
                    }
                }
            } else if (wxaPkgWrappingInfoB == null || TextUtils.isEmpty(wxaPkgWrappingInfoB.pkgPath)) {
                AbsReader absReader = AssetReader.f71010m;
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommLibRuntimeReader", "IPC_ReadLib invalid PkgInfo=%s", wxaPkgWrappingInfoB);
                wxaCommLibRuntimeReader$PkgReader = absReader;
            } else {
                wxaCommLibRuntimeReader$PkgReader = new WxaCommLibRuntimeReader$PkgReader(wxaPkgWrappingInfoB);
            }
            Objects.requireNonNull(wxaCommLibRuntimeReader$PkgReader);
            e7.b(wxaCommLibRuntimeReader$PkgReader);
            return wxaCommLibRuntimeReader$PkgReader;
        } catch (Throwable th9) {
            wxaCommLibRuntimeReader$PkgReader = null;
            th6 = th9;
        }
    }
}
