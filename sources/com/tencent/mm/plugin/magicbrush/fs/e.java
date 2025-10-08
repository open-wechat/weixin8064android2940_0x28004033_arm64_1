package com.tencent.mm.plugin.magicbrush.fs;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.appstorage.m1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.b3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import j23.f0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Pattern;
import wk5.i0;

/* loaded from: classes8.dex */
public final class e extends j implements f0 {

    /* renamed from: r, reason: collision with root package name */
    public t1 f139230r;

    /* renamed from: s, reason: collision with root package name */
    public CopyOnWriteArrayList f139231s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(String instanceName, String str, String str2, t1 t1Var, List list) {
        z7 z7Var;
        super(instanceName);
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        if (x8.K0(this.f139240g)) {
            m2.e("MicroMsg.MagicBrushFileSystem", "file system invalid instanceName:" + instanceName + ",not register", null);
            return;
        }
        r6 r6Var = this.f139241h;
        kotlin.jvm.internal.o.d(r6Var);
        String strO = r6Var.o();
        String str3 = "/" + this.f139240g;
        z7 z7VarA = strO == null ? null : z7.a(strO);
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k(str3, false, false), null, null);
        } else {
            boolean zIsEmpty = str3.isEmpty();
            String strK = z7VarA.f199965f;
            if (!zIsEmpty) {
                strK = e8.k(strK + '/' + str3, false, false);
            }
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
        }
        b3 b3Var = a3.f199467a;
        z2 z2VarO = b3Var.o(z7Var, null);
        if (!(z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false)) {
            z2 z2VarO2 = b3Var.o(z7Var, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
        }
        r6 r6Var2 = this.f139241h;
        kotlin.jvm.internal.o.d(r6Var2);
        String strO2 = new r6(r6Var2.o(), "/" + this.f139240g).o();
        kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
        r6 r6Var3 = new r6(strO2, "files/");
        if (!r6Var3.m()) {
            r6Var3.H();
        }
        i3 i3Var = new i3(r6Var3.o(), "wxfile://usr");
        i3Var.f71819f = ((Number) ((oh5.n) this.f139242i).getValue()).longValue();
        e().add(i3Var);
        f0.O6(this, instanceName, str, str2, t1Var, null, 16, null);
        initialize();
        m2.j("MicroMsg.MagicBrushFileSystem", "file system established instanceName:" + instanceName + ",pkgPath:" + str + ",prefix:" + str2 + ",assetsFS:" + t1Var, null);
    }

    @Override // j23.f0
    public void Q3(String instanceName) {
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        m2.j("MicroMsg.MagicBrushFileSystem", "removePkgFS instanceName:".concat(instanceName), null);
        c cVar = (c) b(c.class);
        if (cVar != null) {
            e().remove(cVar);
        }
        if (this.f139230r != null) {
            e().remove(this.f139230r);
            this.f139230r = null;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f139231s;
        if (copyOnWriteArrayList != null) {
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                e().remove((t1) it.next());
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = this.f139231s;
            kotlin.jvm.internal.o.d(copyOnWriteArrayList2);
            copyOnWriteArrayList2.clear();
        }
        Set setEntrySet = c().entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it5 = setEntrySet.iterator();
        while (it5.hasNext()) {
            t1 t1Var = (t1) ((Map.Entry) it5.next()).getValue();
            if (t1Var != null) {
                t1Var.release();
            }
        }
        release();
        m1 m1Var = (m1) b(m1.class);
        if (m1Var != null) {
            m1Var.b();
            e().remove(m1Var);
        }
    }

    @Override // j23.f0
    public String e2(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        r6 r6Var = this.f139241h;
        kotlin.jvm.internal.o.d(r6Var);
        r6 r6Var2 = new r6(new r6(r6Var.o(), "/" + this.f139240g).o(), "files/");
        if (x8.K0(filePath)) {
            return "";
        }
        if (!i0.w(filePath, i0.l("wxfile://usr", "/", false) ? "wxfile://usr" : "wxfile://usr/", false)) {
            return "";
        }
        String strQuote = Pattern.quote("wxfile://usr");
        kotlin.jvm.internal.o.f(strQuote, "quote(...)");
        Pattern patternCompile = Pattern.compile(strQuote);
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        String strReplaceFirst = patternCompile.matcher(filePath).replaceFirst("");
        kotlin.jvm.internal.o.f(strReplaceFirst, "replaceFirst(...)");
        String strH = k1.h(strReplaceFirst);
        kotlin.jvm.internal.o.f(strH, "removeDuplicatedLeadingSlash(...)");
        String strA = wm5.c.a(r6Var2.o(), i0.r(strH, "\u0000", "", false));
        if (x8.K0(strA)) {
            return "";
        }
        r6 r6Var3 = new r6(strA);
        m2.j("MicroMsg.MagicBrushFileSystem", "filePath:%s, physicalPath:%s", filePath, r6Var3.o());
        String strO = r6Var3.o();
        kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        return strO;
    }

    @Override // j23.f0
    public void x8(String pkgPath, String customName, String str) {
        String str2;
        kotlin.jvm.internal.o.g(pkgPath, "pkgPath");
        kotlin.jvm.internal.o.g(customName, "customName");
        if (str != null) {
            str2 = customName + '/' + str;
        } else {
            str2 = customName;
        }
        m2.j("MicroMsg.MagicBrushFileSystem", "addCustomPkgFS bizName:" + this.f139240g + ", customName:" + customName + ",pkgPath:" + pkgPath + ",prefix:" + str, null);
        if (!c().contains(str2)) {
            d dVar = new d(customName, pkgPath);
            synchronized (this) {
                synchronized (this.f139252e) {
                    this.f139252e.put(str2, dVar);
                }
            }
            return;
        }
        Object obj = c().get(str2);
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.magicbrush.fs.MBPkgFileSystemWithModularizingNewImpl");
        s sVar = (s) ((d) obj).c();
        sVar.getClass();
        if (sVar.f139266d) {
            return;
        }
        sVar.c(new q(sVar, pkgPath));
    }

    @Override // j23.f0
    public void z(String instanceName, String str, String str2, t1 t1Var, List list) throws Throwable {
        c cVar;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        if (list != null) {
            this.f139231s = new CopyOnWriteArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                t1 t1Var2 = (t1) it.next();
                if (b(t1Var2.getClass()) == null) {
                    e().add(t1Var2);
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f139231s;
                    kotlin.jvm.internal.o.d(copyOnWriteArrayList);
                    copyOnWriteArrayList.add(t1Var2);
                    m2.j("MicroMsg.MagicBrushFileSystem", "addExternalFS bizName:" + this.f139240g + ",externalFS:" + t1Var2, null);
                }
            }
        }
        if (b(m1.class) == null) {
            r6 r6Var = this.f139241h;
            kotlin.jvm.internal.o.d(r6Var);
            String strO = new r6(r6Var.o(), "/" + this.f139240g).o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
            r6 r6Var2 = new r6(strO, "objects/");
            if (!r6Var2.m()) {
                r6Var2.H();
            }
            m1 m1Var = new m1(r6Var2.o(), "default_obfuscation_key", "wxfile://");
            m1Var.f71869i = g();
            e().add(m1Var);
            m2.j("MicroMsg.MagicBrushFileSystem", "addFlattenFS instanceName:".concat(instanceName), null);
        }
        m1 m1Var2 = (m1) b(m1.class);
        if (m1Var2 != null) {
            m1Var2.c();
        }
        if (str == null) {
            if (t1Var == null || b(t1Var.getClass()) != null) {
                return;
            }
            e().add(t1Var);
            this.f139230r = t1Var;
            m2.j("MicroMsg.MagicBrushFileSystem", "addPkgFS instanceName:" + instanceName + ",assetsFS:" + t1Var, null);
            return;
        }
        if (b(c.class) == null) {
            h8 h8Var = new h8(str);
            if (h8Var.a()) {
                cVar = new c(h8Var, str2);
            } else {
                m2.e("MicroMsg.MagicBrushFileSystem", "getPkgFileSystem readInfo error calculateMD5:" + w6.q(str), null);
                cVar = null;
            }
            if (cVar != null) {
                e().add(cVar);
            }
            m2.j("MicroMsg.MagicBrushFileSystem", "addPkgFS instanceName:" + instanceName + ",pkgPath:" + str + ",prefix:" + str2 + ",assetsFS:" + t1Var, null);
        }
    }
}
