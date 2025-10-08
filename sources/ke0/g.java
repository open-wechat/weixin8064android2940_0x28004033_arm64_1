package ke0;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* loaded from: classes13.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f288784a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f288785b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final SparseArray f288786c = new SparseArray();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f288787d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public final Random f288788e = new Random();

    /* renamed from: f, reason: collision with root package name */
    public r2 f288789f = null;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ke0.e a(int r9) {
        /*
            r8 = this;
            android.util.SparseArray r0 = r8.f288784a
            java.lang.Object r1 = r0.get(r9)
            ke0.e r1 = (ke0.e) r1
            if (r1 != 0) goto L73
            com.tencent.mm.storage.r2 r1 = r8.f288789f
            r2 = 0
            java.lang.Object r1 = r1.l(r9, r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L16
            goto L6d
        L16:
            java.lang.String r3 = "\\|"
            java.lang.String[] r3 = r1.split(r3)
            int r4 = r3.length
            r5 = 3
            java.lang.String r6 = "MicroMsg.NewBadgeDecoder"
            if (r4 == r5) goto L2c
            java.lang.String r3 = "loadDataSource array.length != 3 content %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r6, r3, r1)
            goto L6d
        L2c:
            r4 = 0
            r4 = r3[r4]     // Catch: java.lang.Exception -> L54
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L54
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L54
            r5 = 1
            r5 = r3[r5]     // Catch: java.lang.Exception -> L54
            java.lang.String r5 = r8.j(r5)     // Catch: java.lang.Exception -> L54
            r7 = 2
            r3 = r3[r7]     // Catch: java.lang.Exception -> L54
            java.lang.String r3 = r8.j(r3)     // Catch: java.lang.Exception -> L54
            ke0.e r7 = new ke0.e     // Catch: java.lang.Exception -> L54
            r7.<init>(r8)     // Catch: java.lang.Exception -> L54
            r7.f288775a = r9     // Catch: java.lang.Exception -> L54
            r7.f288777c = r4     // Catch: java.lang.Exception -> L54
            r7.f288778d = r5     // Catch: java.lang.Exception -> L54
            r7.f288779e = r3     // Catch: java.lang.Exception -> L54
            r1 = r7
            goto L6e
        L54:
            r3 = move-exception
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.c4.c(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "exception:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r4, r3)
            java.lang.String r3 = "loadDataSource exception content %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r6, r3, r1)
        L6d:
            r1 = r2
        L6e:
            if (r1 == 0) goto L73
            r0.put(r9, r1)
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ke0.g.a(int):ke0.e");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ke0.e b(com.tencent.mm.storage.y2 r9) {
        /*
            r8 = this;
            java.util.HashMap r0 = r8.f288785b
            java.lang.Object r1 = r0.get(r9)
            ke0.e r1 = (ke0.e) r1
            if (r1 != 0) goto L73
            com.tencent.mm.storage.r2 r1 = r8.f288789f
            r2 = 0
            java.lang.Object r1 = r1.m(r9, r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L16
            goto L6d
        L16:
            java.lang.String r3 = "\\|"
            java.lang.String[] r3 = r1.split(r3)
            int r4 = r3.length
            r5 = 3
            java.lang.String r6 = "MicroMsg.NewBadgeDecoder"
            if (r4 == r5) goto L2c
            java.lang.String r3 = "loadDataSource array.length != 3 content %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r6, r3, r1)
            goto L6d
        L2c:
            r4 = 0
            r4 = r3[r4]     // Catch: java.lang.Exception -> L54
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Exception -> L54
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L54
            r5 = 1
            r5 = r3[r5]     // Catch: java.lang.Exception -> L54
            java.lang.String r5 = r8.j(r5)     // Catch: java.lang.Exception -> L54
            r7 = 2
            r3 = r3[r7]     // Catch: java.lang.Exception -> L54
            java.lang.String r3 = r8.j(r3)     // Catch: java.lang.Exception -> L54
            ke0.e r7 = new ke0.e     // Catch: java.lang.Exception -> L54
            r7.<init>(r8)     // Catch: java.lang.Exception -> L54
            r7.f288776b = r9     // Catch: java.lang.Exception -> L54
            r7.f288777c = r4     // Catch: java.lang.Exception -> L54
            r7.f288778d = r5     // Catch: java.lang.Exception -> L54
            r7.f288779e = r3     // Catch: java.lang.Exception -> L54
            r1 = r7
            goto L6e
        L54:
            r3 = move-exception
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.c4.c(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r4 = "exception:%s"
            com.tencent.mm.sdk.platformtools.m2.e(r6, r4, r3)
            java.lang.String r3 = "loadDataSource exception content %s"
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            com.tencent.mm.sdk.platformtools.m2.e(r6, r3, r1)
        L6d:
            r1 = r2
        L6e:
            if (r1 == 0) goto L73
            r0.put(r9, r1)
        L73:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ke0.g.b(com.tencent.mm.storage.y2):ke0.e");
    }

    public final f c(int i16) {
        SparseArray sparseArray = this.f288786c;
        f fVar = (f) sparseArray.get(i16);
        if (fVar == null) {
            String str = (String) this.f288789f.l(i16, null);
            if (str == null) {
                fVar = new f(this);
                fVar.f288780a = i16;
            } else {
                String[] strArrSplit = str.split("\\|");
                if (strArrSplit.length % 2 != 0) {
                    m2.e("MicroMsg.NewBadgeDecoder", "loadWatcher array.length %% 2 != 0 content %s", str);
                } else {
                    try {
                        f fVar2 = new f(this);
                        fVar2.f288780a = i16;
                        for (int i17 = 0; i17 < strArrSplit.length; i17 += 2) {
                            String str2 = strArrSplit[i17];
                            if (!x8.K0(str2) && str2.matches("^[\\d]+$")) {
                                fVar2.f288782c.put(Integer.valueOf(strArrSplit[i17]).intValue(), j(strArrSplit[i17 + 1]));
                            } else {
                                fVar2.f288783d.put(strArrSplit[i17], j(strArrSplit[i17 + 1]));
                            }
                        }
                        fVar = fVar2;
                    } catch (Exception e16) {
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.NewBadgeDecoder", "exception:%s", c4.c(e16));
                        m2.e("MicroMsg.NewBadgeDecoder", "loadWatcher exception content %s", str);
                    }
                }
                fVar = null;
            }
            if (fVar == null) {
                m2.e("MicroMsg.NewBadgeDecoder", "[carl] loadWatcher watcher == null", null);
                return null;
            }
            sparseArray.put(i16, fVar);
        }
        return fVar;
    }

    public final f d(y2 y2Var) {
        HashMap map = this.f288787d;
        f fVar = (f) map.get(y2Var);
        if (fVar == null) {
            String str = (String) this.f288789f.m(y2Var, null);
            if (str == null) {
                fVar = new f(this);
                fVar.f288781b = y2Var;
            } else {
                String[] strArrSplit = str.split("\\|");
                if (strArrSplit.length % 2 != 0) {
                    m2.e("MicroMsg.NewBadgeDecoder", "loadWatcher array.length %% 2 != 0 content %s", str);
                } else {
                    try {
                        f fVar2 = new f(this);
                        fVar2.f288781b = y2Var;
                        for (int i16 = 0; i16 < strArrSplit.length; i16 += 2) {
                            String str2 = strArrSplit[i16];
                            if (!x8.K0(str2) && str2.matches("^[\\d]+$")) {
                                fVar2.f288782c.put(Integer.valueOf(strArrSplit[i16]).intValue(), j(strArrSplit[i16 + 1]));
                            } else {
                                fVar2.f288783d.put(strArrSplit[i16], j(strArrSplit[i16 + 1]));
                            }
                        }
                        fVar = fVar2;
                    } catch (Exception e16) {
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.NewBadgeDecoder", "exception:%s", c4.c(e16));
                        m2.e("MicroMsg.NewBadgeDecoder", "loadWatcher exception content %s", str);
                    }
                }
                fVar = null;
            }
            if (fVar == null) {
                m2.e("MicroMsg.NewBadgeDecoder", "[carl] loadWatcher watcher == null", null);
                return null;
            }
            map.put(y2Var, fVar);
        }
        return fVar;
    }

    public final String e() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Random random = this.f288788e;
        return String.format("%d%04d", Long.valueOf(jCurrentTimeMillis), Integer.valueOf(random.nextInt(Math.abs(random.nextInt(Integer.MAX_VALUE))) % 10000));
    }

    public e f(int i16, int i17, int i18) {
        e eVarA = a(i16);
        if (eVarA == null || (i18 & eVarA.f288777c) == 0) {
            return null;
        }
        f fVarC = c(i17);
        if (fVarC == null) {
            m2.e("MicroMsg.NewBadgeDecoder", "[carl] peek, watcher == null", null);
            return null;
        }
        SparseArray sparseArray = fVarC.f288782c;
        String str = (String) sparseArray.get(i16);
        if (str != null && str.equals(eVarA.f288779e)) {
            return null;
        }
        if (str == null) {
            sparseArray.put(i16, e());
            i(fVarC);
        }
        return eVarA;
    }

    public e g(y2 y2Var, y2 y2Var2, int i16) {
        e eVarB = b(y2Var);
        if (eVarB == null || (i16 & eVarB.f288777c) == 0) {
            return null;
        }
        f fVarD = d(y2Var2);
        if (fVarD == null) {
            m2.e("MicroMsg.NewBadgeDecoder", "[carl] peek, watcher == null", null);
            return null;
        }
        HashMap map = fVarD.f288783d;
        String str = (String) map.get(y2Var.name());
        if (str != null && str.equals(eVarB.f288779e)) {
            return null;
        }
        if (str == null) {
            map.put(y2Var.name(), e());
            i(fVarD);
        }
        return eVarB;
    }

    public final void h(e eVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(eVar.f288777c);
        stringBuffer.append("|");
        stringBuffer.append(eVar.f288778d.replaceAll("\\|", "%7C"));
        stringBuffer.append("|");
        stringBuffer.append(eVar.f288779e.replaceAll("\\|", "%7C"));
        y2 y2Var = eVar.f288776b;
        if (y2Var != null) {
            this.f288789f.x(y2Var, stringBuffer.toString());
        } else {
            this.f288789f.w(eVar.f288775a, stringBuffer.toString());
        }
    }

    public final void i(f fVar) {
        StringBuffer stringBuffer = new StringBuffer();
        int i16 = 0;
        int i17 = 0;
        for (Map.Entry entry : fVar.f288783d.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (i17 != 0) {
                stringBuffer.append("|");
            }
            stringBuffer.append(str);
            stringBuffer.append("|");
            stringBuffer.append(str2.replaceAll("\\|", "%7C"));
            i17++;
        }
        while (true) {
            SparseArray sparseArray = fVar.f288782c;
            if (i16 >= sparseArray.size()) {
                break;
            }
            int iKeyAt = sparseArray.keyAt(i16);
            String str3 = (String) sparseArray.get(iKeyAt);
            if (i17 != 0) {
                stringBuffer.append("|");
            }
            stringBuffer.append(iKeyAt);
            stringBuffer.append("|");
            stringBuffer.append(str3.replaceAll("\\|", "%7C"));
            i17++;
            i16++;
        }
        y2 y2Var = fVar.f288781b;
        if (y2Var != null) {
            this.f288789f.x(y2Var, stringBuffer.toString());
        } else {
            this.f288789f.w(fVar.f288780a, stringBuffer.toString());
        }
    }

    public final String j(String str) {
        return str.replaceAll("%7C", "|");
    }
}
