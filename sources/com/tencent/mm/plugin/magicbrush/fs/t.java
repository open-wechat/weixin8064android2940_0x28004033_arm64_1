package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.appstorage.m1;
import com.tencent.mm.plugin.appbrand.appstorage.m3;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import j23.f0;
import j23.k0;
import java.net.URI;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class t extends j implements f0 {

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f139268r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String instanceName, String str, t1 t1Var, List bizNameList) throws Throwable {
        m3 m3Var;
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        kotlin.jvm.internal.o.g(bizNameList, "bizNameList");
        this.f139268r = new LinkedList();
        if (x8.K0(this.f139240g)) {
            m2.e("MicroMsg.MagicBrushPublicServiceFileSystem", "file system invalid instanceName:" + instanceName + ",not register", null);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayListE = e();
        r6 r6Var = this.f139241h;
        kotlin.jvm.internal.o.d(r6Var);
        String strO = r6Var.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        String str2 = this.f139240g;
        kotlin.jvm.internal.o.d(str2);
        LinkedList linkedList = new LinkedList();
        r6 r6Var2 = new r6(strO, "/".concat(str2));
        if (!r6Var2.m()) {
            r6Var2.H();
        }
        String strO2 = r6Var2.o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        r6 r6Var3 = new r6(strO2, "files/");
        if (!r6Var3.m()) {
            r6Var3.H();
        }
        i3 i3Var = new i3(r6Var3.o(), "wxfile://usr");
        i3Var.f71819f = ((Number) ((oh5.n) this.f139242i).getValue()).longValue();
        String strO3 = r6Var2.o();
        kotlin.jvm.internal.o.f(strO3, "getAbsolutePath(...)");
        r6 r6Var4 = new r6(strO3, "objects/");
        if (!r6Var4.m()) {
            r6Var4.H();
        }
        m1 m1Var = new m1(r6Var4.o(), "default_obfuscation_key", "wxfile://");
        m1Var.f71869i = g();
        linkedList.add(i3Var);
        linkedList.add(m1Var);
        copyOnWriteArrayListE.addAll(linkedList);
        if (str != null && b(m3.class) == null) {
            h8 h8Var = new h8(str);
            if (h8Var.a()) {
                m3Var = new m3(h8Var);
            } else {
                m2.e("MicroMsg.MagicBrushPublicServiceFileSystem", "getPkgFileSystem readInfo error calculateMD5:" + w6.q(str), null);
                m3Var = null;
            }
            if (m3Var != null) {
                e().add(m3Var);
            }
        } else if (t1Var != null && b(t1Var.getClass()) == null) {
            e().add(t1Var);
        }
        m1 m1Var2 = (m1) b(m1.class);
        if (m1Var2 != null) {
            m1Var2.c();
        }
        super.initialize();
        m2.j("MicroMsg.MagicBrushPublicServiceFileSystem", "file system established instanceName:" + instanceName + ",pkgPath:" + str + ",assetsFS:" + t1Var, null);
        Iterator it = bizNameList.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            m2.j("MicroMsg.MagicBrushPublicServiceFileSystem", "PS fs need biz:" + str3 + " fs", null);
            if (k0.f276227b.contains(str3)) {
                LinkedList linkedList2 = this.f139268r;
                String lowerCase = str3.toLowerCase(Locale.ROOT);
                kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
                linkedList2.add(lowerCase);
            } else {
                m2.j("MicroMsg.MagicBrushPublicServiceFileSystem", "PS fs need biz:" + str3 + " not exist", null);
            }
        }
    }

    @Override // j23.f0
    public void Q3(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        super.release();
        m1 m1Var = (m1) b(m1.class);
        if (m1Var != null) {
            m1Var.b();
            e().remove(m1Var);
        }
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l
    public t1 a(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (x8.K0(path)) {
            t1 mDummyFS = this.f139253f;
            kotlin.jvm.internal.o.f(mDummyFS, "mDummyFS");
            return mDummyFS;
        }
        String strI = i(path);
        if (!x8.K0(strI)) {
            return k.b(k.f139248a, strI, null, null, null, null, 16, null);
        }
        t1 t1VarA = super.a(path);
        kotlin.jvm.internal.o.f(t1VarA, "findAppropriateFileSystem(...)");
        return t1VarA;
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean canRenameFile(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (x8.K0(path)) {
            return false;
        }
        String strI = i(path);
        return !x8.K0(strI) ? k.b(k.f139248a, strI, null, null, null, null, 16, null).canRenameFile(f(path)) : super.canRenameFile(path);
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public boolean canSaveToLocal(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        if (x8.K0(path)) {
            return false;
        }
        String strI = i(path);
        return !x8.K0(strI) ? k.b(k.f139248a, strI, null, null, null, null, 16, null).canSaveToLocal(f(path)) : super.canRenameFile(path);
    }

    @Override // j23.f0
    public String e2(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.l
    public String f(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        String strD = d(path);
        if (x8.K0(i(strD))) {
            return strD;
        }
        kotlin.jvm.internal.o.d(strD);
        int I = n0.I(strD, "://", 0, false, 6, null);
        if (I == -1) {
            return null;
        }
        String strSubstring = strD.substring(I + 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return i0.r(strSubstring, "\u0000", "", false);
    }

    public final String i(String str) {
        URI uri;
        String strD = d(str);
        String str2 = "";
        if (!x8.K0(str) && !x8.K0(strD)) {
            try {
                uri = new URI(strD);
            } catch (Throwable th6) {
                if (strD.length() > 50) {
                    strD = strD.substring(0, 50);
                    kotlin.jvm.internal.o.f(strD, "substring(...)");
                }
                m2.n("MicroMsg.MagicBrushPublicServiceFileSystem", th6, "Not supported uri format!!! ".concat(strD), new Object[0]);
                uri = null;
            }
            String scheme = uri != null ? uri.getScheme() : null;
            if (scheme == null) {
                scheme = "";
            }
            if (!x8.K0(scheme)) {
                String strO0 = n0.o0(scheme, "-", scheme);
                Iterator it = this.f139268r.iterator();
                while (it.hasNext()) {
                    if (strO0.equals((String) it.next())) {
                        str2 = scheme;
                    }
                }
            }
        }
        return str2;
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.j, com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void initialize() {
        Iterator it = this.f139268r.iterator();
        while (it.hasNext()) {
            k.b(k.f139248a, (String) it.next(), null, null, null, null, 16, null).initialize();
        }
        super.initialize();
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.j, com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public void release() {
        Iterator it = this.f139268r.iterator();
        while (it.hasNext()) {
            k.b(k.f139248a, (String) it.next(), null, null, null, null, 16, null).release();
        }
        super.release();
    }

    @Override // com.tencent.mm.plugin.magicbrush.fs.j, com.tencent.mm.plugin.magicbrush.fs.l, com.tencent.mm.plugin.appbrand.appstorage.t1
    public i1 saveFile(r6 srcFile, String specifiedPath, zc1.e0 e0Var) {
        kotlin.jvm.internal.o.g(srcFile, "srcFile");
        kotlin.jvm.internal.o.g(specifiedPath, "specifiedPath");
        if (x8.K0(specifiedPath)) {
            return i1.ERR_NOT_SUPPORTED;
        }
        String strI = i(specifiedPath);
        if (x8.K0(strI)) {
            return super.saveFile(srcFile, specifiedPath, e0Var);
        }
        i1 i1VarSaveFile = k.b(k.f139248a, strI, null, null, null, null, 16, null).saveFile(srcFile, f(specifiedPath), e0Var);
        kotlin.jvm.internal.o.f(i1VarSaveFile, "saveFile(...)");
        return i1VarSaveFile;
    }

    @Override // j23.f0
    public void x8(String pkgPath, String customName, String str) {
        kotlin.jvm.internal.o.g(pkgPath, "pkgPath");
        kotlin.jvm.internal.o.g(customName, "customName");
    }

    @Override // j23.f0
    public void z(String instanceName, String str, String str2, t1 t1Var, List list) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
    }
}
