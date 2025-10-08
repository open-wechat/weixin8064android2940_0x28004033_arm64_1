package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.net.Uri;
import com.tencent.mm.plugin.appbrand.appcache.o8;
import com.tencent.mm.plugin.appbrand.appstorage.AppBrandLocalMediaObjectManager;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import com.tencent.wcdb.core.Database;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes8.dex */
public class f2 extends com.tencent.mm.plugin.appbrand.appstorage.f2 {
    static {
        f2.class.getClassLoader();
        eo.d0.n("appbrandcommon");
    }

    public f2(ge.n nVar, f fVar) {
        super(new LinkedList());
        o8 o8Var = new o8(nVar);
        this.f71782d.clear();
        com.tencent.mm.plugin.appbrand.appstorage.t0 t0Var = new com.tencent.mm.plugin.appbrand.appstorage.t0(e() + nVar.f70470m + "/blobTmp/", nVar.f70470m, "wxblob://", new e2(this, nVar));
        long j16 = fVar.f76277d;
        this.f71782d.add(t0Var);
        String str = nVar.f70470m;
        com.tencent.mm.plugin.appbrand.appstorage.m1 m1Var = new com.tencent.mm.plugin.appbrand.appstorage.m1(e() + str + "/", str, "wxfile://");
        m1Var.f71869i = fVar.f76277d * 1048576;
        i3 i3VarH = h(rj.v.a(nVar.a0().f28811x0), nVar.f70470m);
        i3VarH.f71819f = fVar.f76277d * 1048576;
        i3 i3VarI = i(rj.v.a(nVar.a0().f28811x0), nVar.f70470m);
        i3VarI.f71819f = fVar.f76281h * 1048576;
        this.f71782d.add(i3VarI);
        i3 i3VarJ = j(rj.v.a(nVar.a0().f28811x0), nVar.f70470m);
        i3VarJ.f71819f = fVar.f76282i * 1048576;
        this.f71782d.add(i3VarJ);
        i3 i3VarC = c(rj.v.a(nVar.a0().f28811x0), nVar.f70470m);
        i3VarC.f71819f = Database.DictDefaultMatchValue;
        this.f71782d.add(i3VarC);
        i3 i3VarK = k(rj.v.a(nVar.a0().f28811x0), nVar.f70470m);
        i3VarK.f71819f = fVar.f76277d * 1048576;
        this.f71782d.add(i3VarK);
        i3 i3Var = new i3(g("wxsdk"), "wxfile://sdk");
        i3Var.f71819f = DownloadHelper.SAVE_LENGTH;
        this.f71782d.add(i3Var);
        this.f71782d.add(i3VarH);
        this.f71782d.add(m1Var);
        this.f71782d.add(o8Var);
        initialize();
    }

    public static i3 c(String str, String str2) {
        return new i3(g(str, str2, "clientdata"), "wxfile://clientdata");
    }

    public static r6 d() {
        if (!eo.i.b()) {
            return null;
        }
        String strD = vj0.b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        return new r6(strD + "wxanewfiles/");
    }

    public static String e() {
        return (String) AppBrandLocalMediaObjectManager.f71708b.b();
    }

    public static String f(String... strArr) {
        StringBuilder sb6 = new StringBuilder(";");
        for (String str : strArr) {
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            sb6.append(str);
            sb6.append(';');
        }
        return rj.k.g(sb6.toString().getBytes());
    }

    public static String g(String... strArr) {
        r6 r6VarD = d();
        if (r6VarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageFileSystemRegistryWC", "getIndependentRootPath, extRoot NULL", null);
            return null;
        }
        z7 z7VarA = z7.a(r6VarD.t() + "/" + f(strArr));
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        return z7VarA.toString();
    }

    public static i3 h(String str, String str2) {
        return new i3(g(str, str2), "wxfile://usr");
    }

    public static i3 i(String str, String str2) {
        return new i3(g(str, str2, "opendata"), "wxfile://opendata");
    }

    public static i3 j(String str, String str2) {
        return new i3(g(str, str2, "wxprivate"), "wxfile://__wxprivate__");
    }

    public static i3 k(String str, String str2) {
        return new i3(g(str, str2, "singlePage"), "wxfile://singlepage");
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public r6 allocTempFile(String str) {
        return ((com.tencent.mm.plugin.appbrand.appstorage.m1) b(com.tencent.mm.plugin.appbrand.appstorage.m1.class)).allocTempFile(str);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public com.tencent.mm.plugin.appbrand.appstorage.i1 createTempFileFrom(r6 r6Var, String str, boolean z16, zc1.e0 e0Var) {
        return ((com.tencent.mm.plugin.appbrand.appstorage.m1) b(com.tencent.mm.plugin.appbrand.appstorage.m1.class)).createTempFileFrom(r6Var, str, z16, e0Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1
    public List getSavedFileList() {
        return ((com.tencent.mm.plugin.appbrand.appstorage.m1) b(com.tencent.mm.plugin.appbrand.appstorage.m1.class)).getSavedFileList();
    }

    @Override // com.tencent.mm.plugin.appbrand.appstorage.f2, com.tencent.mm.plugin.appbrand.appstorage.t1, com.tencent.mm.plugin.appbrand.appstorage.IWxaFileSystemWithModularizing
    public com.tencent.mm.plugin.appbrand.appstorage.i1 readDir(String str, zc1.e0 e0Var) {
        Uri uri = Uri.parse(str);
        if (!"wxfile".equals(uri.getScheme()) || !x8.K0(uri.getAuthority())) {
            return super.readDir(str, e0Var);
        }
        LinkedList linkedList = new LinkedList();
        ((com.tencent.mm.plugin.appbrand.appstorage.m1) b(com.tencent.mm.plugin.appbrand.appstorage.m1.class)).readDir("", e0Var);
        if (!x8.L0((List) e0Var.f443487a)) {
            for (com.tencent.mm.plugin.appbrand.appstorage.g1 g1Var : (List) e0Var.f443487a) {
                g1Var.f71785a = g1Var.f71785a.replaceFirst(Pattern.quote("wxfile://"), "");
            }
        }
        ue.c.b(linkedList, (List) e0Var.f443487a);
        ((i3) a("wxfile://usr")).readDir("wxfile://usr", e0Var);
        ue.c.b(linkedList, (List) e0Var.f443487a);
        e0Var.f443487a = linkedList;
        return com.tencent.mm.plugin.appbrand.appstorage.i1.OK;
    }
}
