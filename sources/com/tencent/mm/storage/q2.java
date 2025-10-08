package com.tencent.mm.storage;

import android.text.TextUtils;
import com.tencent.thumbplayer.utils.TPGlobalEventNofication;
import java.io.File;
import java.util.Map;
import tq4.of;

/* loaded from: classes10.dex */
public class q2 {

    /* renamed from: a */
    public final boolean f183694a;

    /* renamed from: b */
    public final String f183695b;

    /* renamed from: c */
    public String f183696c;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.r4 f183697d;

    public q2(String str) {
        boolean z16;
        if (str == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "proxySwitch commandSwitch is [%b], xSwitch is [%b]", Boolean.valueOf(com.tencent.mm.sdk.platformtools.r4.H("MMKVForStorageProxy_COMMAND_TAG").getBoolean("MMKVForStorageProxy_COMMAND_KEY", false)), Boolean.TRUE);
        if (TextUtils.isEmpty(str)) {
            z16 = false;
        } else {
            String name = new File(str).getName();
            z16 = (TextUtils.equals(name, "MM_stepcounter.cfg") || TextUtils.equals(name, "PUSH_stepcounter.cfg")) ? false : true;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "selectFile name is %s, returnVal is %b", name, Boolean.valueOf(z16));
        }
        boolean z17 = z16;
        this.f183694a = z17;
        if (z17) {
            File file = new File(str);
            String absolutePath = file.getAbsolutePath();
            if (!TextUtils.equals(absolutePath, str)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ConfigFileStorageProxyMMKV", "path is [%s], canonicalpath is [%s]", str, absolutePath);
            }
            if (!file.exists()) {
                h(43);
                k(absolutePath, false, 0L, 0L, 0L, null, null, null, 43, true);
            }
            this.f183695b = absolutePath;
            this.f183697d = com.tencent.mm.sdk.platformtools.r4.M(absolutePath);
        }
    }

    public final synchronized boolean a(Map map) {
        boolean zE;
        zE = false;
        if (this.f183697d != null && map.size() != this.f183697d.g()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "compareV2 size mmkv:%d, cfg:%d", Long.valueOf(this.f183697d.g()), Integer.valueOf(map.size()));
            if (map.containsKey(100001) && !this.f183697d.f(Integer.toString(100001))) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "compareV2 mmkv not contain md time key", null);
                h(21);
                j(21, null);
                if (this.f183697d.g() != 0) {
                    h(22);
                    j(22, null);
                }
            }
            if (this.f183697d.g() != 0) {
                h(25);
                j(25, null);
            }
        }
        long jD = d(100001, 0L);
        Object obj = map.get(100001);
        long jLongValue = obj instanceof Long ? ((Long) obj).longValue() : 0L;
        Object[] objArr = new Object[5];
        objArr[0] = Boolean.valueOf(jD == jLongValue);
        objArr[1] = Long.valueOf(jD);
        objArr[2] = Long.valueOf(this.f183697d.g());
        objArr[3] = Long.valueOf(jLongValue);
        objArr[4] = Integer.valueOf(map.size());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "compareV2 time compare result is [%b], mmkvTime is [%s], size:%d, storageTime is [%s], size:[%d]", objArr);
        if (jD == jLongValue) {
            f(map, jD, jLongValue);
        } else {
            zE = e(map, jD, jLongValue);
        }
        String strB = com.tencent.mm.sdk.platformtools.a0.b(com.tencent.mm.sdk.platformtools.a3.f181960a, of.f366641a, true);
        map.put(Integer.valueOf(TPGlobalEventNofication.EVENT_ID_UPC_CHANGED), strB);
        l(TPGlobalEventNofication.EVENT_ID_UPC_CHANGED, strB);
        if (!this.f183697d.f(Integer.toString(100001))) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            map.put(100001, Long.valueOf(jCurrentTimeMillis));
            l(100001, Long.valueOf(jCurrentTimeMillis));
            h(30);
            j(30, null);
        }
        return zE;
    }

    public final boolean b(Map map) {
        String strB = com.tencent.mm.sdk.platformtools.a0.b(com.tencent.mm.sdk.platformtools.a3.f181960a, of.f366641a, true);
        Object obj = map.get(Integer.valueOf(TPGlobalEventNofication.EVENT_ID_UPC_CHANGED));
        if (TextUtils.equals(obj instanceof String ? (String) obj : "0", "0")) {
            return false;
        }
        return !TextUtils.equals(strB, r5);
    }

    public Object c(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f183697d;
        if (r4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "get mmkv is null ,return default val", null);
            h(31);
            j(31, null);
            return obj;
        }
        ConfigFileStorageProxyMMKV$MMKVTypeObject configFileStorageProxyMMKV$MMKVTypeObject = (ConfigFileStorageProxyMMKV$MMKVTypeObject) r4Var.q(String.valueOf(i16), ConfigFileStorageProxyMMKV$MMKVTypeObject.class);
        if (configFileStorageProxyMMKV$MMKVTypeObject != null) {
            return configFileStorageProxyMMKV$MMKVTypeObject.f183221e;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "get mmkv value is null\uff0cget value fail", null);
        h(32);
        j(32, null);
        return obj;
    }

    public long d(int i16, long j16) {
        Object objC = c(i16, Long.valueOf(j16));
        return objC instanceof Long ? ((Long) objC).longValue() : j16;
    }

    public final boolean e(Map map, long j16, long j17) {
        long jLastModified = 2 + (new File(this.f183695b).lastModified() / 1000);
        if (j17 >= j16) {
            m(map);
            if (j16 != 0 || j17 <= 0) {
                h(11);
            } else {
                h(7);
            }
            i(11, jLastModified, j17, j16);
        } else {
            if (jLastModified < j16) {
                h(12);
                i(12, jLastModified, j17, j16);
                g(map);
                return true;
            }
            if (jLastModified - j16 < 600) {
                h(15);
                i(15, jLastModified, j17, j16);
                g(map);
                return true;
            }
            if (b(map)) {
                h(13);
                i(13, jLastModified, j17, j16);
            } else {
                h(14);
                i(14, jLastModified, j17, j16);
            }
            m(map);
        }
        return false;
    }

    public final boolean f(Map map, long j16, long j17) {
        if (j16 == 0) {
            Object[] objArr = new Object[2];
            com.tencent.mm.sdk.platformtools.r4 r4Var = this.f183697d;
            objArr[0] = Long.valueOf(r4Var != null ? r4Var.g() : 0L);
            objArr[1] = Integer.valueOf(map.size());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "mmkv has no data, mmkv:%d, cfg:%d", objArr);
            m(map);
            return false;
        }
        long jLastModified = 2 + (new File(this.f183695b).lastModified() / 1000);
        if (jLastModified >= j16) {
            if (jLastModified - j16 >= 600) {
                m(map);
                h(2);
                i(2, jLastModified, j17, j16);
            } else {
                if (!b(map)) {
                    return false;
                }
                h(3);
                i(3, jLastModified, j17, j16);
                m(map);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            map.put(100001, Long.valueOf(jCurrentTimeMillis));
            l(100001, Long.valueOf(jCurrentTimeMillis));
        } else {
            h(1);
            i(1, jLastModified, j17, j16);
        }
        return false;
    }

    public void g(Map map) {
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f183697d;
        if (r4Var == null || map == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "mmKVCoverStorage storage size:[%d]", Integer.valueOf(map.size()));
        map.clear();
        String[] strArrB = r4Var.b();
        if (strArrB == null || strArrB.length == 0) {
            return;
        }
        for (String str : strArrB) {
            try {
                int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(str, 0);
                ConfigFileStorageProxyMMKV$MMKVTypeObject configFileStorageProxyMMKV$MMKVTypeObject = (ConfigFileStorageProxyMMKV$MMKVTypeObject) r4Var.q(str, ConfigFileStorageProxyMMKV$MMKVTypeObject.class);
                if (configFileStorageProxyMMKV$MMKVTypeObject != null) {
                    map.put(Integer.valueOf(iD1), configFileStorageProxyMMKV$MMKVTypeObject.f183221e);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "get mmkv value is null\uff0cget value fail", null);
                    h(32);
                    j(32, null);
                }
            } catch (NumberFormatException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigFileStorageProxyMMKV", e16, "NumberFormatException", new Object[0]);
            }
        }
    }

    public void h(int i16) {
        String str;
        try {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(i16);
            String str2 = this.f183695b;
            if (TextUtils.isEmpty(str2)) {
                str = "";
            } else {
                if (TextUtils.isEmpty(this.f183696c)) {
                    this.f183696c = new File(str2).getName();
                }
                str = this.f183696c;
            }
            objArr[1] = str;
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "compareV2 reportData, case is [%s], filename:[%s]", objArr);
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ConfigFileStorageProxyMMKV", "reportIDKeyData stack", new Object[0]);
            ql3.f.INSTANCE.idkeyStat(1041L, i16, 1L, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ConfigFileStorageProxyMMKV", th6, "reportIDKeyData error", new Object[0]);
        }
    }

    public void i(int i16, long j16, long j17, long j18) {
        k(null, false, j16, j17, j18, null, null, null, i16, false);
    }

    public void j(int i16, String str) {
        k(null, false, 0L, 0L, 0L, str, null, null, i16, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(java.lang.String r13, boolean r14, long r15, long r17, long r19, java.lang.String r21, java.lang.String r22, java.lang.String r23, int r24, boolean r25) {
        /*
            r12 = this;
            java.lang.String r1 = "MicroMsg.ConfigFileStorageProxyMMKV"
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            r2 = r12
            if (r0 == 0) goto L1b
            java.lang.String r0 = r2.f183695b
            boolean r3 = android.text.TextUtils.isEmpty(r0)
            if (r3 != 0) goto L1b
            java.io.File r3 = new java.io.File
            r3.<init>(r0)
            boolean r4 = r3.exists()
            goto L1e
        L1b:
            r3 = 0
            r0 = r13
            r4 = r14
        L1e:
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r6 = "null"
            if (r5 == 0) goto L27
            r0 = r6
        L27:
            r7 = 0
            int r5 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            if (r5 != 0) goto L37
            if (r3 == 0) goto L37
            long r7 = r3.lastModified()
            r9 = 1000(0x3e8, double:4.94E-321)
            long r7 = r7 / r9
            goto L38
        L37:
            r7 = r15
        L38:
            if (r21 != 0) goto L3d
            java.lang.String r3 = ""
            goto L3f
        L3d:
            r3 = r21
        L3f:
            if (r22 != 0) goto L43
            r5 = r6
            goto L45
        L43:
            r5 = r22
        L45:
            if (r23 != 0) goto L48
            goto L4a
        L48:
            r6 = r23
        L4a:
            r9 = 0
            java.lang.String r10 = "%s,%s,%d,%d,%d,%s,%s,%s,%d,%s,%s"
            r11 = 11
            java.lang.Object[] r11 = new java.lang.Object[r11]     // Catch: java.lang.Exception -> L9c
            r11[r9] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch: java.lang.Exception -> L9c
            r4 = 1
            r11[r4] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.Long r0 = java.lang.Long.valueOf(r7)     // Catch: java.lang.Exception -> L9c
            r4 = 2
            r11[r4] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.Long r0 = java.lang.Long.valueOf(r17)     // Catch: java.lang.Exception -> L9c
            r4 = 3
            r11[r4] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.Long r0 = java.lang.Long.valueOf(r19)     // Catch: java.lang.Exception -> L9c
            r4 = 4
            r11[r4] = r0     // Catch: java.lang.Exception -> L9c
            r0 = 5
            r11[r0] = r3     // Catch: java.lang.Exception -> L9c
            r0 = 6
            r11[r0] = r5     // Catch: java.lang.Exception -> L9c
            r0 = 7
            r11[r0] = r6     // Catch: java.lang.Exception -> L9c
            java.lang.Integer r0 = java.lang.Integer.valueOf(r24)     // Catch: java.lang.Exception -> L9c
            r3 = 8
            r11[r3] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r25)     // Catch: java.lang.Exception -> L9c
            r3 = 9
            r11[r3] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = com.tencent.mm.app.z.f51272c     // Catch: java.lang.Exception -> L9c
            r3 = 10
            r11[r3] = r0     // Catch: java.lang.Exception -> L9c
            java.lang.String r0 = java.lang.String.format(r10, r11)     // Catch: java.lang.Exception -> L9c
            java.lang.String r3 = "reportKVData [%s]"
            java.lang.Object[] r0 = new java.lang.Object[]{r0}     // Catch: java.lang.Exception -> L9c
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r0)     // Catch: java.lang.Exception -> L9c
            goto La4
        L9c:
            r0 = move-exception
            java.lang.String r3 = "reportKVData error"
            java.lang.Object[] r4 = new java.lang.Object[r9]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r0, r3, r4)
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.q2.k(java.lang.String, boolean, long, long, long, java.lang.String, java.lang.String, java.lang.String, int, boolean):void");
    }

    public void l(int i16, Object obj) {
        com.tencent.mm.sdk.platformtools.r4 r4Var = this.f183697d;
        if (r4Var == null) {
            return;
        }
        String strValueOf = String.valueOf(i16);
        String simpleName = obj != null ? obj.getClass().getSimpleName() : "null";
        ConfigFileStorageProxyMMKV$MMKVTypeObject configFileStorageProxyMMKV$MMKVTypeObject = new ConfigFileStorageProxyMMKV$MMKVTypeObject(simpleName, obj);
        boolean z16 = r4Var.z(strValueOf, configFileStorageProxyMMKV$MMKVTypeObject);
        Object objC = c(i16, null);
        if (!z16) {
            h(18);
            j(18, strValueOf);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "write data fail", null);
        }
        if (objC == null) {
            Object[] objArr = new Object[4];
            objArr[0] = simpleName;
            objArr[1] = configFileStorageProxyMMKV$MMKVTypeObject.f183221e;
            objArr[2] = strValueOf;
            objArr[3] = obj != null ? obj : "null";
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "innerObject set get data null, type:[%s], obj:[%s], key:[%s], value:[%s]", objArr);
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.ConfigFileStorageProxyMMKV", "innerObject stack", new Object[0]);
            if (obj != null) {
                h(23);
                j(23, null);
            }
            if (((ConfigFileStorageProxyMMKV$MMKVTypeObject) r4Var.q(strValueOf, ConfigFileStorageProxyMMKV$MMKVTypeObject.class)) == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "get mmkv value again, value is null", null);
                h(33);
                j(33, strValueOf);
            }
        }
        if (obj == null || obj.equals(objC)) {
            return;
        }
        h(20);
        j(20, strValueOf);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConfigFileStorageProxyMMKV", "set get data not equal, type:%s", simpleName);
    }

    public void m(Map map) {
        com.tencent.mm.sdk.platformtools.r4 r4Var;
        if (map == null || (r4Var = this.f183697d) == null) {
            return;
        }
        r4Var.clear();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConfigFileStorageProxyMMKV", "storageCoverMMKV storage size:[%d]", Integer.valueOf(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            l(((Integer) entry.getKey()).intValue(), entry.getValue());
        }
    }

    public synchronized void n(Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        map.put(100001, Long.valueOf(jCurrentTimeMillis));
        l(100001, Long.valueOf(jCurrentTimeMillis));
        if (this.f183697d != null && map.size() != this.f183697d.g()) {
            h(24);
            j(24, null);
        }
    }
}
