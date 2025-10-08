package com.tencent.mm.storage;

/* loaded from: classes9.dex */
public class e9 {

    /* renamed from: c */
    public static final v55.d1 f183359c = new d9();

    /* renamed from: d */
    public static final String f183360d = vj0.b.Y() + "MicroMsg/regioncode/";

    /* renamed from: a */
    public String f183361a = "";

    /* renamed from: b */
    public String f183362b = "";

    public static e9 k() throws Throwable {
        v55.d1 d1Var = f183359c;
        e9 e9Var = (e9) d1Var.b();
        e9Var.getClass();
        if (!com.tencent.mm.sdk.platformtools.k2.d().equals(e9Var.f183361a)) {
            e9Var.a();
        }
        return (e9) d1Var.b();
    }

    public static String q(String str, String str2, String str3) {
        StringBuilder sb6 = new StringBuilder(16);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            sb6.append(str);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                sb6.append('_');
                sb6.append(str2);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                    sb6.append('_');
                    sb6.append(str3);
                }
            }
        }
        return sb6.toString();
    }

    public static boolean r(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        return str.equalsIgnoreCase("cn");
    }

    public static void s() {
        v55.d1 d1Var = f183359c;
        if (d1Var.c()) {
            RegionCodeDecoder$DecoderJni.release();
            d1Var.reset();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:235|168|(2:231|169)|233|178) */
    /* JADX WARN: Removed duplicated region for block: B:187:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x021b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 632
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.e9.a():void");
    }

    public final synchronized void b(com.tencent.mm.vfs.r6 r6Var) {
        String[] strArrB = r6Var.m() ? r6Var.B() : null;
        if (!r6Var.m() || strArrB == null || strArrB.length == 0) {
            try {
                for (String str : com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().list("regioncode")) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegionCodeDecoder", "from:%s,  to:%s", "regioncode/" + str, r6Var.t() + "/" + str);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(r6Var.t());
                    sb6.append("/");
                    sb6.append(str);
                    String string = sb6.toString();
                    com.tencent.mm.vfs.w6.c("assets:///regioncode/" + str, string);
                    d(new com.tencent.mm.vfs.r6(string), r6Var);
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RegionCodeDecoder", e16, "", new Object[0]);
            }
        }
    }

    public final String c(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return f183360d + "mmregioncode_" + str + ".txt";
    }

    public void d(com.tencent.mm.vfs.r6 r6Var, com.tencent.mm.vfs.r6 r6Var2) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RegionCodeDecoder", "Generating hash file for: %s", r6Var.getName());
        com.tencent.mm.vfs.r6 r6Var3 = new com.tencent.mm.vfs.r6(r6Var2, r6Var.getName() + ".hash");
        String strO = o(r6Var);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strO)) {
            return;
        }
        if (!r6Var3.m()) {
            r6Var3.r().H();
        }
        com.tencent.mm.vfs.a7 a7Var = null;
        try {
            try {
                com.tencent.mm.vfs.a7 a7Var2 = new com.tencent.mm.vfs.a7(r6Var3);
                try {
                    a7Var2.write(strO);
                    a7Var2.close();
                } catch (Throwable th6) {
                    th = th6;
                    a7Var = a7Var2;
                    try {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.RegionCodeDecoder", th, "Failed to save hash file of %s", r6Var.getName());
                        if (a7Var != null) {
                            a7Var.close();
                        }
                    } catch (Throwable th7) {
                        if (a7Var != null) {
                            try {
                                a7Var.close();
                            } catch (Throwable unused) {
                            }
                        }
                        throw th7;
                    }
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Throwable unused2) {
        }
    }

    public RegionCodeDecoder$Region[] e(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f183362b) || com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return null;
        }
        return RegionCodeDecoder$DecoderJni.getCities(this.f183362b, str, str2);
    }

    public String f(String str, String str2, String str3) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2) || com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
            return null;
        }
        return l(q(str, str2, str3));
    }

    public RegionCodeDecoder$Region[] g() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f183362b)) {
            return null;
        }
        return RegionCodeDecoder$DecoderJni.getCountries(this.f183362b);
    }

    public String h(String str, String str2, String str3) {
        String strF = f(str, str2, str3);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strF)) {
            return strF;
        }
        if (str3 == null) {
            str3 = "";
        }
        return str3;
    }

    public String i(String str) {
        String strL = l(str);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            return strL;
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public String j(String str, String str2) {
        String strM = m(str, str2);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strM)) {
            return strM;
        }
        if (str2 == null) {
            str2 = "";
        }
        return str2;
    }

    public final String l(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return RegionCodeDecoder$DecoderJni.getLocName(str);
    }

    public String m(String str, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            return null;
        }
        return l(q(str, str2, null));
    }

    public RegionCodeDecoder$Region[] n(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f183362b) || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        return RegionCodeDecoder$DecoderJni.getProvinces(this.f183362b, str);
    }

    public final String o(com.tencent.mm.vfs.r6 r6Var) throws Throwable {
        String strQ = com.tencent.mm.vfs.w6.q(r6Var.t());
        if (com.tencent.mm.sdk.platformtools.x8.K0(strQ)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.RegionCodeDecoder", "Failed to calculate hash for file %s", r6Var.getName());
            return null;
        }
        return com.tencent.mm.sdk.platformtools.z2.a(strQ + "#" + r6Var.y() + "#" + vn.w0.g(true));
    }

    public final String p() {
        String str = "mmregioncode_" + this.f183361a + ".txt";
        StringBuilder sb6 = new StringBuilder("mmregioncode_");
        sb6.append(this.f183361a.equalsIgnoreCase("zh_HK") ? "zh_TW" : this.f183361a);
        sb6.append(".txt");
        String string = sb6.toString();
        String str2 = f183360d;
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str2);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, z2VarO);
            if (z2VarO2.a()) {
                z2VarO2.f199952a.t(z2VarO2.f199953b);
            }
            return null;
        }
        com.tencent.mm.vfs.z7 z7VarA2 = com.tencent.mm.vfs.z7.a(str2 + str);
        String str4 = z7VarA2.f199965f;
        if (str4 != null) {
            String strK2 = com.tencent.mm.vfs.e8.k(str4, false, false);
            if (!str4.equals(strK2)) {
                z7VarA2 = new com.tencent.mm.vfs.z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO3 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
        if (!z2VarO3.a() ? false : z2VarO3.f199952a.B(z2VarO3.f199953b)) {
            return str;
        }
        if (this.f183361a.equalsIgnoreCase("zh_HK")) {
            com.tencent.mm.vfs.z7 z7VarA3 = com.tencent.mm.vfs.z7.a(str2 + string);
            String str5 = z7VarA3.f199965f;
            if (str5 != null) {
                String strK3 = com.tencent.mm.vfs.e8.k(str5, false, false);
                if (!str5.equals(strK3)) {
                    z7VarA3 = new com.tencent.mm.vfs.z7(z7VarA3.f199963d, z7VarA3.f199964e, strK3, z7VarA3.f199966g, z7VarA3.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO4 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA3, null);
            if (!z2VarO4.a() ? false : z2VarO4.f199952a.B(z2VarO4.f199953b)) {
                return string;
            }
        }
        com.tencent.mm.vfs.z7 z7VarA4 = com.tencent.mm.vfs.z7.a(str2 + "mmregioncode_en.txt");
        String str6 = z7VarA4.f199965f;
        if (str6 != null) {
            String strK4 = com.tencent.mm.vfs.e8.k(str6, false, false);
            if (!str6.equals(strK4)) {
                z7VarA4 = new com.tencent.mm.vfs.z7(z7VarA4.f199963d, z7VarA4.f199964e, strK4, z7VarA4.f199966g, z7VarA4.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO5 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA4, null);
        if (z2VarO5.a() ? z2VarO5.f199952a.B(z2VarO5.f199953b) : false) {
            return "mmregioncode_en.txt";
        }
        return null;
    }
}
