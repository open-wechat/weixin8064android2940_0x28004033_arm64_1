package com.tencent.mm.plugin.appbrand.appstorage;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.plugin.appbrand.utils.t4;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.t6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.zip.Adler32;
import java.util.zip.CheckedInputStream;

/* loaded from: classes8.dex */
public final class LuggageLocalFileObjectManager {

    /* renamed from: e */
    public static final t6 f71725e = new i2();

    /* renamed from: f */
    public static final h2 f71726f = new a();

    /* renamed from: a */
    public final String f71727a;

    /* renamed from: b */
    public final String f71728b;

    /* renamed from: c */
    public final String f71729c;

    /* renamed from: d */
    public final Collection f71730d;

    public class a extends h2 {
        public String toString() {
            return "AppBrandLocalMediaObject::Nil";
        }
    }

    public LuggageLocalFileObjectManager(String str, String str2, String str3) {
        this.f71727a = new r6(z7.a(str)).o() + "/";
        this.f71728b = str2;
        this.f71729c = str3;
        LinkedList linkedList = new LinkedList();
        linkedList.add(new m2(this, null));
        this.f71730d = Collections.unmodifiableCollection(linkedList);
    }

    public static String a(LuggageLocalFileObjectManager luggageLocalFileObjectManager, String str, String str2) throws IOException {
        luggageLocalFileObjectManager.getClass();
        byte[] bArrB = new t4().b(x8.h(str), str2.getBytes());
        if (x8.K0(str)) {
            return null;
        }
        return new String(bArrB);
    }

    public static long b(LuggageLocalFileObjectManager luggageLocalFileObjectManager, String str) {
        luggageLocalFileObjectManager.getClass();
        InputStream inputStreamF = w6.F(str);
        CheckedInputStream checkedInputStream = new CheckedInputStream(inputStreamF, new Adler32());
        while (checkedInputStream.read(new byte[2048]) >= 0) {
        }
        long value = checkedInputStream.getChecksum().getValue();
        x8.v1(checkedInputStream);
        x8.v1(inputStreamF);
        return value;
    }

    public static boolean g(r6 r6Var, String str, boolean z16) {
        return (!z16 || r6Var.m()) && !r6Var.w() && !x8.K0(r6Var.getName()) && r6Var.getName().startsWith(str);
    }

    public h2 c(String str, String str2, boolean z16) {
        String str3;
        String strL;
        String str4;
        if (!w6.k(str)) {
            return null;
        }
        String strC = wm5.c.c(str);
        if (!x8.K0(strC)) {
            str2 = strC;
        }
        Iterator it = this.f71730d.iterator();
        h65.c cVarD = null;
        while (it.hasNext()) {
            m2 m2Var = (m2) ((l2) it.next());
            m2Var.getClass();
            boolean zK0 = x8.K0(str2);
            LuggageLocalFileObjectManager luggageLocalFileObjectManager = m2Var.f71870a;
            if (zK0) {
                luggageLocalFileObjectManager.getClass();
                str3 = Platform.UNKNOWN;
            } else {
                str3 = str2;
            }
            try {
                try {
                    strL = x8.l(new t4().d(String.format(Locale.US, "%d|%s", Long.valueOf(b(luggageLocalFileObjectManager, str)), str3).getBytes(), luggageLocalFileObjectManager.f71728b.getBytes()));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.LocalMediaObjectManager.V2Handler", e16, "attachMediaObject, enc exp = ", new Object[0]);
                    strL = null;
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LocalMediaObjectManager.V2Handler", "attachMediaObject, get crc exp = %s", c4.c(e17));
            }
            if (x8.K0(strL)) {
                cVarD = null;
            } else {
                String str5 = "tmp_" + strL;
                String str6 = luggageLocalFileObjectManager.f() + str5;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(luggageLocalFileObjectManager.f71729c);
                sb6.append(str5);
                if (x8.K0(str3)) {
                    str4 = "";
                } else {
                    str4 = "." + str3;
                }
                sb6.append(str4);
                cVarD = h65.j.d(sb6.toString(), str6, str3);
            }
            if (cVarD != null) {
                break;
            }
        }
        if (cVarD == null || cVarD.h() < 2) {
            Object[] objArr = new Object[1];
            objArr[0] = Integer.valueOf(cVarD == null ? -1 : cVarD.h());
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageLocalFileObjectManager", "attachCast, no handler return correct info, attach.size = %d", objArr);
            return null;
        }
        try {
            h2 h2Var = (h2) h2.class.newInstance();
            h2Var.f71792d = (String) cVarD.a(0);
            mt4.g.b(str2);
            String str7 = (String) cVarD.a(1);
            h2Var.f71793e = str7;
            if (x8.K0(str7)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageLocalFileObjectManager", "attachCast appId %s, Null Or Nil fileFullPath", null);
                return null;
            }
            x8.K0(str2);
            String str8 = h2Var.f71793e;
            if (!((z16 && ((Boolean) h1.a(str, str8).first).booleanValue()) || (!z16 && com.tencent.mm.sdk.platformtools.k1.d(str, str8)))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.LuggageLocalFileObjectManager", "createLocalFileLink fail, deleteSrc: %b, from: %s, to: %s", Boolean.valueOf(z16), str, h2Var.f71793e);
                return null;
            }
            r6 r6Var = new r6(h2Var.f71793e);
            h2Var.f71795g = r6Var.z();
            h2Var.f71796h = r6Var.y();
            return h2Var;
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.LuggageLocalFileObjectManager", e18, "", new Object[0]);
            return null;
        }
    }

    public h2 d(String str) {
        String strA;
        h2 h2Var;
        if (x8.K0(str)) {
            return null;
        }
        Iterator it = this.f71730d.iterator();
        h2 h2Var2 = null;
        while (it.hasNext()) {
            LuggageLocalFileObjectManager luggageLocalFileObjectManager = ((m2) ((l2) it.next())).f71870a;
            String str2 = "";
            try {
                strA = a(luggageLocalFileObjectManager, str.replaceFirst("store_", "").replaceFirst("tmp_", ""), luggageLocalFileObjectManager.f71728b);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.LocalMediaObjectManager.V2Handler", e16, "retrieveMediaObjectByRealFileName, dec exp = ", new Object[0]);
                strA = null;
            }
            if (x8.K0(strA)) {
                h2Var2 = null;
            } else {
                String[] strArrSplit = strA.split("\\|");
                if (strArrSplit == null || strArrSplit.length != 2) {
                    h2Var = null;
                } else {
                    String str3 = strArrSplit[1];
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(luggageLocalFileObjectManager.f71729c);
                    sb6.append(str);
                    if (!x8.K0(str3)) {
                        str2 = "." + str3;
                    }
                    sb6.append(str2);
                    String string = sb6.toString();
                    h2Var = new h2();
                    h2Var.f71792d = string;
                    h2Var.f71793e = luggageLocalFileObjectManager.f() + str;
                    h2Var.f71794f = str.startsWith("store_");
                    r6 r6Var = new r6(h2Var.f71793e);
                    h2Var.f71796h = r6Var.y();
                    h2Var.f71795g = r6Var.z();
                }
                h2Var2 = h2Var;
            }
            if (h2Var2 != null) {
                break;
            }
        }
        return h2Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.appstorage.h2 e(java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.LuggageLocalFileObjectManager.e(java.lang.String):com.tencent.mm.plugin.appbrand.appstorage.h2");
    }

    public final String f() throws IOException {
        z7 z7VarA;
        z7 z7Var;
        String str = this.f71727a;
        w6.v(str);
        if (str == null) {
            z7VarA = null;
        } else {
            try {
                z7VarA = z7.a(str);
            } catch (Exception unused) {
            }
        }
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k(".nomedia", false, false), null, null);
        } else {
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/.nomedia", false, false), z7VarA.f199966g, z7VarA.f199967h);
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7Var, null);
        if (!z2VarO.a()) {
            throw new FileNotFoundException("Cannot resolve path or URI: " + z7Var);
        }
        com.tencent.mm.vfs.q2 q2Var = z2VarO.f199952a;
        String str2 = z2VarO.f199953b;
        if (!q2Var.B(str2)) {
            q2Var.c(str2, false).close();
        }
        return str;
    }

    public String genMediaFilePath(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return f() + str;
    }

    public boolean h(r6 r6Var, boolean z16) {
        z7 z7VarA = z7.a(f());
        String str = z7VarA.f199965f;
        if (str != null) {
            String strK = e8.k(str, false, false);
            if (!str.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        return z7VarA.equals(new r6(r6Var.q()).f199852d) && g(r6Var, "store_", z16);
    }

    public List i() {
        r6[] r6VarArrJ = j();
        if (r6VarArrJ == null || r6VarArrJ.length <= 0) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (r6 r6Var : r6VarArrJ) {
            h2 h2VarD = d(r6Var.getName());
            if (h2VarD != null) {
                linkedList.add(h2VarD);
            }
        }
        return linkedList;
    }

    public r6[] j() {
        r6 r6Var = new r6(f());
        if (r6Var.m() && r6Var.w()) {
            return r6Var.F(new j2(this));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0094 A[EDGE_INSN: B:58:0x0094->B:56:0x0094 BREAK  A[LOOP:0: B:34:0x0008->B:61:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[LOOP:0: B:34:0x0008->B:61:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.appstorage.h2 k(com.tencent.mm.plugin.appbrand.appstorage.h2 r13) {
        /*
            r12 = this;
            java.util.Collection r0 = r12.f71730d
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r2 = r1
        L8:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L94
            java.lang.Object r2 = r0.next()
            com.tencent.mm.plugin.appbrand.appstorage.l2 r2 = (com.tencent.mm.plugin.appbrand.appstorage.l2) r2
            com.tencent.mm.plugin.appbrand.appstorage.m2 r2 = (com.tencent.mm.plugin.appbrand.appstorage.m2) r2
            r2.getClass()
            if (r13 != 0) goto L1d
            goto L91
        L1d:
            java.lang.String r2 = r13.f71793e
            java.lang.String r3 = "tmp_"
            java.lang.String r4 = "store_"
            java.lang.String r2 = r2.replaceFirst(r3, r4)
            java.lang.String r5 = r13.f71793e
            android.util.Pair r5 = com.tencent.mm.plugin.appbrand.appstorage.h1.a(r5, r2)
            java.lang.Object r5 = r5.first
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L91
            com.tencent.mm.plugin.appbrand.appstorage.h2 r5 = new com.tencent.mm.plugin.appbrand.appstorage.h2
            r5.<init>()
            r5.f71793e = r2
            java.lang.String r2 = r13.f71792d
            java.lang.String r2 = r2.replaceFirst(r3, r4)
            r5.f71792d = r2
            long r2 = r13.f71795g
            r5.f71795g = r2
            java.lang.String r2 = r5.f71793e
            com.tencent.mm.vfs.z7 r2 = com.tencent.mm.vfs.z7.a(r2)
            java.lang.String r3 = r2.f199965f
            if (r3 == 0) goto L6e
            r4 = 0
            java.lang.String r9 = com.tencent.mm.vfs.e8.k(r3, r4, r4)
            boolean r3 = r3.equals(r9)
            if (r3 != 0) goto L6e
            com.tencent.mm.vfs.z7 r3 = new com.tencent.mm.vfs.z7
            java.lang.String r7 = r2.f199963d
            java.lang.String r8 = r2.f199964e
            java.lang.String r10 = r2.f199966g
            java.lang.String r11 = r2.f199967h
            r6 = r3
            r6.<init>(r7, r8, r9, r10, r11)
            r2 = r3
        L6e:
            com.tencent.mm.vfs.b3 r3 = com.tencent.mm.vfs.a3.f199467a
            com.tencent.mm.vfs.z2 r2 = r3.o(r2, r1)
            boolean r3 = r2.a()
            if (r3 != 0) goto L7b
            goto L85
        L7b:
            com.tencent.mm.vfs.q2 r3 = r2.f199952a
            java.lang.String r2 = r2.f199953b
            com.tencent.mm.vfs.x1 r2 = r3.m(r2)
            if (r2 != 0) goto L88
        L85:
            r2 = 0
            goto L8a
        L88:
            long r2 = r2.f199921e
        L8a:
            r5.f71796h = r2
            r2 = 1
            r5.f71794f = r2
            r2 = r5
            goto L92
        L91:
            r2 = r1
        L92:
            if (r2 == 0) goto L8
        L94:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appstorage.LuggageLocalFileObjectManager.k(com.tencent.mm.plugin.appbrand.appstorage.h2):com.tencent.mm.plugin.appbrand.appstorage.h2");
    }
}
