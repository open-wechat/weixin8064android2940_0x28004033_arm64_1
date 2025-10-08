package com.tencent.mm.plugin.performance.watchdogs;

import android.text.TextUtils;
import com.tencent.matrix.fd.FDDumpBridge;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public class j implements Runnable {

    /* renamed from: p, reason: collision with root package name */
    public static final j f144258p = new j();

    /* renamed from: q, reason: collision with root package name */
    public static final Set f144259q;

    /* renamed from: d, reason: collision with root package name */
    public boolean f144260d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f144261e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f144262f;

    /* renamed from: g, reason: collision with root package name */
    public int f144263g;

    /* renamed from: h, reason: collision with root package name */
    public int f144264h;

    /* renamed from: o, reason: collision with root package name */
    public boolean f144268o;

    /* renamed from: n, reason: collision with root package name */
    public int f144267n = 1024;

    /* renamed from: i, reason: collision with root package name */
    public final Map f144265i = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Map f144266m = new HashMap();

    static {
        HashSet hashSet = new HashSet();
        f144259q = hashSet;
        hashSet.add("anon_inode:sync_file");
    }

    public static j b() {
        return f144258p;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0097 A[PHI: r14
  0x0097: PHI (r14v14 java.lang.String) = (r14v4 java.lang.String), (r14v1 java.lang.String) binds: [B:31:0x00a7, B:23:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a() {
        /*
            Method dump skipped, instructions count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.watchdogs.j.a():int");
    }

    public long c() {
        return FDDumpBridge.getInodesFreeCount();
    }

    public long d() {
        return FDDumpBridge.getInodesTotalCount();
    }

    public final boolean e(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator it = ((HashSet) f144259q).iterator();
        while (it.hasNext()) {
            if (str.matches((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    public final String f() {
        ArrayList arrayList = new ArrayList(((HashMap) this.f144266m).entrySet());
        Collections.sort(arrayList, new k(this));
        StringBuilder sb6 = new StringBuilder();
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m2.e("MicroMsg.FDWatchDog", ">>>>>>>>>>>> FD SOS: type = %s, count = %s", entry.getKey(), entry.getValue());
            Map map = (Map) ((HashMap) this.f144265i).get(entry.getKey());
            if (map != null) {
                ArrayList arrayList2 = new ArrayList(map.entrySet());
                Collections.sort(arrayList2, new l(this));
                Iterator it5 = arrayList2.iterator();
                while (it5.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it5.next();
                    m2.e("MicroMsg.FDWatchDog", "-> [%s] %s", entry2.getValue(), entry2.getKey());
                    int i17 = i16 + 1;
                    if (i16 < 40) {
                        sb6.append("[");
                        sb6.append(entry2.getValue());
                        sb6.append("]");
                        sb6.append((String) entry2.getKey());
                        sb6.append(";");
                    }
                    i16 = i17;
                }
            }
        }
        String string = sb6.toString();
        m2.e("MicroMsg.FDWatchDog", "top path is %s", string);
        return string;
    }

    public final int g(m mVar) {
        Integer num = (Integer) ((HashMap) this.f144266m).get(mVar.name());
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = a3.q() ? 100 : a3.v() ? 120 : a3.m() ? 140 : a3.s() ? 150 : 0;
        int iA = a();
        if (iA <= 256 && iA - this.f144264h > 32) {
            ql3.f.INSTANCE.idkeyStat(1031L, i16 - 2, 1L, false);
            this.f144264h = Math.max(iA, this.f144264h);
        } else if (256 < iA && iA <= 512 && !this.f144260d) {
            ql3.f.INSTANCE.idkeyStat(1031L, i16 - 1, 1L, false);
            this.f144260d = true;
        } else if (512 < iA && iA <= 768 && !this.f144261e) {
            ql3.f.INSTANCE.idkeyStat(1031L, i16, 1L, false);
            this.f144261e = true;
        } else if (768 < iA && iA <= 896 && !this.f144262f) {
            ql3.f.INSTANCE.idkeyStat(1031L, i16 + 1, 1L, false);
            this.f144262f = true;
        } else if (iA > 896) {
            ql3.f.INSTANCE.idkeyStat(1031L, i16 + 2, 1L, false);
            m2.e("MicroMsg.FDWatchDog", ">>>>>>>>>>>> FD SOS: total count = %d", Integer.valueOf(iA));
        }
        if (iA > this.f144267n * 0.9d && !this.f144268o) {
            m2.e("MicroMsg.FDWatchDog", ">>>>>>>>>>>> FD SOS: total count = %d", Integer.valueOf(iA));
            this.f144268o = true;
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(1031L, i16 + 4, 1L, false);
            fVar.c(17899, Integer.valueOf(iA), Long.valueOf(System.currentTimeMillis()), com.tencent.mm.app.z.f51272c, Integer.valueOf(g(m.FD_TYPE_ANNON_INODE_EVENT)), Integer.valueOf(g(m.FD_TYPE_ANNON_INODE_DMABUF)), Integer.valueOf(g(m.FD_TYPE_SOCKET)), Integer.valueOf(g(m.FD_TYPE_PATH_DATA_MM_FILES_MMKV)), Integer.valueOf(g(m.FD_TYPE_PATH_DATA_MM_FILES_KVCOMM)), Integer.valueOf(g(m.FD_TYPE_PATH_DATA_MM_FILES_XLOG)), Integer.valueOf(g(m.FD_TYPE_PATH_DATA_MM_FILES_OTHERS)), Integer.valueOf(g(m.FD_TYPE_PATH_DATA_MM_MICRO_MSG)), Integer.valueOf(g(m.FD_TYPE_PATH_DATA_MM_OTHERS)), Integer.valueOf(g(m.FD_TYPE_PATH_EXT_AC_VOICE)), Integer.valueOf(g(m.FD_TYPE_PATH_EXT_AC_VIDEO)), Integer.valueOf(g(m.FD_TYPE_PATH_EXT_AC_ATTACHMENT)), Integer.valueOf(g(m.FD_TYPE_PATH_EXT_AC_IMAGE)), Integer.valueOf(g(m.FD_TYPE_PATH_EXT_AC_OTHERS)), Integer.valueOf(g(m.FD_TYPE_PATH_EXT_OTHERS)), Integer.valueOf(g(m.FD_TYPE_PATH_SYSTEM_FRAMEWORK)), Integer.valueOf(g(m.FD_TYPE_PATH_DEV_ASHMEM)), Integer.valueOf(g(m.FD_TYPE_PATH_DEV_OTHERS)), Integer.valueOf(g(m.FD_TYPE_OTHERS)), f(), Integer.valueOf(this.f144263g), Integer.valueOf(g(m.FD_TYPE_ANNON_INODE_GRALLOC)), Integer.valueOf(g(m.FD_TYPE_PIPE)), Integer.valueOf(g(m.FD_TYPE_ANNON_INODE_MALITL)), 1, Integer.valueOf(this.f144267n), Integer.valueOf(g(m.FD_TYPE_RAW_PATH)));
        }
        ((rd5.t0) rd5.t0.f344539d).j(this, 1800000L);
    }
}
