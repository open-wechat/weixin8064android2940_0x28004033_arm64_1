package io1;

import android.database.Cursor;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.q2;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ph5.p1;
import r53.i3;

/* loaded from: classes10.dex */
public final class m {

    /* renamed from: a */
    public static final m f271586a = new m();

    /* renamed from: b */
    public static final Set f271587b = p1.c("/image2/", "/video/", "/voice2/", "/attachment/", "/record/");

    /* renamed from: c */
    public static final int f271588c = 31328;

    /* renamed from: d */
    public static final int f271589d = 10000;

    /* renamed from: e */
    public static final int f271590e = 10001;

    /* renamed from: f */
    public static final int f271591f = 10002;

    /* renamed from: g */
    public static final int f271592g = CodecError.CONFIG_SURFACE_NULL;

    /* renamed from: h */
    public static final int f271593h = CodecError.CONFIG_SURFACE_NOT_VALID;

    /* renamed from: i */
    public static final int f271594i = 10005;

    /* renamed from: j */
    public static final int f271595j = 20001;

    /* renamed from: k */
    public static final int f271596k = 20002;

    /* renamed from: l */
    public static final int f271597l = 20003;

    /* renamed from: m */
    public static final int f271598m = 20004;

    /* renamed from: n */
    public static final int f271599n = 20005;

    /* renamed from: o */
    public static final String[] f271600o = {StateEvent.Name.MESSAGE, "bizchatmessage", "appbrandmessage", "gamelifemessage", "bizfansmessage", "findermessage006"};

    /* renamed from: p */
    public static final String f271601p = "C2CWildFileStack";

    /* renamed from: q */
    public static final String f271602q = "C2CWildFileTime";

    public static final boolean a(m mVar, long j16) {
        boolean z16;
        mVar.getClass();
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        return z16 || System.currentTimeMillis() - j16 > 604800000;
    }

    public static List i(m mVar, String str, List list, int i16, Object obj) {
        mVar.getClass();
        q2 q2VarB = ((r5) a3.f199467a.a()).b(str);
        if (q2VarB == null) {
            m2.j("MicroMsg.C2CWildFileCleaner", "attachmentFs == null", null);
            return null;
        }
        Iterable iterableO = e8.o(q2VarB, "", false, null);
        if (iterableO != null) {
            return e8.j(iterableO);
        }
        m2.j("MicroMsg.C2CWildFileCleaner", "fileEntries == null", null);
        return null;
    }

    public final synchronized void b(CancellationSignal cancellationSignal) {
        int i16;
        r4 r4Var;
        r4 r4Var2;
        ArrayList arrayList;
        m2.j("MicroMsg.C2CWildFileCleaner", "checkNewWildFileFromMMKV", null);
        if (!l()) {
            m2.j("MicroMsg.C2CWildFileCleaner", "checkNewWildFileFromMMKV, expt false return", null);
            return;
        }
        if (cancellationSignal == null) {
            m2.j("MicroMsg.C2CWildFileCleaner", "checkNewWildFileFromMMKV cs is null", null);
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        ArrayList arrayList11 = new ArrayList();
        r4 r4VarE = r4.E(f271601p, rg0.j1.b().h(), 1);
        r4 r4VarE2 = r4.E(f271602q, rg0.j1.b().h(), 1);
        String[] strArrB = r4VarE.b();
        kotlin.jvm.internal.o.f(strArrB, "allKeys(...)");
        int length = strArrB.length;
        for (int i17 = 0; i17 < length; i17 = i16 + 1) {
            int i18 = length;
            String str = strArrB[i17];
            kotlin.jvm.internal.o.d(str);
            String[] strArr = strArrB;
            x1 x1VarN = w6.n(wk5.n0.W(str, "\u2316"));
            if (x1VarN == null) {
                StringBuilder sb6 = new StringBuilder();
                i16 = i17;
                sb6.append("onFileOpen, isC2CPath, path = ");
                sb6.append(str);
                sb6.append(", fe is null");
                m2.j("MicroMsg.C2CWildFileCleaner", sb6.toString(), null);
                r4VarE.remove(str);
                r4VarE2.remove(str);
                arrayList = arrayList6;
                r4Var2 = r4VarE;
                r4Var = r4VarE2;
            } else {
                i16 = i17;
                if (x1VarN instanceof k5) {
                    m2.j("MicroMsg.C2CWildFileCleaner", "onFileOpen, isC2CPath fe.isLink = " + (x1VarN instanceof k5), null);
                    r4VarE.remove(str);
                    r4VarE2.remove(str);
                    arrayList = arrayList6;
                    r4Var2 = r4VarE;
                    r4Var = r4VarE2;
                    arrayList11 = arrayList11;
                } else {
                    ArrayList arrayList12 = arrayList11;
                    String string = r4VarE.getString(str, "");
                    long j16 = r4VarE2.getLong(str, 0L);
                    r4Var = r4VarE2;
                    r4Var2 = r4VarE;
                    StringBuilder sb7 = new StringBuilder();
                    ArrayList arrayList13 = arrayList6;
                    sb7.append("path = ");
                    sb7.append(str);
                    sb7.append(", time = ");
                    sb7.append(j16);
                    m2.j("MicroMsg.C2CWildFileCleaner", sb7.toString(), null);
                    if (wk5.n0.y(str, "/image2/", false)) {
                        arrayList2.add(x1VarN);
                        arrayList7.add(new oh5.o(str, string, Long.valueOf(j16)));
                    } else if (wk5.n0.y(str, "/video/", false)) {
                        arrayList3.add(x1VarN);
                        arrayList8.add(new oh5.o(str, string, Long.valueOf(j16)));
                    } else if (wk5.n0.y(str, "/voice2/", false)) {
                        arrayList4.add(x1VarN);
                        arrayList9.add(new oh5.o(str, string, Long.valueOf(j16)));
                    } else if (wk5.n0.y(str, "/attachment/", false)) {
                        arrayList5.add(x1VarN);
                        arrayList10.add(new oh5.o(str, string, Long.valueOf(j16)));
                    } else if (wk5.n0.y(str, "/record/", false)) {
                        arrayList = arrayList13;
                        arrayList.add(x1VarN);
                        oh5.o oVar = new oh5.o(str, string, Long.valueOf(j16));
                        arrayList11 = arrayList12;
                        arrayList11.add(oVar);
                        m2.j("MicroMsg.C2CWildFileCleaner", "record path = " + str + ", trace = " + string, null);
                        arrayList6 = arrayList;
                        length = i18;
                        strArrB = strArr;
                        r4VarE2 = r4Var;
                        r4VarE = r4Var2;
                    }
                    arrayList11 = arrayList12;
                    arrayList = arrayList13;
                }
            }
            arrayList6 = arrayList;
            length = i18;
            strArrB = strArr;
            r4VarE2 = r4Var;
            r4VarE = r4Var2;
        }
        r4 r4Var3 = r4VarE;
        r4 r4Var4 = r4VarE2;
        Iterator it = ph5.c0.n(ph5.c0.i(new b(arrayList2, cancellationSignal, arrayList7), new c(arrayList3, cancellationSignal, arrayList8), new d(arrayList5, cancellationSignal, arrayList10), new e(arrayList6, cancellationSignal, arrayList11), new f(arrayList4, cancellationSignal, arrayList9)), hi5.e.f262034d).iterator();
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
        r4Var3.d();
        r4Var4.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.wcdb.support.CancellationSignal r34, java.util.List r35, java.util.List r36) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io1.m.c(com.tencent.wcdb.support.CancellationSignal, java.util.List, java.util.List):void");
    }

    public final void d(CancellationSignal cancellationSignal, List list, List list2) throws NoSuchAlgorithmException {
        int i16;
        int i17;
        long j16;
        boolean z16;
        long j17;
        int i18;
        long j18;
        m2.j("MicroMsg.C2CWildFileCleaner", "imageClean starting...", null);
        if (list == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        r4 r4VarE = r4.E(f271601p, rg0.j1.b().h(), 1);
        r4 r4VarE2 = r4.E(f271602q, rg0.j1.b().h(), 1);
        m2.j("MicroMsg.C2CWildFileCleaner", "imageClean, fileEntryList.size = " + list.size(), null);
        com.tencent.mm.modelimage.o0 o0VarYa = c2.ya();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        String[] strArr = f271600o;
        int length = strArr.length;
        int i19 = 0;
        boolean z17 = false;
        while (i19 < length) {
            String[] strArr2 = strArr;
            int i26 = length;
            Cursor cursorL = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().f183579r.l(strArr[i19], new String[]{"msgId", "msgSvrId", "talker", "imgPath"}, "type=3 OR imgPath LIKE 'THUMBNAIL_DIRPATH://%'", null, null, null, null);
            while (true) {
                if (!cursorL.moveToNext()) {
                    j18 = jCurrentTimeMillis;
                    break;
                }
                if (cancellationSignal.isCanceled()) {
                    j18 = jCurrentTimeMillis;
                    z17 = true;
                    break;
                }
                long j19 = cursorL.getLong(0);
                long j26 = jCurrentTimeMillis;
                long j27 = cursorL.getLong(1);
                String string = cursorL.getString(2);
                boolean z18 = z17;
                linkedHashSet.add(j(cursorL.getString(3)));
                i8 i8Var = new i8();
                i8Var.setMsgId(j19);
                i8Var.v1(j27);
                i8Var.G1(string);
                com.tencent.mm.modelimage.e0 e0VarV2 = o0VarYa.v2(i8Var);
                if (e0VarV2 != null) {
                    linkedHashSet.add(j(e0VarV2.f66882g));
                    String str = e0VarV2.f66881f;
                    if (str == null) {
                        str = "";
                    }
                    linkedHashSet.add(str);
                    String str2 = e0VarV2.f66880e;
                    if (str2 == null) {
                        str2 = "";
                    }
                    linkedHashSet.add(str2);
                    com.tencent.mm.modelimage.e0 e0VarI2 = o0VarYa.i2(Long.valueOf(e0VarV2.f66894s));
                    linkedHashSet.add(j(e0VarI2.f66882g));
                    String str3 = e0VarI2.f66881f;
                    if (str3 == null) {
                        str3 = "";
                    }
                    linkedHashSet.add(str3);
                    String str4 = e0VarI2.f66880e;
                    linkedHashSet.add(str4 != null ? str4 : "");
                }
                jCurrentTimeMillis = j26;
                z17 = z18;
            }
            cursorL.close();
            i19++;
            jCurrentTimeMillis = j18;
            strArr = strArr2;
            length = i26;
        }
        long j28 = jCurrentTimeMillis;
        boolean z19 = z17;
        StringBuilder sb6 = new StringBuilder("image pathStackList == null = ");
        sb6.append(list2 == null);
        m2.j("MicroMsg.C2CWildFileCleaner", sb6.toString(), null);
        Iterator it = list.iterator();
        long j29 = 0;
        long j36 = 0;
        int i27 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = f271589d;
            i17 = f271588c;
            if (!zHasNext) {
                j16 = j36;
                z16 = z19;
                break;
            }
            int i28 = i27 + 1;
            x1 x1Var = (x1) it.next();
            if (cancellationSignal.isCanceled()) {
                j16 = j36;
                z16 = true;
                break;
            }
            Iterator it5 = it;
            if (x1Var.f199922f) {
                j17 = j36;
                i18 = i28;
            } else {
                String name = x1Var.f199918b;
                i18 = i28;
                kotlin.jvm.internal.o.f(name, "name");
                kotlin.jvm.internal.o.f(name, "name");
                j17 = j36;
                if (wk5.i0.w(name, "th_", false)) {
                    kotlin.jvm.internal.o.f(name, "name");
                    if (wk5.i0.l(name, "hd", false)) {
                        kotlin.jvm.internal.o.f(name, "name");
                        name = wk5.n0.W(name, "hd");
                    }
                }
                if (!linkedHashSet.contains(name)) {
                    m2.j("MicroMsg.C2CWildFileCleaner", "cleanImage, report new wild, fe.relPath = " + x1Var.f199917a, null);
                    if (list2 != null) {
                        oh5.o oVar = (oh5.o) list2.get(i27);
                        ql3.f.INSTANCE.c(i17, Integer.valueOf(f271590e), Integer.valueOf(i16), 0, oVar.f319917f, Long.valueOf(x1Var.f199919c), 0, 0, 0, 0, oVar.f319915d, oVar.f319916e);
                        Object obj = oVar.f319915d;
                        r4VarE.remove((String) obj);
                        r4VarE2.remove((String) obj);
                    } else {
                        long j37 = x1Var.f199920d;
                        j29 += j37;
                        if (h(x1Var)) {
                            j36 = j17 + j37;
                            it = it5;
                            i27 = i18;
                        }
                    }
                }
            }
            it = it5;
            i27 = i18;
            j36 = j17;
        }
        if (!z16) {
            r4.G().y("imageWildTotalSize", j29);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j28;
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(f271595j);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(z16 ? -1 : 1);
        objArr[3] = Long.valueOf(jCurrentTimeMillis2);
        objArr[4] = Long.valueOf(j29);
        objArr[5] = Long.valueOf(j16);
        fVar.c(i17, objArr);
    }

    public final void e(CancellationSignal cancellationSignal, List list, List list2) {
        int i16;
        int i17;
        long j16;
        long j17;
        boolean z16;
        long j18;
        Iterator it;
        long j19;
        Object obj;
        long j26;
        Iterator it5;
        long jLongValue;
        boolean z17;
        Object obj2 = null;
        m2.j("MicroMsg.C2CWildFileCleaner", "recordClean starting...", null);
        if (list == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb6 = new StringBuilder("recordClean, fileEntryList.size = ");
        sb6.append(list.size());
        sb6.append(", pathStackList == null is ");
        sb6.append(list2 == null);
        m2.j("MicroMsg.C2CWildFileCleaner", sb6.toString(), null);
        k8 k8VarKa = ((u1) ((i3) rg0.j1.s(i3.class))).Ka();
        Iterator it6 = list.iterator();
        long j27 = 0;
        long j28 = 0;
        while (true) {
            boolean zHasNext = it6.hasNext();
            i16 = f271589d;
            i17 = f271588c;
            if (!zHasNext) {
                j16 = jCurrentTimeMillis;
                j17 = j28;
                z16 = false;
                break;
            }
            x1 x1Var = (x1) it6.next();
            if (cancellationSignal.isCanceled()) {
                j16 = jCurrentTimeMillis;
                j17 = j28;
                z16 = true;
                break;
            }
            if (x1Var.f199922f) {
                String str = x1Var.f199918b;
                if (!kotlin.jvm.internal.o.b(str, "record2") && !kotlin.jvm.internal.o.b(str, "web")) {
                    String relPath = x1Var.f199917a;
                    kotlin.jvm.internal.o.f(relPath, "relPath");
                    List listB0 = wk5.n0.b0(relPath, new String[]{"/"}, false, 0, 6, null);
                    if (listB0.size() <= 3) {
                        m2.j("MicroMsg.C2CWildFileCleaner", "finalMsgLocalId relPath = " + relPath + ", relPathParts.size = " + listB0.size(), null);
                        if (listB0.size() == 2) {
                            j26 = jCurrentTimeMillis;
                            it5 = it6;
                            z17 = !wk5.i0.x((String) listB0.get(1), "sub", false, 2, null);
                            jLongValue = 0;
                        } else {
                            j26 = jCurrentTimeMillis;
                            it5 = it6;
                            Long lH = listB0.size() == 1 ? wk5.h0.h((String) listB0.get(0)) : listB0.size() == 3 ? wk5.h0.h((String) listB0.get(2)) : null;
                            if (lH == null) {
                                jLongValue = 0;
                            } else {
                                Cursor cursorL = k8VarKa.f183579r.l(StateEvent.Name.MESSAGE, new String[]{"msgId"}, "msgId=" + lH.longValue(), null, null, null, null);
                                boolean z18 = cursorL.getCount() > 0;
                                cursorL.close();
                                if (z18) {
                                    jLongValue = 0;
                                    z17 = false;
                                } else {
                                    jLongValue = lH.longValue();
                                }
                            }
                            z17 = true;
                        }
                        if (z17) {
                            m2.j("MicroMsg.C2CWildFileCleaner", "cleanRecord, report new wild, fe.relPath = " + relPath, null);
                            Iterator it7 = ((ArrayList) k(x1Var)).iterator();
                            long j29 = 0;
                            while (it7.hasNext()) {
                                x1 x1Var2 = (x1) it7.next();
                                StringBuilder sb7 = new StringBuilder("cleanRecord, wild, finalMsgLocalId = ");
                                sb7.append(jLongValue);
                                sb7.append(", file.path = ");
                                sb7.append(x1Var2.f199917a);
                                sb7.append(", fe.path = ");
                                sb7.append(relPath);
                                sb7.append(", size = ");
                                long j36 = j28;
                                sb7.append(x1Var.f199920d);
                                m2.j("MicroMsg.C2CWildFileCleaner", sb7.toString(), null);
                                if (list2 != null) {
                                    ql3.f.INSTANCE.c(i17, Integer.valueOf(f271593h), Integer.valueOf(i16), 0, 0, Long.valueOf(x1Var.f199919c), Long.valueOf(jLongValue), 0, 0, 0, x1Var.f199917a, x1Var2.f199917a);
                                } else {
                                    long j37 = x1Var2.f199920d;
                                    j27 += j37;
                                    j29 += j37;
                                }
                                j28 = j36;
                            }
                            long j38 = j28;
                            j28 = h(x1Var) ? j38 + j29 : j38;
                        }
                        m2.j("MicroMsg.C2CWildFileCleaner", "cleanRecord done relPath = ".concat(relPath), null);
                        obj2 = null;
                        it6 = it5;
                        jCurrentTimeMillis = j26;
                    } else {
                        j18 = jCurrentTimeMillis;
                        it = it6;
                        j19 = j28;
                        obj = null;
                        obj2 = obj;
                        it6 = it;
                        jCurrentTimeMillis = j18;
                        j28 = j19;
                    }
                }
            }
            j18 = jCurrentTimeMillis;
            it = it6;
            j19 = j28;
            obj = obj2;
            obj2 = obj;
            it6 = it;
            jCurrentTimeMillis = j18;
            j28 = j19;
        }
        if (!z16) {
            r4.G().y("recordWildTotalSize", j27);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(f271598m);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(z16 ? -1 : 1);
        objArr[3] = Long.valueOf(jCurrentTimeMillis2);
        objArr[4] = Long.valueOf(j27);
        objArr[5] = Long.valueOf(j17);
        fVar.c(i17, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void f(CancellationSignal cancellationSignal, List list, List list2) throws NoSuchAlgorithmException {
        int i16;
        boolean z16;
        int i17;
        long j16;
        long j17;
        long j18;
        long j19;
        long j26;
        ?? r66;
        long j27;
        long j28;
        LinkedHashSet linkedHashSet;
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanVideo", null);
        if (list == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanVideo, fileEntryList.size = " + list.size(), null);
        r4 r4VarE = r4.E(f271601p, rg0.j1.b().h(), 1);
        r4 r4VarE2 = r4.E(f271602q, rg0.j1.b().h(), 1);
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        boolean z17 = false;
        for (String str : f271600o) {
            Cursor cursorN8 = ((u1) ((i3) rg0.j1.s(i3.class))).Ka().n8(str, new String[]{"imgPath"}, 43);
            while (true) {
                if (!cursorN8.moveToNext()) {
                    break;
                }
                if (cancellationSignal.isCanceled()) {
                    z17 = true;
                    break;
                } else {
                    String string = cursorN8.getString(0);
                    kotlin.jvm.internal.o.d(string);
                    linkedHashSet2.add(string);
                }
            }
            cursorN8.close();
        }
        Cursor cursorL = h43.k0.da().f259068d.l("massendinfo", new String[]{FFmpegMetadataRetriever.METADATA_KEY_FILENAME}, "msgtype=43", null, null, null, null);
        if (cursorL == null) {
            cursorL = null;
        }
        if (cursorL != null) {
            while (true) {
                if (!cursorL.moveToNext()) {
                    break;
                }
                if (cancellationSignal.isCanceled()) {
                    z17 = true;
                    break;
                } else {
                    String string2 = cursorL.getString(0);
                    kotlin.jvm.internal.o.d(string2);
                    linkedHashSet2.add(string2);
                }
            }
            cursorL.close();
        }
        Iterator it = list.iterator();
        long j29 = 0;
        long j36 = 0;
        int i18 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            i16 = f271589d;
            z16 = z17;
            i17 = f271588c;
            if (!zHasNext) {
                j16 = jCurrentTimeMillis;
                j17 = j29;
                j18 = j36;
                break;
            }
            int i19 = i18 + 1;
            Iterator it5 = it;
            x1 x1Var = (x1) it.next();
            if (cancellationSignal.isCanceled()) {
                j16 = jCurrentTimeMillis;
                j17 = j29;
                j18 = j36;
                z16 = true;
                break;
            }
            if (x1Var.f199922f) {
                j26 = jCurrentTimeMillis;
                r66 = linkedHashSet2;
                j27 = j29;
                j28 = j36;
            } else {
                j26 = jCurrentTimeMillis;
                String name = x1Var.f199918b;
                kotlin.jvm.internal.o.f(name, "name");
                boolean zY = wk5.n0.y(name, ".", false);
                int i26 = f271591f;
                j28 = j36;
                long j37 = x1Var.f199919c;
                LinkedHashSet linkedHashSet3 = linkedHashSet2;
                j27 = j29;
                long j38 = x1Var.f199920d;
                if (zY) {
                    String strSubstring = name.substring(0, wk5.n0.M(name, ".", 0, false, 6, null));
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    if (wk5.i0.l(strSubstring, oa.b.ORIGIN, false)) {
                        strSubstring = wk5.n0.W(strSubstring, oa.b.ORIGIN);
                    }
                    r66 = linkedHashSet3;
                    if (!r66.contains(strSubstring)) {
                        m2.j("MicroMsg.C2CWildFileCleaner", "cleanVideo, report new wild, fe.relPath = " + x1Var.f199917a, null);
                        if (list2 != null) {
                            oh5.o oVar = (oh5.o) list2.get(i18);
                            ql3.f.INSTANCE.c(i17, Integer.valueOf(i26), Integer.valueOf(i16), 0, oVar.f319917f, Long.valueOf(j37), 0, 0, 0, 0, oVar.f319915d, oVar.f319916e);
                            Object obj = oVar.f319915d;
                            r4VarE.remove((String) obj);
                            r4VarE2.remove((String) obj);
                            linkedHashSet = r66;
                            it = it5;
                            linkedHashSet2 = linkedHashSet;
                            z17 = z16;
                            i18 = i19;
                            jCurrentTimeMillis = j26;
                            j36 = j28;
                            j29 = j27;
                        } else {
                            long j39 = j27 + j38;
                            if (h(x1Var)) {
                                long j46 = j28 + j38;
                                linkedHashSet2 = r66;
                                j29 = j39;
                                z17 = z16;
                                i18 = i19;
                                j36 = j46;
                                jCurrentTimeMillis = j26;
                                it = it5;
                            } else {
                                it = it5;
                                linkedHashSet2 = r66;
                                j29 = j39;
                                z17 = z16;
                                i18 = i19;
                                jCurrentTimeMillis = j26;
                                j36 = j28;
                            }
                        }
                    }
                } else {
                    if (list2 != null) {
                        oh5.o oVar2 = (oh5.o) list2.get(i18);
                        ql3.f.INSTANCE.c(i17, Integer.valueOf(i26), Integer.valueOf(i16), 0, oVar2.f319917f, Long.valueOf(j37), 0, 0, 0, 0, oVar2.f319915d, oVar2.f319916e);
                        Object obj2 = oVar2.f319915d;
                        r4VarE.remove((String) obj2);
                        r4VarE2.remove((String) obj2);
                        j29 = j27;
                    } else {
                        j29 = j27 + j38;
                        h(x1Var);
                    }
                    it = it5;
                    z17 = z16;
                    i18 = i19;
                    jCurrentTimeMillis = j26;
                    j36 = j28;
                    linkedHashSet2 = linkedHashSet3;
                }
            }
            linkedHashSet = r66;
            it = it5;
            linkedHashSet2 = linkedHashSet;
            z17 = z16;
            i18 = i19;
            jCurrentTimeMillis = j26;
            j36 = j28;
            j29 = j27;
        }
        if (z16) {
            j19 = j17;
        } else {
            j19 = j17;
            r4.G().y("videoWildTotalSize", j19);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
        ql3.f fVar = ql3.f.INSTANCE;
        Object[] objArr = new Object[6];
        objArr[0] = Integer.valueOf(f271596k);
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = Integer.valueOf(z16 ? -1 : 1);
        objArr[3] = Long.valueOf(jCurrentTimeMillis2);
        objArr[4] = Long.valueOf(j19);
        objArr[5] = Long.valueOf(j18);
        fVar.c(i17, objArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00c6  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(com.tencent.wcdb.support.CancellationSignal r35, java.util.List r36, java.util.List r37) throws java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 535
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io1.m.g(com.tencent.wcdb.support.CancellationSignal, java.util.List, java.util.List):void");
    }

    public final boolean h(x1 x1Var) {
        boolean zB;
        boolean z16;
        if (x1Var == null) {
            m2.j("MicroMsg.C2CWildFileCleaner", "deleteFile fe null", null);
            return false;
        }
        StringBuilder sb6 = new StringBuilder("will deleteFile, fe = ");
        String str = x1Var.f199917a;
        sb6.append(str);
        sb6.append(", modifiedTime = ");
        long j16 = x1Var.f199921e;
        sb6.append(j16);
        m2.j("MicroMsg.C2CWildFileCleaner", sb6.toString(), null);
        if (rg0.j1.u().d().q(89, 0) == 2) {
            m2.j("MicroMsg.C2CWildFileCleaner", "scanAndCleanAll, once corrupt. skip cleanup", null);
            zB = false;
        } else {
            zB = kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_clean_wild_file_exist_c2c_file_clean", "0", false, true));
        }
        if (!zB) {
            return false;
        }
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && System.currentTimeMillis() - j16 <= 604800000) {
            return false;
        }
        boolean zB2 = x1Var.b(true);
        m2.j("MicroMsg.C2CWildFileCleaner", "deleteFile done, fe = " + str + ", ret = " + zB2 + ", modifiedTime = " + j16, null);
        return zB2;
    }

    public final String j(String str) {
        if (str == null) {
            return "";
        }
        if (!wk5.n0.y(str, "://", false)) {
            return str;
        }
        String strSubstring = str.substring(wk5.n0.I(str, "://", 0, false, 6, null) + 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final List k(x1 x1Var) {
        Iterable<x1> iterableD;
        ArrayList arrayList = new ArrayList();
        if (x1Var.f199922f && (iterableD = x1Var.d()) != null) {
            for (x1 x1Var2 : iterableD) {
                if (x1Var2.f199922f) {
                    arrayList.addAll(f271586a.k(x1Var2));
                } else {
                    arrayList.add(x1Var2);
                }
            }
        }
        return arrayList;
    }

    public final boolean l() {
        boolean z16;
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        return z16 || kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_clean_wild_file_new_c2c_file", "0", false, true));
    }

    public final synchronized void m(CancellationSignal cancellationSignal) {
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanAll", null);
        if (!kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_clean_wild_file_exist_c2c_file_scan", "0", false, true))) {
            m2.j("MicroMsg.C2CWildFileCleaner", "cleanAll, expt false return", null);
            return;
        }
        if (rg0.j1.u().k()) {
            ql3.f.INSTANCE.kvStat(22046, "image2-hasCorruptedDB");
            m2.j("MicroMsg.C2CWildFileCleaner", "scanAndCleanAll, hasCorruptedDB, skip cleanup.", null);
        } else if (rg0.j1.u().a()) {
            ql3.f.INSTANCE.kvStat(22046, "image2-C2CToBeRescued");
            m2.j("MicroMsg.C2CWildFileCleaner", "scanAndCleanAll, c2cErrorToBeRescued, skip cleanup.", null);
        } else {
            if (cancellationSignal == null) {
                m2.j("MicroMsg.C2CWildFileCleaner", "scanAndCleanAll cs is null, skip cleanup", null);
                return;
            }
            Iterator it = ph5.c0.n(ph5.c0.i(new h(cancellationSignal), new i(cancellationSignal), new j(cancellationSignal), new k(cancellationSignal), new l(cancellationSignal)), hi5.e.f262034d).iterator();
            while (it.hasNext()) {
                ((di5.a) it.next()).invoke();
            }
        }
    }
}
