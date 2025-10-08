package com.tencent.mm.plugin.webview.permission;

import bv4.n0;
import com.tencent.mm.ipcinvoker.wx_extension.h0;
import com.tencent.mm.ipcinvoker.wx_extension.w;
import com.tencent.mm.ipcinvoker.wx_extension.x;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import tq4.rf;
import wq4.jz2;
import wq4.rz2;
import wq4.sz2;
import wq4.uz2;
import wq4.vz2;
import wq4.wn3;
import wq4.wz2;
import wq4.xz2;

/* loaded from: classes6.dex */
public class d {
    public static final Pattern K = Pattern.compile(".*#.*wechat_redirect");
    public static final w L = new f();
    public static boolean M = false;
    public static Integer N = null;
    public final jz2 D;
    public final vz2 E;
    public int F;
    public int G;
    public String H;
    public final HashMap I;

    /* renamed from: J */
    public boolean f173326J;

    /* renamed from: j */
    public int f173336j;

    /* renamed from: u */
    public final j f173347u;

    /* renamed from: a */
    public final HashSet f173327a = new HashSet();

    /* renamed from: b */
    public final HashMap f173328b = new HashMap();

    /* renamed from: c */
    public int f173329c = 0;

    /* renamed from: d */
    public String f173330d = null;

    /* renamed from: e */
    public int f173331e = 0;

    /* renamed from: f */
    public String f173332f = "";

    /* renamed from: g */
    public String f173333g = "";

    /* renamed from: h */
    public String f173334h = "";

    /* renamed from: i */
    public byte[] f173335i = new byte[0];

    /* renamed from: k */
    public int f173337k = 0;

    /* renamed from: l */
    public boolean f173338l = true;

    /* renamed from: m */
    public boolean f173339m = true;

    /* renamed from: n */
    public boolean f173340n = false;

    /* renamed from: o */
    public int f173341o = 0;

    /* renamed from: p */
    public boolean f173342p = false;

    /* renamed from: q */
    public String f173343q = null;

    /* renamed from: r */
    public sz2 f173344r = null;

    /* renamed from: s */
    public rz2 f173345s = null;

    /* renamed from: t */
    public String f173346t = null;

    /* renamed from: v */
    public String f173348v = "";

    /* renamed from: w */
    public int f173349w = 0;

    /* renamed from: x */
    public int f173350x = 0;

    /* renamed from: y */
    public String f173351y = "";

    /* renamed from: z */
    public String f173352z = "";
    public String A = "";
    public uz2 B = null;
    public wz2 C = null;

    public d() {
        jz2 jz2Var = new jz2();
        this.D = jz2Var;
        this.E = new vz2();
        this.I = new HashMap();
        this.f173326J = false;
        this.f173336j = rf.a();
        this.f173347u = new j(null, null);
        jz2Var.f402755d |= 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:336:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x03c4 A[LOOP:0: B:450:0x03be->B:452:0x03c4, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:455:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x03e0  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x045d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(final com.tencent.mm.plugin.webview.permission.d r40, java.lang.String r41, int r42, int r43, int r44, java.lang.String r45, wq4.sz2 r46, com.tencent.mm.plugin.webview.permission.a r47) {
        /*
            Method dump skipped, instructions count: 1304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.permission.d.a(com.tencent.mm.plugin.webview.permission.d, java.lang.String, int, int, int, java.lang.String, wq4.sz2, com.tencent.mm.plugin.webview.permission.a):void");
    }

    public static Map g(List list) {
        HashMap map = new HashMap();
        if (list == null) {
            return map;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wn3 wn3Var = (wn3) it.next();
            map.put(wn3Var.f413561d, wn3Var.f413562e);
        }
        return map;
    }

    public int b() {
        return this.G;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0174 A[Catch: all -> 0x01f9, TryCatch #1 {, blocks: (B:77:0x0001, B:89:0x006a, B:91:0x00a4, B:93:0x00ac, B:95:0x00b1, B:97:0x00b5, B:98:0x00b7, B:102:0x00cc, B:104:0x00d4, B:105:0x00d8, B:107:0x00e2, B:109:0x00e8, B:113:0x0101, B:115:0x0107, B:117:0x011d, B:119:0x0127, B:121:0x012f, B:122:0x013a, B:116:0x010a, B:110:0x00eb, B:123:0x0144, B:126:0x0152, B:127:0x015b, B:129:0x015f, B:133:0x0174, B:135:0x01ab, B:136:0x01ad, B:132:0x016b, B:92:0x00a9, B:80:0x004c, B:83:0x0053, B:86:0x005c, B:88:0x0062), top: B:144:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01ab A[Catch: all -> 0x01f9, TryCatch #1 {, blocks: (B:77:0x0001, B:89:0x006a, B:91:0x00a4, B:93:0x00ac, B:95:0x00b1, B:97:0x00b5, B:98:0x00b7, B:102:0x00cc, B:104:0x00d4, B:105:0x00d8, B:107:0x00e2, B:109:0x00e8, B:113:0x0101, B:115:0x0107, B:117:0x011d, B:119:0x0127, B:121:0x012f, B:122:0x013a, B:116:0x010a, B:110:0x00eb, B:123:0x0144, B:126:0x0152, B:127:0x015b, B:129:0x015f, B:133:0x0174, B:135:0x01ab, B:136:0x01ad, B:132:0x016b, B:92:0x00a9, B:80:0x004c, B:83:0x0053, B:86:0x005c, B:88:0x0062), top: B:144:0x0001, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x015f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized com.tencent.mm.modelbase.o c(java.lang.String r14, int r15) {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.permission.d.c(java.lang.String, int):com.tencent.mm.modelbase.o");
    }

    public int d() {
        vz2 vz2Var = this.E;
        if (vz2Var != null) {
            return vz2Var.f412975d;
        }
        return 0;
    }

    public GeneralControlWrapper e(String str) {
        j jVar = this.f173347u;
        if (jVar.f173370c != null) {
            m2.j("MicroMsg.LuggageGetA8KeyPermission", "getGenCtrl, return hardcodeGenCtrl = " + jVar.f173370c, null);
            return jVar.f173370c;
        }
        boolean zK0 = x8.K0(str);
        GeneralControlWrapper generalControlWrapper = jVar.f173372e;
        if (zK0) {
            m2.e("MicroMsg.LuggageGetA8KeyPermission", "getGenCtrl fail, url = " + str, null);
        } else {
            String strA = jVar.a(str);
            i iVar = (i) ((HashMap) jVar.f173368a).get(strA);
            StringBuilder sb6 = new StringBuilder("edw getGenCtrl, genCtrl = ");
            sb6.append(iVar == null ? null : iVar.f173367b);
            sb6.append(", url = ");
            sb6.append(strA);
            m2.j("MicroMsg.LuggageGetA8KeyPermission", sb6.toString(), null);
            if (iVar != null) {
                return iVar.f173367b;
            }
        }
        return generalControlWrapper;
    }

    public xz2 f(String str) {
        xz2 xz2Var = new xz2();
        xz2Var.f414754d = str;
        xz2Var.f414755e = this.f173329c;
        xz2Var.f414756f = this.f173336j;
        xz2Var.f414757g = this.F;
        xz2Var.f414758h = this.G;
        xz2Var.f414759i = this.A;
        xz2Var.f414760m = this.f173348v;
        xz2Var.f414761n = this.f173332f;
        return xz2Var;
    }

    public JsapiPermissionWrapper h(String str) {
        j jVar = this.f173347u;
        if (jVar.f173369b != null) {
            m2.j("MicroMsg.LuggageGetA8KeyPermission", "getJsPerm, return hardcodeJsPerm = " + jVar.f173369b, null);
            return jVar.f173369b;
        }
        boolean zK0 = x8.K0(str);
        JsapiPermissionWrapper jsapiPermissionWrapper = jVar.f173371d;
        if (zK0) {
            m2.e("MicroMsg.LuggageGetA8KeyPermission", "getJsPerm fail, url = " + str, null);
        } else {
            String strA = jVar.a(str);
            Map map = jVar.f173368a;
            if (map == null) {
                m2.e("MicroMsg.LuggageGetA8KeyPermission", "getJsPerm fail, permMap is null", null);
            } else {
                i iVar = (i) ((HashMap) map).get(strA);
                if (iVar != null) {
                    return iVar.f173366a;
                }
            }
        }
        return jsapiPermissionWrapper;
    }

    public String i() {
        return this.A;
    }

    public int j() {
        return this.F;
    }

    public String k() {
        return this.f173348v;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0069 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int l(java.lang.String r8, boolean r9) {
        /*
            r7 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r1 = 0
            if (r0 == 0) goto L10
            r8 = 0
            java.lang.String r9 = "MicroMsg.LuggageGetA8Key"
            java.lang.String r0 = "getReason fail, url is null"
            com.tencent.mm.sdk.platformtools.m2.e(r9, r0, r8)
            return r1
        L10:
            boolean r0 = r7.f173338l
            if (r0 == 0) goto L15
            return r1
        L15:
            java.util.regex.Pattern r0 = com.tencent.mm.plugin.webview.permission.d.K
            java.util.regex.Matcher r0 = r0.matcher(r8)
            boolean r0 = r0.find()
            if (r0 == 0) goto L23
            r8 = 2
            return r8
        L23:
            r0 = 1
            if (r9 != 0) goto L6c
            java.util.LinkedList r9 = com.tencent.mm.plugin.webview.permission.c.f173324a
            java.lang.String r9 = "url"
            kotlin.jvm.internal.o.g(r8, r9)
            java.util.LinkedList r9 = com.tencent.mm.plugin.webview.permission.c.f173324a
            boolean r2 = r9.contains(r8)
            if (r2 == 0) goto L38
        L36:
            r1 = r0
            goto L67
        L38:
            oh5.g r2 = com.tencent.mm.plugin.webview.permission.c.f173325b
            oh5.n r2 = (oh5.n) r2
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
        L46:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L67
            java.lang.Object r3 = r2.next()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object[] r4 = new java.lang.Object[]{r3}
            java.lang.String r5 = "MicroMsg.GetA8KeyReasonManager"
            java.lang.String r6 = "force geta8key path = %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            boolean r3 = ue.e.c(r8, r3, r1)
            if (r3 == 0) goto L46
            r9.add(r8)
            goto L36
        L67:
            if (r1 == 0) goto L6c
            r8 = 8
            return r8
        L6c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.permission.d.l(java.lang.String, boolean):int");
    }

    public final int m() {
        if (N == null) {
            Integer numValueOf = Integer.valueOf(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_android_webview_geta8key_prevent_dead_loop, -1));
            N = numValueOf;
            m2.j("MicroMsg.LuggageGetA8Key", "getRedirectUrlLimit :%d", numValueOf);
        }
        return N.intValue();
    }

    public int n() {
        return this.f173329c;
    }

    public int o() {
        return this.f173336j;
    }

    public String p(String str) {
        String strSubstring;
        synchronized (this.I) {
            m2.j("MicroMsg.LuggageGetA8Key", "getShareUrl, fullUrl = %s", str);
            for (String str2 : this.I.keySet()) {
                m2.j("MicroMsg.LuggageGetA8Key", "getShareUrl, Key = %s, value = %s", str2, this.I.get(str2));
            }
            String str3 = (String) this.I.get(str);
            if (x8.K0(str3)) {
                if (x8.K0(str)) {
                    strSubstring = "";
                } else {
                    int iIndexOf = str.indexOf("#");
                    strSubstring = iIndexOf < 0 ? str : str.substring(0, iIndexOf);
                }
                String str4 = (String) this.I.get(strSubstring);
                if (x8.D0(str4, strSubstring)) {
                    return str;
                }
                str3 = str4;
            }
            if (str3 != null) {
                str = str3;
            }
            return str;
        }
    }

    public String q() {
        return this.f173332f;
    }

    public synchronized void r(String str, int i16, com.tencent.mm.ipcinvoker.wx_extension.v vVar) {
        com.tencent.mm.modelbase.o oVarC = c(str, i16);
        x xVar = (x) n0.c(x.class);
        w wVar = L;
        ((z30.i) xVar).getClass();
        h0.b(oVarC, wVar, vVar, null);
    }

    public final void s(String str, int i16, boolean z16, sz2 sz2Var, a aVar) {
        int i17 = sz2Var.f410300f;
        String str2 = sz2Var.f410302h;
        if (i17 == 1) {
            if (str2 == null || str2.length() == 0) {
                m2.e("MicroMsg.LuggageGetA8Key", "getA8key-text fail, invalid content", null);
                return;
            } else {
                aVar.b(i16, str, str2);
                return;
            }
        }
        if (i17 == 2 || i17 == 6 || i17 == 7 || i17 == 30 || i17 == 44) {
            aVar.h(i16, z16, str, sz2Var.f410298d, sz2Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0048 A[Catch: all -> 0x000f, TryCatch #1 {, blocks: (B:63:0x0003, B:65:0x000b, B:71:0x0014, B:73:0x001c, B:78:0x0024, B:80:0x0028, B:84:0x0035, B:86:0x003d, B:89:0x0041, B:91:0x0048, B:94:0x004f, B:95:0x0053, B:97:0x006c, B:99:0x0070, B:101:0x0078, B:104:0x008f, B:106:0x0098, B:107:0x0099, B:111:0x009e, B:112:0x009f, B:105:0x0090), top: B:117:0x0003, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x004f A[Catch: all -> 0x000f, TryCatch #1 {, blocks: (B:63:0x0003, B:65:0x000b, B:71:0x0014, B:73:0x001c, B:78:0x0024, B:80:0x0028, B:84:0x0035, B:86:0x003d, B:89:0x0041, B:91:0x0048, B:94:0x004f, B:95:0x0053, B:97:0x006c, B:99:0x0070, B:101:0x0078, B:104:0x008f, B:106:0x0098, B:107:0x0099, B:111:0x009e, B:112:0x009f, B:105:0x0090), top: B:117:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized com.tencent.mm.plugin.webview.permission.h t(java.lang.String r7, boolean r8, int r9, com.tencent.mm.plugin.webview.permission.a r10) {
        /*
            r6 = this;
            monitor-enter(r6)
            if (r8 != 0) goto L12
            java.util.HashSet r0 = r6.f173327a     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L12
            com.tencent.mm.plugin.webview.permission.h r7 = com.tencent.mm.plugin.webview.permission.h.WILL_GET     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        Lf:
            r7 = move-exception
            goto La0
        L12:
            if (r8 != 0) goto L20
            com.tencent.mm.plugin.webview.permission.j r0 = r6.f173347u     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r0.b(r7)     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L20
            com.tencent.mm.plugin.webview.permission.h r7 = com.tencent.mm.plugin.webview.permission.h.NO_NEED     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        L20:
            r0 = 5
            r1 = 0
            if (r9 != r0) goto L33
            boolean r0 = r6.f173340n     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L33
            java.lang.String r7 = "MicroMsg.LuggageGetA8Key"
            java.lang.String r8 = "disable iframe request"
            com.tencent.mm.sdk.platformtools.m2.s(r7, r8, r1)     // Catch: java.lang.Throwable -> Lf
            com.tencent.mm.plugin.webview.permission.h r7 = com.tencent.mm.plugin.webview.permission.h.NO_NEED     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        L33:
            if (r8 != 0) goto L41
            java.util.HashSet r0 = r6.f173327a     // Catch: java.lang.Throwable -> Lf
            boolean r0 = r0.contains(r7)     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L41
            com.tencent.mm.plugin.webview.permission.h r7 = com.tencent.mm.plugin.webview.permission.h.WILL_GET     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        L41:
            java.util.HashSet r0 = r6.f173327a     // Catch: java.lang.Throwable -> Lf
            r0.add(r7)     // Catch: java.lang.Throwable -> Lf
            if (r10 == 0) goto L4b
            r10.d(r9, r7)     // Catch: java.lang.Throwable -> Lf
        L4b:
            r0 = -1
            r2 = 0
            if (r9 != r0) goto L53
            int r9 = r6.l(r7, r2)     // Catch: java.lang.Throwable -> Lf
        L53:
            boolean r0 = r6.f173338l     // Catch: java.lang.Throwable -> Lf
            r6.f173338l = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.String r3 = "MicroMsg.LuggageGetA8Key"
            java.lang.String r4 = "WebView-Trace startGetA8Key, url: %s, force=%b"
            r5 = 2
            java.lang.Object[] r5 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> Lf
            r5[r2] = r7     // Catch: java.lang.Throwable -> Lf
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)     // Catch: java.lang.Throwable -> Lf
            r2 = 1
            r5[r2] = r8     // Catch: java.lang.Throwable -> Lf
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r5)     // Catch: java.lang.Throwable -> Lf
            if (r0 == 0) goto L8f
            wq4.sz2 r8 = r6.f173344r     // Catch: java.lang.Throwable -> Lf
            if (r8 == 0) goto L8f
            java.lang.String r8 = r8.f410298d     // Catch: java.lang.Throwable -> Lf
            boolean r8 = r7.equals(r8)     // Catch: java.lang.Throwable -> Lf
            if (r8 == 0) goto L8f
            java.lang.String r7 = "MicroMsg.LuggageGetA8Key"
            java.lang.String r8 = "WebView-Trace Use Outer GetA8key Result"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r8, r1)     // Catch: java.lang.Throwable -> Lf
            rd5.u0 r7 = rd5.t0.f344539d     // Catch: java.lang.Throwable -> Lf
            com.tencent.mm.plugin.webview.permission.e r8 = new com.tencent.mm.plugin.webview.permission.e     // Catch: java.lang.Throwable -> Lf
            r8.<init>(r6, r9, r10)     // Catch: java.lang.Throwable -> Lf
            rd5.t0 r7 = (rd5.t0) r7     // Catch: java.lang.Throwable -> Lf
            r7.g(r8)     // Catch: java.lang.Throwable -> Lf
            com.tencent.mm.plugin.webview.permission.h r7 = com.tencent.mm.plugin.webview.permission.h.WILL_GET     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        L8f:
            monitor-enter(r6)     // Catch: java.lang.Throwable -> Lf
            com.tencent.mm.plugin.webview.permission.g r8 = new com.tencent.mm.plugin.webview.permission.g     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L9d
            r6.r(r7, r9, r8)     // Catch: java.lang.Throwable -> L9d
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lf
            com.tencent.mm.plugin.webview.permission.h r7 = com.tencent.mm.plugin.webview.permission.h.WILL_GET     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r6)
            return r7
        L9d:
            r7 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> Lf
            throw r7     // Catch: java.lang.Throwable -> Lf
        La0:
            monitor-exit(r6)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.webview.permission.d.t(java.lang.String, boolean, int, com.tencent.mm.plugin.webview.permission.a):com.tencent.mm.plugin.webview.permission.h");
    }
}
