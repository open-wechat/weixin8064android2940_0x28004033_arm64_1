package nw1;

import com.tencent.mm.sdk.platformtools.m2;
import ht4.e0;
import ht4.i0;
import ht4.l0;
import java.util.HashMap;
import rg0.j1;
import xu4.a0;
import ym5.l;
import yy0.k0;

/* loaded from: classes8.dex */
public class e implements f {

    /* renamed from: d */
    public static final String[] f314864d;

    /* renamed from: e */
    public static final String[] f314865e;

    /* renamed from: f */
    public static final HashMap f314866f;

    /* renamed from: a */
    public final int f314867a;

    /* renamed from: b */
    public k0 f314868b;

    /* renamed from: c */
    public d f314869c;

    static {
        e0 e0Var = vw1.a.f387018u;
        f314864d = new String[]{l0.getCreateSQLs(e0Var, "EdgeComputingCacheDataModel_Instance")};
        f314865e = new String[]{l0.getCreateSQLs(e0Var, "EdgeComputingCacheDataModel_Normal")};
        HashMap map = new HashMap();
        f314866f = map;
        map.put(-91701509, new b());
        map.put(-756345559, new c());
    }

    public e(int i16) {
        this.f314867a = i16;
    }

    @Override // nw1.f
    public void a(vw1.a aVar) {
        d dVar;
        long jN;
        a0 a0Var;
        if (aVar == null || (dVar = this.f314869c) == null) {
            return;
        }
        i0 i0Var = dVar.f314862d;
        if (i0Var instanceof a0) {
            a0Var = (a0) i0Var;
            jN = a0Var.n();
        } else {
            jN = -1;
            a0Var = null;
        }
        try {
            try {
                aVar.field_configID = aVar.f387019r;
                aVar.field_reportTimeEC = aVar.f387020s;
                aVar.field_data = aVar.f387021t;
                if (!dVar.insertNotify(aVar, false)) {
                    m2.e("EdgeComputingCacheWCDBDao", "[EdgeComputingCacheWCDBDao] saveCache fail, configID : " + aVar.f387019r, null);
                }
                if (a0Var == null) {
                    return;
                }
            } catch (Exception e16) {
                m2.e("EdgeComputingCacheWCDBDao", "[EdgeComputingCacheWCDBDao] saveCache throw Exception : " + e16.getMessage(), null);
                if (a0Var == null) {
                    return;
                }
            }
            a0Var.h(jN);
        } catch (Throwable th6) {
            if (a0Var != null) {
                a0Var.h(jN);
            }
            throw th6;
        }
    }

    @Override // nw1.f
    public void b(long j16) {
        long jN;
        a0 a0Var;
        d dVar = this.f314869c;
        if (dVar == null) {
            return;
        }
        i0 i0Var = dVar.f314862d;
        if (i0Var instanceof a0) {
            a0Var = (a0) i0Var;
            jN = a0Var.n();
        } else {
            jN = -1;
            a0Var = null;
        }
        try {
            try {
                m2.e("EdgeComputingCacheWCDBDao", "[EdgeComputingCacheWCDBDao] removeExpireCaches ret : " + i0Var.delete(dVar.f314863e, "reportTimeEC<?", new String[]{String.valueOf(j16)}), null);
                if (a0Var == null) {
                    return;
                }
            } catch (Exception e16) {
                m2.e("EdgeComputingCacheWCDBDao", "[EdgeComputingCacheWCDBDao] removeExpireCaches throw Exception : " + e16.getMessage(), null);
                if (a0Var == null) {
                    return;
                }
            }
            a0Var.h(jN);
        } catch (Throwable th6) {
            if (a0Var != null) {
                a0Var.h(jN);
            }
            throw th6;
        }
    }

    @Override // nw1.f
    public void c() {
    }

    @Override // nw1.f
    public void close() {
        this.f314869c = null;
        k0 k0Var = this.f314868b;
        if (k0Var != null) {
            k0Var.A(hashCode());
        }
        this.f314868b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00d4 A[PHI: r3
  0x00d4: PHI (r3v2 android.database.Cursor) = (r3v3 android.database.Cursor), (r3v8 android.database.Cursor) binds: [B:92:0x00d2, B:83:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00dd  */
    @Override // nw1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.List d(java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 228
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nw1.e.d(java.lang.String):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0044 A[PHI: r0 r2
  0x0044: PHI (r0v7 android.database.Cursor) = (r0v6 android.database.Cursor), (r0v9 android.database.Cursor) binds: [B:53:0x0042, B:46:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x0044: PHI (r2v2 int) = (r2v0 int), (r2v6 int) binds: [B:53:0x0042, B:46:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x004e  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // nw1.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long e() throws java.lang.Throwable {
        /*
            r12 = this;
            nw1.d r0 = r12.f314869c
            if (r0 != 0) goto L7
            r0 = 0
            return r0
        L7:
            r0.getClass()
            java.lang.String r1 = "[EdgeComputingCacheWCDBDao] cachesSize throw Exception : "
            r2 = 0
            r3 = 0
            ht4.i0 r4 = r0.f314862d     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            java.lang.String r5 = r0.f314863e     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            android.database.Cursor r0 = r4.l(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L28 java.lang.Exception -> L2a
            if (r0 == 0) goto L25
            int r2 = r0.getCount()     // Catch: java.lang.Exception -> L23 java.lang.Throwable -> L49
            goto L25
        L23:
            r4 = move-exception
            goto L2d
        L25:
            if (r0 == 0) goto L47
            goto L44
        L28:
            r0 = move-exception
            goto L4c
        L2a:
            r0 = move-exception
            r4 = r0
            r0 = r3
        L2d:
            java.lang.String r5 = "EdgeComputingCacheWCDBDao"
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = r4.getMessage()     // Catch: java.lang.Throwable -> L49
            r6.append(r1)     // Catch: java.lang.Throwable -> L49
            java.lang.String r1 = r6.toString()     // Catch: java.lang.Throwable -> L49
            com.tencent.mm.sdk.platformtools.m2.e(r5, r1, r3)     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L47
        L44:
            r0.close()
        L47:
            long r0 = (long) r2
            return r0
        L49:
            r1 = move-exception
            r3 = r0
            r0 = r1
        L4c:
            if (r3 == 0) goto L51
            r3.close()
        L51:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nw1.e.e():long");
    }

    @Override // nw1.f
    public void remove(String str) {
        d dVar;
        long jN;
        a0 a0Var;
        if (l.e(str) || (dVar = this.f314869c) == null) {
            return;
        }
        if (l.e(str)) {
            dVar.getClass();
            return;
        }
        i0 i0Var = dVar.f314862d;
        if (i0Var instanceof a0) {
            a0Var = (a0) i0Var;
            jN = a0Var.n();
        } else {
            jN = -1;
            a0Var = null;
        }
        try {
            try {
                m2.e("EdgeComputingCacheWCDBDao", "[EdgeComputingCacheWCDBDao] removeCaches ret : " + i0Var.delete(dVar.f314863e, "configID=?", new String[]{str}), null);
                if (a0Var == null) {
                    return;
                }
            } catch (Exception e16) {
                m2.e("EdgeComputingCacheWCDBDao", "[EdgeComputingCacheWCDBDao] removeCaches throw Exception : " + e16.getMessage(), null);
                if (a0Var == null) {
                    return;
                }
            }
            a0Var.h(jN);
        } catch (Throwable th6) {
            if (a0Var != null) {
                a0Var.h(jN);
            }
            throw th6;
        }
    }

    @Override // nw1.f
    public void reset() {
        k0 k0VarA;
        String str = null;
        this.f314869c = null;
        k0 k0Var = this.f314868b;
        if (k0Var != null) {
            k0Var.A(hashCode());
        }
        this.f314868b = null;
        try {
            k0VarA = yy0.l0.a(hashCode(), j1.u().h() + "Edge.db", f314866f, true);
        } catch (Exception e16) {
            m2.e("EdgeComputingCacheStrategyWCDB", "[EdgeComputingCacheStrategyWCDB] createDataBase throw Exception : " + e16.getMessage(), null);
            k0VarA = null;
        }
        if (k0VarA == null) {
            m2.e("EdgeComputingCacheStrategyWCDB", "[EdgeComputingCacheStrategyWCDB] reset dataDB is null", null);
            return;
        }
        this.f314868b = k0VarA;
        int i16 = this.f314867a;
        if (i16 == 2) {
            str = "EdgeComputingCacheDataModel_Instance";
        } else if (i16 == 1) {
            str = "EdgeComputingCacheDataModel_Normal";
        }
        this.f314869c = new d(this, k0VarA, str, new String[0]);
    }
}
