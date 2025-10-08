package kj1;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mm.autogen.mmdata.rpt.WordDictBuildReportStruct;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.u6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicBoolean;
import mh4.e3;
import nt0.kc;
import wq4.bz6;
import wq4.cz6;
import wq4.v75;

/* loaded from: classes7.dex */
public abstract class v {

    /* renamed from: c */
    public static short[][] f290535c;

    /* renamed from: d */
    public static int[][] f290536d;

    /* renamed from: e */
    public static int[][] f290537e;

    /* renamed from: a */
    public static final AtomicBoolean f290533a = new AtomicBoolean(false);

    /* renamed from: b */
    public static final AtomicBoolean f290534b = new AtomicBoolean(false);

    /* renamed from: f */
    public static final HashMap f290538f = new HashMap();

    /* renamed from: g */
    public static int f290539g = 0;

    /* renamed from: h */
    public static int f290540h = 2;

    /* renamed from: i */
    public static int f290541i = 400;

    /* renamed from: j */
    public static int f290542j = 0;

    /* renamed from: k */
    public static final HashSet f290543k = new HashSet();

    /* renamed from: l */
    public static final HashSet f290544l = new HashSet();

    /* renamed from: m */
    public static final Runnable f290545m = new q();

    /* renamed from: n */
    public static final int f290546n = 1;

    /* renamed from: o */
    public static int f290547o = 0;

    public static int a(String str) {
        int iCharAt = 0;
        for (int i16 = 0; i16 < str.length(); i16++) {
            iCharAt = (iCharAt * 131) + ((short) str.charAt(i16));
        }
        return Integer.MAX_VALUE & iCharAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x00ed A[Catch: Exception -> 0x0122, all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:140:0x0065, B:142:0x006e, B:145:0x0077, B:146:0x007d, B:148:0x0083, B:150:0x0091, B:153:0x009a, B:158:0x00c7, B:162:0x00d2, B:164:0x00db, B:167:0x00e7, B:169:0x00ed, B:171:0x00f5, B:173:0x00fb, B:175:0x0101, B:165:0x00e4), top: B:219:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x013e A[LOOP:3: B:191:0x013c->B:192:0x013e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0183 A[Catch: Exception -> 0x01f6, TryCatch #6 {Exception -> 0x01f6, blocks: (B:194:0x0179, B:196:0x0183, B:197:0x0186, B:199:0x01b7, B:201:0x01c3, B:202:0x01e0, B:203:0x01e3), top: B:226:0x0179 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x01b7 A[Catch: Exception -> 0x01f6, TryCatch #6 {Exception -> 0x01f6, blocks: (B:194:0x0179, B:196:0x0183, B:197:0x0186, B:199:0x01b7, B:201:0x01c3, B:202:0x01e0, B:203:0x01e3), top: B:226:0x0179 }] */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x011f A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int b(boolean r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kj1.v.b(boolean):int");
    }

    public static int c() {
        z7 z7Var;
        String strD = d();
        if (!w6.k(strD + "/config.conf")) {
            m2.j("MicroMsg.HotWordSearchUtil", "[getCurrentWordBankVersion] config.conf NOT exist, path: %s", strD + "/config.conf");
            return 1;
        }
        InputStream inputStreamE = null;
        z7 z7VarA = strD == null ? null : z7.a(strD);
        if (z7VarA == null) {
            z7Var = new z7(null, null, e8.k("config.conf", false, false), null, null);
        } else {
            z7Var = new z7(z7VarA.f199963d, z7VarA.f199964e, e8.k(z7VarA.f199965f + "/config.conf", false, false), z7VarA.f199966g, z7VarA.f199967h);
        }
        Properties properties = new Properties();
        try {
            try {
                inputStreamE = w6.E(z7Var, a3.f199467a.o(z7Var, null));
                properties.load(inputStreamE);
            } catch (Exception e16) {
                m2.n("MicroMsg.HotWordSearchUtil", e16, "[getCurrentWordBankVersion]", new Object[0]);
            }
            return Integer.parseInt(properties.getProperty(ProviderConstants.API_COLNAME_FEATURE_VERSION, String.valueOf(1)).trim());
        } finally {
            e8.c(inputStreamE);
        }
    }

    public static String d() {
        return o1.f(2).l() + "/wordBankDir";
    }

    public static String e(boolean z16) {
        return new r6(new r6(d()), z16 ? "fs_kw_main.txt" : "wordBank_Weight_1").o();
    }

    public static LinkedList f(String str) {
        LinkedList linkedList = new LinkedList();
        if (str == null) {
            m2.j("MicroMsg.HotWordSearchUtil", "[hashSearchFullStr] text is null.", null);
            return linkedList;
        }
        if (f290534b.get()) {
            m2.j("MicroMsg.HotWordSearchUtil", "[hashSearchFullStr] wordBank is loading, Give UP searching", null);
            return linkedList;
        }
        if (!f290533a.get() || f290535c == null || f290536d == null) {
            m2.s("MicroMsg.HotWordSearchUtil", "[hashSearchFullStr] wordBank has NOT init", null);
            return linkedList;
        }
        if (str.length() < f290540h || str.length() > f290541i) {
            m2.j("MicroMsg.HotWordSearchUtil", "[hashSearchFullStr] text.length(%s) is NOT in range [%s, %s]", Integer.valueOf(str.length()), Integer.valueOf(f290540h), Integer.valueOf(f290541i));
            return linkedList;
        }
        int length = str.length();
        for (int i16 = 0; i16 < str.length() - 1; i16++) {
            int iHashCode = str.substring(i16, i16 + 2).hashCode();
            short[][] sArr = f290535c;
            int length2 = iHashCode % sArr.length;
            short[] sArr2 = sArr[length2];
            int[] iArr = f290536d[length2];
            int[] iArr2 = f290537e[length2];
            int length3 = sArr2.length;
            if (length3 > 200) {
                LinkedList linkedList2 = (LinkedList) f290538f.get(Integer.valueOf(length2));
                if (linkedList2 == null) {
                    m2.e("MicroMsg.HotWordSearchUtil", "[hashSearchFullStr] hashConflictHandler.get(%d) == null", Integer.valueOf(length2));
                    return null;
                }
                Iterator it = linkedList2.iterator();
                int i17 = 0;
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    short s16 = sArr2[i17];
                    if (i16 + s16 > length) {
                        break;
                    }
                    String strSubstring = str.substring(i16, s16 + i16);
                    int iA = a(strSubstring);
                    int i18 = iIntValue + i17;
                    int i19 = i18 - 1;
                    while (true) {
                        if (i17 > i19) {
                            break;
                        }
                        int i26 = (i17 + i19) / 2;
                        int i27 = iArr[i26];
                        if (iA == i27) {
                            bz6 bz6Var = new bz6();
                            bz6Var.f396010d = strSubstring;
                            bz6Var.f396011e = iArr2[i26];
                            linkedList.add(bz6Var);
                            break;
                        }
                        if (iA < i27) {
                            i19 = i26 - 1;
                        } else {
                            i17 = i26 + 1;
                        }
                    }
                    i17 = i18;
                }
            } else {
                for (int i28 = 0; i28 < length3; i28++) {
                    short s17 = sArr2[i28];
                    if (i16 + s17 > length) {
                        break;
                    }
                    String strSubstring2 = str.substring(i16, s17 + i16);
                    if (a(strSubstring2) == iArr[i28]) {
                        bz6 bz6Var2 = new bz6();
                        bz6Var2.f396010d = strSubstring2;
                        bz6Var2.f396011e = iArr2[i28];
                        linkedList.add(bz6Var2);
                    }
                }
            }
        }
        return linkedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v5 */
    public static int g(String str) throws Throwable {
        u6 u6Var;
        if (!w6.k(str)) {
            m2.e("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] wordBank file do NOT exist, path: %s", str);
            return -2;
        }
        m2.j("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] wordBank file %s %s", str, Long.valueOf(w6.l(str)));
        AtomicBoolean atomicBoolean = f290534b;
        boolean z16 = 1;
        atomicBoolean.set(true);
        AtomicBoolean atomicBoolean2 = f290533a;
        int i16 = 0;
        atomicBoolean2.set(false);
        long jC = kc.c();
        int iL = (int) w6.l(str);
        int i17 = 24;
        if (iL < 24) {
            m2.e("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] bytes.length(%s) < 24", Integer.valueOf(iL));
            return iL == 0 ? -4 : -3;
        }
        u6 u6Var2 = null;
        try {
            try {
                u6Var = new u6(str);
                try {
                    byte[] bArr = new byte[iL];
                    u6Var.read(bArr);
                    int i18 = 16;
                    f290539g = ((bArr[0] & 255) << 24) + ((bArr[1] & 255) << 16) + ((bArr[2] & 255) << 8) + (bArr[3] & 255);
                    f290540h = ((bArr[4] & 255) << 24) + ((bArr[5] & 255) << 16) + ((bArr[6] & 255) << 8) + (bArr[7] & 255);
                    f290541i = ((bArr[8] & 255) << 24) + ((bArr[9] & 255) << 16) + ((bArr[10] & 255) << 8) + (bArr[11] & 255);
                    f290542j = ((bArr[12] & 255) << 24) + ((bArr[13] & 255) << 16) + ((bArr[14] & 255) << 8) + (bArr[15] & 255);
                    int i19 = ((bArr[16] & 255) << 24) + ((bArr[17] & 255) << 16) + ((bArr[18] & 255) << 8);
                    f290547o = 20;
                    int i26 = i19 + (bArr[19] & 255);
                    if (i26 != 20003) {
                        m2.e("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] wordBank file broken, wordGroupC: %s, reCreate model", Integer.valueOf(i26));
                        i(u6Var);
                        return -3;
                    }
                    int i27 = ((iL - 20) - (i26 * 4)) / 7;
                    m2.j("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] wordCntAvailable = %s", Integer.valueOf(i27));
                    f290535c = new short[i26][];
                    f290536d = new int[i26][];
                    f290537e = new int[i26][];
                    int i28 = 0;
                    int i29 = 0;
                    while (i28 < i26) {
                        int i36 = f290547o;
                        int i37 = i36 + 1;
                        int i38 = (bArr[i36] & 255) << i17;
                        int i39 = i37 + 1;
                        int i46 = i39 + 1;
                        int i47 = i38 + ((bArr[i37] & 255) << i18) + ((bArr[i39] & 255) << 8);
                        f290547o = i46 + 1;
                        int i48 = i47 + (bArr[i46] & 255);
                        i29 += i48;
                        if (i29 > i27) {
                            Object[] objArr = new Object[2];
                            objArr[i16] = Integer.valueOf(i29);
                            objArr[z16] = Integer.valueOf(i27);
                            m2.e("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] currCnt(%s) > wordCntAvailable(%s)", objArr);
                            i(u6Var);
                            return -3;
                        }
                        f290535c[i28] = new short[i48];
                        f290536d[i28] = new int[i48];
                        f290537e[i28] = new int[i48];
                        int i49 = i16;
                        while (i49 < i48) {
                            short[] sArr = f290535c[i28];
                            int i56 = f290547o;
                            int i57 = i56 + 1;
                            int i58 = (bArr[i56] << 8) & 255;
                            int i59 = i57 + 1;
                            sArr[i49] = (short) (i58 + (bArr[i57] & 255));
                            int[] iArr = f290536d[i28];
                            int i66 = i59 + 1;
                            int i67 = i66 + 1;
                            int i68 = ((bArr[i59] & 255) << 24) + ((bArr[i66] & 255) << 16);
                            int i69 = i67 + 1;
                            int i76 = i27;
                            int i77 = i69 + 1;
                            iArr[i49] = i68 + ((bArr[i67] & 255) << 8) + (bArr[i69] & 255);
                            int[] iArr2 = f290537e[i28];
                            f290547o = i77 + 1;
                            iArr2[i49] = bArr[i77] & 255;
                            i49++;
                            i27 = i76;
                        }
                        int i78 = i27;
                        if (i48 > 200) {
                            LinkedList linkedList = new LinkedList();
                            short s16 = f290535c[i28][0];
                            int i79 = 1;
                            for (int i86 = 1; i86 < i48; i86++) {
                                if (f290535c[i28][i86] != s16) {
                                    linkedList.addLast(Integer.valueOf(i79));
                                    s16 = f290535c[i28][i86];
                                    i79 = 1;
                                } else {
                                    i79++;
                                }
                            }
                            linkedList.addLast(Integer.valueOf(i79));
                            f290538f.put(Integer.valueOf(i28), linkedList);
                        }
                        i28++;
                        i17 = 24;
                        i18 = 16;
                        i27 = i78;
                        z16 = 1;
                        i16 = 0;
                    }
                    atomicBoolean2.set(z16);
                    atomicBoolean.set(false);
                    long jCeil = (long) Math.ceil(kc.c() - jC);
                    WordDictBuildReportStruct wordDictBuildReportStruct = new WordDictBuildReportStruct();
                    wordDictBuildReportStruct.f60081d = i29;
                    wordDictBuildReportStruct.f60082e = jCeil;
                    wordDictBuildReportStruct.f60083f = 2L;
                    wordDictBuildReportStruct.k();
                    e3.m(wordDictBuildReportStruct);
                    m2.j("MicroMsg.HotWordSearchUtil", "[loadFromCustomProtocolFile] load model from disk use %s ms, total cnt = %s", Long.valueOf(jCeil), Integer.valueOf(i29));
                    i(u6Var);
                    return 0;
                } catch (IOException e16) {
                    e = e16;
                    u6Var2 = u6Var;
                    m2.n("MicroMsg.HotWordSearchUtil", e, "", new Object[0]);
                    i(u6Var2);
                    return -5;
                } catch (Throwable th6) {
                    th = th6;
                    i(u6Var);
                    throw th;
                }
            } catch (IOException e17) {
                e = e17;
            }
        } catch (Throwable th7) {
            th = th7;
            u6Var = u6Var2;
        }
    }

    public static void h(byte[] bArr) {
        try {
            v75 v75Var = (v75) new v75().parseFrom(bArr);
            f290539g = v75Var.f412324d;
            cz6 cz6Var = v75Var.f412327g;
            int i16 = cz6Var.f396908d;
            HashSet hashSet = f290543k;
            hashSet.clear();
            hashSet.addAll(cz6Var.f396909e);
            cz6 cz6Var2 = v75Var.f412326f;
            int i17 = cz6Var2.f396908d;
            HashSet hashSet2 = f290544l;
            hashSet2.clear();
            LinkedList linkedList = cz6Var2.f396910f;
            if (linkedList.size() > 0) {
                hashSet2.addAll(linkedList);
            } else {
                Iterator it = cz6Var2.f396909e.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    bz6 bz6Var = new bz6();
                    bz6Var.f396010d = str;
                    bz6Var.f396011e = 255;
                    hashSet2.add(bz6Var);
                }
            }
            Iterator it5 = hashSet2.iterator();
            while (it5.hasNext()) {
                bz6 bz6Var2 = (bz6) it5.next();
                m2.j("MicroMsg.HotWordSearchUtil", "[white word]: %s %s", bz6Var2.f396010d, Integer.valueOf(bz6Var2.f396011e));
            }
            Iterator it6 = hashSet.iterator();
            while (it6.hasNext()) {
                m2.j("MicroMsg.HotWordSearchUtil", "[black word]: %s", (String) it6.next());
            }
            m2.j("MicroMsg.HotWordSearchUtil", "realTimeWordsVersion: %s, blackVer: %s whiteVer: %s minMatchLen: %s, maxMatchLen: %s, disable: %s, blackList.size: %s, whiteList.size: %s", Integer.valueOf(f290539g), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(f290540h), Integer.valueOf(f290541i), Integer.valueOf(f290542j), Integer.valueOf(hashSet.size()), Integer.valueOf(hashSet2.size()));
        } catch (Exception e16) {
            m2.n("MicroMsg.HotWordSearchUtil", e16, "[resolveRealTimeWordBankFile]", new Object[0]);
        }
    }

    public static void i(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e16) {
                m2.n("MicroMsg.HotWordSearchUtil", e16, "", new Object[0]);
            }
        }
    }

    public static int j(String str) throws Throwable {
        String strD = d();
        if (w6.k(strD)) {
            w6.f(strD);
        }
        w6.v(strD);
        int iR = w6.R(str, strD);
        if (iR >= 0) {
            m2.j("MicroMsg.HotWordSearchUtil", "[updateWordBank] unzip success, path: %s", strD);
            return 0;
        }
        m2.e("MicroMsg.HotWordSearchUtil", "[updateWordBank] unzip fail, ret = " + iR + ", zipFilePath = " + str + ", unzipPath = " + strD, null);
        return -1;
    }
}
