package com.tencent.mm.plugin.appbrand.page;

import android.text.TextUtils;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.appbrand.commonjni.buffer.BufferUtilsJNI;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import java.io.UnsupportedEncodingException;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class lb extends ib {

    /* renamed from: c */
    public static final jb f81744c = new jb(null);

    /* renamed from: d */
    public static final String f81745d;

    /* renamed from: e */
    public static final String[] f81746e;

    /* renamed from: f */
    public static final String[] f81747f;

    /* renamed from: b */
    public final f7 f81748b;

    static {
        String strA = com.tencent.mm.plugin.appbrand.jsruntime.u1.a();
        kotlin.jvm.internal.o.f(strA, "retrieve(...)");
        if (!wk5.i0.l(strA, "/", false)) {
            strA = strA.concat("/");
        }
        f81745d = strA;
        f81746e = new String[]{"app-wxss.js", "page-frame.html", "common.app.js", "webview.app.js"};
        f81747f = new String[]{"page-frame.js", "common.app.js", "webview.app.js"};
        LinkedList linkedList = com.tencent.mm.plugin.appbrand.utils.d3.f85169a;
        if (!TextUtils.isEmpty("//XWEB_SCRIPT:")) {
            LinkedList linkedList2 = com.tencent.mm.plugin.appbrand.utils.d3.f85169a;
            synchronized (linkedList2) {
                linkedList2.add("//XWEB_SCRIPT:");
            }
        }
        String str = com.tencent.mm.plugin.appbrand.jsruntime.u1.a() + "/page";
        if (com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.vfs.w6.g(str, true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lb(f7 renderer) {
        super(renderer);
        kotlin.jvm.internal.o.g(renderer, "renderer");
        this.f81748b = renderer;
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x02ee A[Catch: IOException -> 0x03bf, TryCatch #10 {IOException -> 0x03bf, blocks: (B:288:0x02dd, B:291:0x02ee, B:293:0x02f6, B:295:0x02ff, B:298:0x030f), top: B:367:0x02b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x04bb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:359:0x02b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.tencent.mm.plugin.appbrand.page.ib, com.tencent.mm.plugin.appbrand.page.bb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(java.lang.String r32) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.lb.a(java.lang.String):java.lang.String");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.bb
    public String b(String scriptName) throws UnsupportedEncodingException {
        ve veVar;
        BufferUtilsJNI.BufferHolderJNI bufferHolderJNI;
        boolean z16 = true;
        if (scriptName == null || scriptName.length() == 0) {
            return "";
        }
        if (!ym5.l.r(scriptName, "/WA") && !ym5.l.r(scriptName, "WA")) {
            return "";
        }
        jb jbVar = f81744c;
        String strC = jbVar.c();
        ICommLibReader iCommLibReaderZ = ((h7) this.f81748b.F()).z();
        kotlin.jvm.internal.o.d(iCommLibReaderZ);
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strC, jbVar.b(iCommLibReaderZ.i()));
        r6Var.H();
        String strI = com.tencent.mm.plugin.appbrand.appstorage.k1.i(scriptName);
        kotlin.jvm.internal.o.f(strI, "removeLeadingSlashForEnterPath(...)");
        String strB = eo.r0.b(wk5.i0.r(strI, "/", "_", false), rv.f32703b);
        kotlin.jvm.internal.o.f(strB, "encode(...)");
        String strI2 = com.tencent.mm.vfs.w6.i(new com.tencent.mm.vfs.r6(r6Var, strB).o(), true);
        com.tencent.mm.plugin.appbrand.k6 k6VarJ = this.f81748b.J();
        if (k6VarJ.J2[0] != null) {
            veVar = k6VarJ.J2[0];
        } else if (k6VarJ.q0() || k6VarJ.R) {
            veVar = null;
        } else {
            synchronized (k6VarJ.J2) {
                ve[] veVarArr = k6VarJ.J2;
                if (veVarArr[0] == null) {
                    veVarArr[0] = new ve(k6VarJ);
                }
            }
            veVar = k6VarJ.J2[0];
        }
        if (veVar != null) {
            kb kbVar = new kb(this, scriptName);
            kotlin.jvm.internal.o.g(scriptName, "scriptName");
            bufferHolderJNI = (BufferUtilsJNI.BufferHolderJNI) veVar.f82081b.computeIfAbsent(scriptName, new ue(kbVar));
        } else {
            bufferHolderJNI = null;
        }
        if (bufferHolderJNI != null) {
            com.tencent.xweb.x2 x2Var = new com.tencent.xweb.x2(2, 0, this.f81748b.k0());
            x2Var.f204613c = "@param";
            x2Var.f204612b = "string";
            long j16 = bufferHolderJNI.address;
            int i16 = (int) bufferHolderJNI.length;
            x2Var.f204619i = j16;
            x2Var.f204620j = i16;
            x2Var.f204614d = strI2;
            x2Var.f204621k = com.tencent.mm.plugin.appbrand.appstorage.k1.i(scriptName);
            String string = x2Var.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            return string;
        }
        ICommLibReader iCommLibReaderZ2 = ((h7) this.f81748b.F()).z();
        String strN = iCommLibReaderZ2 != null ? iCommLibReaderZ2.n(scriptName) : null;
        if (strN != null && strN.length() != 0) {
            z16 = false;
        }
        if (z16) {
            return "";
        }
        com.tencent.xweb.x2 x2Var2 = new com.tencent.xweb.x2(2, 0, this.f81748b.k0());
        x2Var2.f204613c = strN;
        x2Var2.f204612b = "string";
        x2Var2.f204614d = strI2;
        String string2 = x2Var2.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    public void d(String name) {
        kotlin.jvm.internal.o.g(name, "name");
    }
}
