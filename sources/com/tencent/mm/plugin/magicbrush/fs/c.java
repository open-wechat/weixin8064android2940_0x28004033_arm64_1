package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appstorage.FileStructStat;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.appstorage.m3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class c extends m3 {

    /* renamed from: f */
    public final String f139223f;

    public c(h8 h8Var, String str) {
        super(h8Var);
        this.f139223f = str;
        m2.j("MicroMsg.WxaPkgMBFileSystem", "mPathPrefix:%s", str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public boolean accept(String str) {
        String str2 = this.f139223f;
        if (str2 == null) {
            return true;
        }
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        return str.startsWith(str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 access(String str) {
        return super.access(d(str));
    }

    public final String d(String str) {
        String str2;
        if (x8.K0(str)) {
            return null;
        }
        String str3 = this.f139223f;
        if (str3 == null) {
            return str;
        }
        if (str3.endsWith("/")) {
            str2 = str3;
        } else {
            str2 = str3 + "/";
        }
        if (str.equals(str3)) {
            str = str2;
        } else if (!str.startsWith(str2)) {
            return null;
        }
        return k1.h(str.replaceFirst(Pattern.quote(str3), "")).replace("\u0000", "");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public r6 getAbsoluteFile(String str, boolean z16) {
        return super.getAbsoluteFile(d(str), z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 isdir(String str) {
        return super.isdir(d(str));
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 readDir(String str, zc1.e0 e0Var) {
        return super.readDir(d(str), e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, long j16, long j17, zc1.e0 e0Var) {
        return super.readFile(d(str), j16, j17, e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 stat(String str, FileStructStat fileStructStat) {
        return super.stat(d(str), fileStructStat);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public i1 statDir(String str, List list) {
        return super.statDir(d(str), list);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.m3, com.tencent.mm.plugin.appbrand.appstorage.x0, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 readFile(String str, zc1.e0 e0Var) {
        return super.readFile(d(str), e0Var);
    }
}
