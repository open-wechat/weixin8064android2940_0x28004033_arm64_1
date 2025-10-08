package com.tencent.mm.storage;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class r2 extends ht4.y0 {

    /* renamed from: n */
    public static final String[] f183713n = {"CREATE TABLE IF NOT EXISTS userinfo ( id INTEGER PRIMARY KEY, type INT, value TEXT )", "CREATE TABLE IF NOT EXISTS userinfo2 ( sid TEXT PRIMARY KEY, type INT, value TEXT )"};

    /* renamed from: o */
    public static final int[] f183714o = {14, 15, 89, 92, 8197, 8198};

    /* renamed from: p */
    public static final Object f183715p = new Object();

    /* renamed from: q */
    public static final byte[] f183716q = new byte[0];

    /* renamed from: r */
    public static boolean f183717r = !"0".equals(qy1.d.g().j("clicfg_confstg_use_mmkv", "1", true, true));

    /* renamed from: s */
    public static long f183718s = System.currentTimeMillis();

    /* renamed from: t */
    public static boolean f183719t = !"0".equals(qy1.d.g().j("clicfg_confstg_mmkv_only", "0", true, true));

    /* renamed from: u */
    public static long f183720u = System.currentTimeMillis();

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.r4 f183721d;

    /* renamed from: e */
    public final com.tencent.mm.sdk.platformtools.r4 f183722e;

    /* renamed from: f */
    public final xu4.a0 f183723f;

    /* renamed from: g */
    public final u2 f183724g;

    /* renamed from: h */
    public final u2 f183725h;

    /* renamed from: k */
    public final com.tencent.mm.sdk.platformtools.q3 f183728k;

    /* renamed from: l */
    public volatile boolean f183729l;

    /* renamed from: i */
    public HashMap f183726i = new HashMap();

    /* renamed from: j */
    public HashMap f183727j = new HashMap();

    /* renamed from: m */
    public final Runnable f183730m = new s2(this);

    public r2(xu4.a0 a0Var) throws NoSuchAlgorithmException {
        this.f183723f = a0Var;
        int iH = rg0.j1.b().h();
        com.tencent.mm.sdk.platformtools.r4 r4VarE = com.tencent.mm.sdk.platformtools.r4.E("ConfigStorage1", iH, 2);
        this.f183721d = r4VarE;
        com.tencent.mm.sdk.platformtools.r4 r4VarE2 = com.tencent.mm.sdk.platformtools.r4.E("ConfigStorage2", iH, 2);
        this.f183722e = r4VarE2;
        this.f183724g = new u2(this, r4VarE, "userinfo", gl.d4.COL_ID, 512);
        this.f183725h = new u2(this, r4VarE2, "userinfo2", TPReportKeys.LiveExKeys.LIVE_EX_STREAM_ID, 512);
        this.f183728k = new com.tencent.mm.sdk.platformtools.q3("ConfigStorage");
    }

    public static void g(com.tencent.mm.sdk.platformtools.r4 r4Var, long j16, long[] jArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - jArr[0] < 1800000) {
            return;
        }
        long jA = r4Var.a();
        long jT = r4Var.T();
        if (jT - jA > j16) {
            r4Var.V();
            jArr[0] = jCurrentTimeMillis;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorage", "Trim MMKV, before: %d, actual: %d, after: %d, cost: %d", Long.valueOf(jT), Long.valueOf(jA), Long.valueOf(r4Var.T()), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    public static byte[] h(Object obj) {
        ByteBuffer byteBufferAllocate;
        if (obj == null || obj == f183715p) {
            return f183716q;
        }
        if (obj instanceof Integer) {
            byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.put((byte) 1).putInt(((Integer) obj).intValue());
        } else if (obj instanceof Long) {
            byteBufferAllocate = ByteBuffer.allocate(9);
            byteBufferAllocate.put((byte) 2).putLong(((Long) obj).longValue());
        } else if (obj instanceof String) {
            byte[] bytes = ((String) obj).getBytes();
            byteBufferAllocate = ByteBuffer.allocate(bytes.length + 1);
            byteBufferAllocate.put((byte) 3).put(bytes);
        } else if (obj instanceof Boolean) {
            byteBufferAllocate = ByteBuffer.allocate(2);
            byteBufferAllocate.put((byte) 4).put(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
        } else if (obj instanceof Float) {
            byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.put((byte) 5).putFloat(((Float) obj).floatValue());
        } else {
            if (!(obj instanceof Double)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorage", "unresolve failed, unknown type=" + obj.getClass(), null);
                return null;
            }
            byteBufferAllocate = ByteBuffer.allocate(9);
            byteBufferAllocate.put((byte) 6).putDouble(((Double) obj).doubleValue());
        }
        return byteBufferAllocate.array();
    }

    public void A(int i16, long j16) {
        w(i16, Long.valueOf(j16));
    }

    @Override // ht4.y0
    public void b(final int i16, final ht4.y0 y0Var, final Object obj) {
        super.b(i16, y0Var, obj);
        zq.g.b(t2.class, new zq.o() { // from class: com.tencent.mm.storage.r2$$a
            @Override // zq.o
            public final boolean a(zq.n nVar) {
                ((t2) nVar).g(i16, y0Var, obj);
                return false;
            }
        });
    }

    @Override // ht4.y0
    public boolean f() {
        xu4.a0 a0Var = this.f183723f;
        if (a0Var != null && !a0Var.m()) {
            return true;
        }
        Object[] objArr = new Object[1];
        objArr[0] = a0Var == null ? "null" : Boolean.valueOf(a0Var.m());
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConfigStorage", "shouldProcessEvent db is close :%s", objArr);
        return false;
    }

    public void i(boolean z16) {
        synchronized (this) {
            this.f183728k.removeCallbacks(this.f183730m);
            this.f183728k.post(this.f183730m);
            this.f183729l = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorage", "Posted appendAllToDisk", null);
    }

    public final boolean j(String str, Object obj, boolean z16) {
        if (obj == null && z16) {
            return true;
        }
        if ((obj instanceof Integer) && str.equals("INT")) {
            return true;
        }
        if ((obj instanceof Long) && str.equals("LONG")) {
            return true;
        }
        if ((obj instanceof String) && str.equals("STRING")) {
            return true;
        }
        if ((obj instanceof Boolean) && str.equals("BOOLEAN")) {
            return true;
        }
        if ((obj instanceof Float) && str.equals("FLOAT")) {
            return true;
        }
        if ((obj instanceof Double) && str.equals("DOUBLE")) {
            return true;
        }
        if (obj == null || !vs4.c.a()) {
            if (!z16) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigStorage", "checkType failed, input type and value[%s, %s] are not match", str, obj);
            return false;
        }
        nh5.a.h("checkType failed, input type and value[" + str + ", " + obj + "] are not match");
        throw null;
    }

    public Object k(int i16) {
        return l(i16, null);
    }

    public Object l(int i16, Object obj) {
        nh5.a.d("db is null", this.f183723f);
        Object obj2 = this.f183724g.get(Integer.valueOf(i16));
        return (obj2 == null || obj2 == f183715p) ? obj : obj2;
    }

    public Object m(y2 y2Var, Object obj) {
        return y2Var == null ? obj : p(y2Var.name(), obj);
    }

    public boolean n(int i16, boolean z16) {
        Object objL = l(i16, Boolean.valueOf(z16));
        return objL instanceof Boolean ? ((Boolean) objL).booleanValue() : z16;
    }

    public boolean o(y2 y2Var, boolean z16) {
        Object objM = m(y2Var, Boolean.valueOf(z16));
        return objM instanceof Boolean ? ((Boolean) objM).booleanValue() : z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object p(java.lang.String r9, java.lang.Object r10) {
        /*
            r8 = this;
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r9)
            if (r0 == 0) goto L7
            return r10
        L7:
            r0 = 95
            int r1 = r9.lastIndexOf(r0)
            java.lang.String r2 = "Key name '"
            if (r1 < 0) goto La5
            int r3 = r9.length()
            r4 = 1
            int r3 = r3 - r4
            r5 = 0
            if (r3 <= r1) goto L50
            int r6 = r3 + (-1)
            char r3 = r9.charAt(r3)
            r7 = 67
            if (r3 == r7) goto L25
            goto L50
        L25:
            if (r6 <= r1) goto L50
            int r3 = r6 + (-1)
            char r6 = r9.charAt(r6)
            r7 = 78
            if (r6 == r7) goto L32
            goto L50
        L32:
            if (r3 <= r1) goto L50
            int r6 = r3 + (-1)
            char r3 = r9.charAt(r3)
            r7 = 89
            if (r3 == r7) goto L3f
            goto L50
        L3f:
            if (r6 <= r1) goto L50
            int r3 = r6 + (-1)
            char r6 = r9.charAt(r6)
            r7 = 83
            if (r6 == r7) goto L4c
            goto L50
        L4c:
            if (r3 != r1) goto L50
            r3 = r4
            goto L51
        L50:
            r3 = r5
        L51:
            if (r3 == 0) goto L73
            int r3 = r1 + (-1)
            int r0 = r9.lastIndexOf(r0, r3)
            if (r0 < 0) goto L5c
            goto L74
        L5c:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r9)
            java.lang.String r9 = "' end with 'SYNC' must contains value type name before 'SYNC'."
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.<init>(r9)
            throw r10
        L73:
            r0 = -1
        L74:
            if (r0 < 0) goto L7b
            java.lang.String r2 = r9.substring(r5, r1)
            goto L7c
        L7b:
            r2 = r9
        L7c:
            java.lang.String r3 = "db is null"
            xu4.a0 r6 = r8.f183723f
            nh5.a.d(r3, r6)
            com.tencent.mm.storage.u2 r3 = r8.f183725h
            java.lang.Object r2 = r3.get(r2)
            if (r2 == 0) goto L8f
            java.lang.Object r3 = com.tencent.mm.storage.r2.f183715p
            if (r2 != r3) goto L90
        L8f:
            r2 = r10
        L90:
            if (r0 < 0) goto L98
            int r0 = r0 + r4
            java.lang.String r9 = r9.substring(r0, r1)
            goto L9d
        L98:
            int r1 = r1 + r4
            java.lang.String r9 = r9.substring(r1)
        L9d:
            boolean r9 = r8.j(r9, r2, r5)
            if (r9 != 0) goto La4
            return r10
        La4:
            return r2
        La5:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            r0.append(r9)
            java.lang.String r9 = "' must end with value type name seperated with '_'."
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.r2.p(java.lang.String, java.lang.Object):java.lang.Object");
    }

    public int q(int i16, int i17) {
        Integer num = (Integer) l(i16, null);
        return num == null ? i17 : num.intValue();
    }

    public int r(y2 y2Var, int i16) {
        Object objM = m(y2Var, Integer.valueOf(i16));
        return objM instanceof Integer ? ((Integer) objM).intValue() : i16;
    }

    public long s(int i16, long j16) {
        Long l16 = (Long) l(i16, null);
        return l16 == null ? j16 : l16.longValue();
    }

    public long t(y2 y2Var, long j16) {
        Object objM = m(y2Var, Long.valueOf(j16));
        return objM instanceof Long ? ((Long) objM).longValue() : j16;
    }

    public String u(int i16, String str) {
        Object objL = l(i16, str);
        return objL instanceof String ? (String) objL : str;
    }

    public String v(y2 y2Var, String str) {
        Object objM = m(y2Var, str);
        return objM instanceof String ? (String) objM : str;
    }

    public void w(int i16, Object obj) {
        nh5.a.d("db is null", this.f183723f);
        if (obj == null) {
            obj = f183715p;
        }
        if (!obj.equals(this.f183724g.put(Integer.valueOf(i16), obj))) {
            synchronized (this) {
                this.f183726i.put(Integer.valueOf(i16), obj);
                if (!this.f183729l) {
                    this.f183729l = true;
                    this.f183728k.postDelayed(this.f183730m, 30000L);
                }
            }
            b(obj == f183715p ? 5 : 4, this, Integer.valueOf(i16));
        }
        StringBuilder sb6 = new StringBuilder("SET: ");
        sb6.append(i16);
        sb6.append(" => ");
        sb6.append(obj == f183715p ? "(DELETED)" : obj.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigStorage", sb6.toString(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void x(com.tencent.mm.storage.y2 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.r2.x(com.tencent.mm.storage.y2, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void y(java.lang.String r9, java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.r2.y(java.lang.String, java.lang.Object):void");
    }

    public void z(int i16, int i17) {
        w(i16, Integer.valueOf(i17));
    }
}
