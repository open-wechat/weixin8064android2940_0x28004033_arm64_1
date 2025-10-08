package com.tencent.mm.plugin.appbrand.appstorage;

import com.tencent.mm.vfs.r6;
import java.io.IOException;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* loaded from: classes8.dex */
public class t2 implements g3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i3 f71916a;

    public t2(i3 i3Var) {
        this.f71916a = i3Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.g3
    public i1 a(r6 r6Var, Object... objArr) {
        long jC;
        if (k1.a(r6Var)) {
            return i1.ERR_SYMLINK;
        }
        if (r6Var.x() && r6Var.m()) {
            return i1.RET_ALREADY_EXISTS;
        }
        long jC2 = k1.c(r6Var);
        try {
            r6 r6Var2 = (r6) objArr[0];
            int iVfsUnzip = ZipJNI.vfsUnzip(r6Var2.o(), r6Var.o(), null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageNonFlattenedFileSystem", "unzip zipFile(%s) iRet(%d)", r6Var2.o(), Integer.valueOf(iVfsUnzip));
            if (iVfsUnzip == 0) {
                i3 i3Var = this.f71916a;
                w1 w1Var = i3Var.f71820g;
                if (w1Var != null) {
                    jC = ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var).c(i3Var.f71817d, "");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageNonFlattenedFileSystem", "unzipFile: AppBrandStorageSpaceMonitorService size=" + jC, null);
                    if (jC == -1) {
                        jC = this.f71916a.c();
                    }
                } else {
                    jC = i3Var.c();
                }
                if (this.f71916a.f71819f > 0 && jC > this.f71916a.f71819f) {
                    if (!b(r6Var2.o(), r6Var.o())) {
                        k1.f(r6Var);
                    }
                    return i1.ERR_EXCEED_DIRECTORY_MAX_SIZE;
                }
                i1 i1Var = i1.OK;
                w1 w1Var2 = this.f71916a.f71820g;
                if (w1Var2 != null) {
                    ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var2).f(r6Var.o(), k1.c(r6Var) - jC2, "LuggageNonFlattenedFileSystem#unzipFile");
                }
                return i1Var;
            }
            if (iVfsUnzip != -1) {
                if (iVfsUnzip == 1) {
                    i1 i1Var2 = i1.ERR_PERMISSION_DENIED;
                    w1 w1Var3 = this.f71916a.f71820g;
                    if (w1Var3 != null) {
                        ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var3).f(r6Var.o(), k1.c(r6Var) - jC2, "LuggageNonFlattenedFileSystem#unzipFile");
                    }
                    return i1Var2;
                }
                if (iVfsUnzip != 2) {
                    switch (iVfsUnzip) {
                        case -106:
                            i1 i1Var3 = i1.ERR_WRITE_ZIP_ENTRY;
                            w1 w1Var4 = this.f71916a.f71820g;
                            if (w1Var4 != null) {
                                ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var4).f(r6Var.o(), k1.c(r6Var) - jC2, "LuggageNonFlattenedFileSystem#unzipFile");
                            }
                            return i1Var3;
                        case -105:
                        case -104:
                        case -103:
                        case -102:
                            break;
                        default:
                            i1 i1Var4 = i1.ERR_OP_FAIL;
                            w1 w1Var5 = this.f71916a.f71820g;
                            if (w1Var5 != null) {
                                ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var5).f(r6Var.o(), k1.c(r6Var) - jC2, "LuggageNonFlattenedFileSystem#unzipFile");
                            }
                            return i1Var4;
                    }
                }
            }
            i1 i1Var5 = i1.ERR_BAD_ZIP_FILE;
            w1 w1Var6 = this.f71916a.f71820g;
            if (w1Var6 != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var6).f(r6Var.o(), k1.c(r6Var) - jC2, "LuggageNonFlattenedFileSystem#unzipFile");
            }
            return i1Var5;
        } finally {
            w1 w1Var7 = this.f71916a.f71820g;
            if (w1Var7 != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.file.h3) w1Var7).f(r6Var.o(), k1.c(r6Var) - jC2, "LuggageNonFlattenedFileSystem#unzipFile");
            }
        }
    }

    public final boolean b(String str, String str2) throws IOException {
        try {
            ZipFile zipFile = new ZipFile(str);
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    String name = enumerationEntries.nextElement().getName();
                    if (!name.contains("../") && !name.contains("..\\")) {
                        r6 r6Var = new r6(str2, name);
                        if (r6Var.m()) {
                            r6Var.l();
                        }
                    }
                }
                zipFile.close();
                return true;
            } finally {
            }
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LuggageNonFlattenedFileSystem", e16, "undo unzip failed", new Object[0]);
            return false;
        }
    }
}
