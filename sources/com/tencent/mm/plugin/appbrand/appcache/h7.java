package com.tencent.mm.plugin.appbrand.appcache;

import android.util.Log;
import com.tencent.mm.autogen.mmdata.rpt.WeappCommonLibMigrateStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class h7 {

    /* renamed from: a */
    public static final h7 f71173a;

    /* renamed from: b */
    public static final Object f71174b;

    /* renamed from: c */
    public static final boolean f71175c;

    /* renamed from: d */
    public static final boolean f71176d;

    /* renamed from: e */
    public static final oh5.g f71177e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0132  */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r6v0, types: [com.tencent.mm.sdk.platformtools.r4] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    static {
        /*
            Method dump skipped, instructions count: 450
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.h7.<clinit>():void");
    }

    public final void a() {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            return;
        }
        throw new RuntimeException("the call must be in the main process.stack: " + Log.getStackTraceString(new Throwable()));
    }

    public final int b(boolean z16) {
        a();
        synchronized (f71174b) {
            h7 h7Var = f71173a;
            com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
            if (r4VarG == null) {
                return 0;
            }
            List listM = h7Var.m(r4VarG);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM) {
                if (((WxaCommonLibRecord) obj).f71018e != f71173a.k(z16)) {
                    arrayList.add(obj);
                }
            }
            int size = listM.size() - arrayList.size();
            if (size > 0) {
                f71173a.r(r4VarG, arrayList);
            }
            return size;
        }
    }

    public final int c(int i16, int i17) {
        a();
        synchronized (f71174b) {
            h7 h7Var = f71173a;
            com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
            if (r4VarG == null) {
                return 0;
            }
            List listM = h7Var.m(r4VarG);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM) {
                WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) obj;
                if ((wxaCommonLibRecord.f71018e == i16 && wxaCommonLibRecord.f71017d == i17) ? false : true) {
                    arrayList.add(obj);
                }
            }
            int size = listM.size() - arrayList.size();
            if (size > 0) {
                f71173a.r(r4VarG, arrayList);
            }
            return size;
        }
    }

    public final WxaCommonLibRecord d(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarG = g();
        if (r4VarG == null) {
            return null;
        }
        return (WxaCommonLibRecord) r4VarG.q(z16 ? "release_valid_latest_index" : "debug_valid_latest_index", WxaCommonLibRecord.class);
    }

    public final WxaCommonLibRecord e(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarG = g();
        Object next = null;
        if (r4VarG == null) {
            return null;
        }
        Iterator it = n(r4VarG, z16).iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int i16 = ((WxaCommonLibRecord) next).f71017d;
                do {
                    Object next2 = it.next();
                    int i17 = ((WxaCommonLibRecord) next2).f71017d;
                    if (i16 < i17) {
                        next = next2;
                        i16 = i17;
                    }
                } while (it.hasNext());
            }
        }
        return (WxaCommonLibRecord) next;
    }

    public final int f(boolean z16) {
        Integer num;
        com.tencent.mm.sdk.platformtools.r4 r4VarG = g();
        if (r4VarG == null) {
            return 0;
        }
        Iterator it = n(r4VarG, z16).iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((WxaCommonLibRecord) it.next()).f71017d);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((WxaCommonLibRecord) it.next()).f71017d);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        Integer num2 = num;
        if (num2 != null) {
            return num2.intValue();
        }
        return 0;
    }

    public final com.tencent.mm.sdk.platformtools.r4 g() {
        com.tencent.mm.plugin.appbrand.app.k0 k0Var = com.tencent.mm.plugin.appbrand.app.k0.f70805a;
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("AppBrandCommonLib");
        if (r4VarH == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Repository", "fail: mmkv not available.stack: " + Log.getStackTraceString(new Throwable()), null);
        }
        return r4VarH;
    }

    public final WxaCommonLibRecord h(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.r4 r4VarG = g();
        Object obj = null;
        if (r4VarG == null) {
            return null;
        }
        Iterator it = m(r4VarG).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) next;
            if (wxaCommonLibRecord.f71018e == i16 && wxaCommonLibRecord.f71017d == i17) {
                obj = next;
                break;
            }
        }
        return (WxaCommonLibRecord) obj;
    }

    public final WxaCommonLibRecord i(String filePath) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        com.tencent.mm.sdk.platformtools.r4 r4VarG = g();
        Object obj = null;
        if (r4VarG == null) {
            return null;
        }
        Iterator it = m(r4VarG).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(((WxaCommonLibRecord) next).f71019f, filePath)) {
                obj = next;
                break;
            }
        }
        return (WxaCommonLibRecord) obj;
    }

    public final int j() {
        return rg0.j1.a() ? rg0.j1.b().h() : ((Number) f71177e.getValue()).intValue();
    }

    public final int k(boolean z16) {
        return z16 ? 0 : 999;
    }

    public final boolean l(WxaCommonLibRecord info) {
        Object next;
        kotlin.jvm.internal.o.g(info, "info");
        a();
        synchronized (f71174b) {
            h7 h7Var = f71173a;
            com.tencent.mm.sdk.platformtools.r4 r4VarG = h7Var.g();
            if (r4VarG == null) {
                return false;
            }
            List listM = h7Var.m(r4VarG);
            Iterator it = listM.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                WxaCommonLibRecord wxaCommonLibRecord = (WxaCommonLibRecord) next;
                if (wxaCommonLibRecord.f71018e == info.f71018e && wxaCommonLibRecord.f71017d == info.f71017d) {
                    break;
                }
            }
            if (!(next != null)) {
                f71173a.r(r4VarG, ph5.n0.s0(listM, info));
                return true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommonLib.Repository", "fail: [insert]existSameItem. version: " + info.f71017d + ", versionType: " + info.f71018e, null);
            return false;
        }
    }

    public final List m(com.tencent.mm.sdk.platformtools.r4 r4Var) {
        WxaCommonLibRecordList wxaCommonLibRecordList = (WxaCommonLibRecordList) r4Var.q("all_list", WxaCommonLibRecordList.class);
        List list = wxaCommonLibRecordList != null ? wxaCommonLibRecordList.f71027d : null;
        return list == null ? ph5.p0.f327427d : list;
    }

    public final List n(com.tencent.mm.sdk.platformtools.r4 r4Var, boolean z16) {
        int iK = k(z16);
        List listM = m(r4Var);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM) {
            if (((WxaCommonLibRecord) obj).f71018e == iK) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final int[] o(boolean z16) {
        com.tencent.mm.sdk.platformtools.r4 r4VarG = g();
        if (r4VarG == null) {
            return null;
        }
        List listN = n(r4VarG, z16);
        ArrayList arrayList = new ArrayList(ph5.d0.q(listN, 10));
        Iterator it = listN.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((WxaCommonLibRecord) it.next()).f71017d));
        }
        return ph5.n0.P0(ph5.n0.C0(arrayList));
    }

    public final void p() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        q(1, "disableCommLibCheck fail.stack: " + Log.getStackTraceString(new Throwable()));
    }

    public final void q(int i16, String str) {
        WeappCommonLibMigrateStruct weappCommonLibMigrateStruct = new WeappCommonLibMigrateStruct();
        weappCommonLibMigrateStruct.f60027f = i16;
        weappCommonLibMigrateStruct.f60026e = weappCommonLibMigrateStruct.b("ErrorMsg", str, true);
        weappCommonLibMigrateStruct.k();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaCommonLib.Repository", str, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(com.tencent.mm.sdk.platformtools.r4 r11, java.util.List r12) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.h7.r(com.tencent.mm.sdk.platformtools.r4, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:291:0x024e A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:223:0x0076, B:225:0x008d, B:228:0x0093, B:259:0x019a, B:260:0x019e, B:262:0x01a4, B:265:0x01b5, B:268:0x01cd, B:271:0x01d6, B:272:0x01fc, B:273:0x0202, B:275:0x0208, B:277:0x0210, B:281:0x0221, B:291:0x024e, B:292:0x0258, B:284:0x022b, B:285:0x0237, B:287:0x023d, B:294:0x0263, B:295:0x0267, B:297:0x026a, B:302:0x02a7, B:304:0x02ca, B:309:0x0307, B:311:0x030f, B:317:0x0356, B:319:0x035e, B:324:0x0369, B:329:0x03a4, B:331:0x03ac, B:336:0x03e7, B:338:0x03f8, B:343:0x0433, B:312:0x032d, B:313:0x033c, B:315:0x0342, B:316:0x0353, B:254:0x0158, B:231:0x009a, B:233:0x00e0, B:235:0x00e6, B:237:0x00ec, B:240:0x00f4, B:242:0x00fe, B:244:0x0108, B:246:0x0112, B:248:0x011c), top: B:354:0x0076, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0258 A[Catch: all -> 0x0090, TryCatch #0 {all -> 0x0090, blocks: (B:223:0x0076, B:225:0x008d, B:228:0x0093, B:259:0x019a, B:260:0x019e, B:262:0x01a4, B:265:0x01b5, B:268:0x01cd, B:271:0x01d6, B:272:0x01fc, B:273:0x0202, B:275:0x0208, B:277:0x0210, B:281:0x0221, B:291:0x024e, B:292:0x0258, B:284:0x022b, B:285:0x0237, B:287:0x023d, B:294:0x0263, B:295:0x0267, B:297:0x026a, B:302:0x02a7, B:304:0x02ca, B:309:0x0307, B:311:0x030f, B:317:0x0356, B:319:0x035e, B:324:0x0369, B:329:0x03a4, B:331:0x03ac, B:336:0x03e7, B:338:0x03f8, B:343:0x0433, B:312:0x032d, B:313:0x033c, B:315:0x0342, B:316:0x0353, B:254:0x0158, B:231:0x009a, B:233:0x00e0, B:235:0x00e6, B:237:0x00ec, B:240:0x00f4, B:242:0x00fe, B:244:0x0108, B:246:0x0112, B:248:0x011c), top: B:354:0x0076, outer: #1, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void s() {
        /*
            Method dump skipped, instructions count: 1201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.h7.s():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x00c7 A[Catch: all -> 0x011d, TryCatch #0 {, blocks: (B:105:0x0011, B:110:0x001c, B:111:0x0024, B:113:0x002a, B:115:0x0035, B:122:0x0040, B:127:0x0048, B:129:0x004e, B:131:0x0055, B:133:0x005c, B:137:0x0067, B:139:0x006e, B:141:0x0075, B:143:0x007e, B:145:0x0084, B:148:0x008e, B:150:0x0094, B:152:0x009a, B:155:0x00a9, B:157:0x00af, B:159:0x00b5, B:163:0x00c1, B:165:0x00c7, B:167:0x00cd, B:171:0x00d9, B:172:0x00f1, B:174:0x00f7, B:176:0x0102, B:180:0x0109, B:182:0x010d, B:183:0x0111, B:169:0x00d5, B:161:0x00bd, B:154:0x00a4, B:147:0x008c, B:140:0x0073, B:136:0x0065, B:130:0x0053), top: B:190:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x00d5 A[Catch: all -> 0x011d, TryCatch #0 {, blocks: (B:105:0x0011, B:110:0x001c, B:111:0x0024, B:113:0x002a, B:115:0x0035, B:122:0x0040, B:127:0x0048, B:129:0x004e, B:131:0x0055, B:133:0x005c, B:137:0x0067, B:139:0x006e, B:141:0x0075, B:143:0x007e, B:145:0x0084, B:148:0x008e, B:150:0x0094, B:152:0x009a, B:155:0x00a9, B:157:0x00af, B:159:0x00b5, B:163:0x00c1, B:165:0x00c7, B:167:0x00cd, B:171:0x00d9, B:172:0x00f1, B:174:0x00f7, B:176:0x0102, B:180:0x0109, B:182:0x010d, B:183:0x0111, B:169:0x00d5, B:161:0x00bd, B:154:0x00a4, B:147:0x008c, B:140:0x0073, B:136:0x0065, B:130:0x0053), top: B:190:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00f7 A[Catch: all -> 0x011d, TryCatch #0 {, blocks: (B:105:0x0011, B:110:0x001c, B:111:0x0024, B:113:0x002a, B:115:0x0035, B:122:0x0040, B:127:0x0048, B:129:0x004e, B:131:0x0055, B:133:0x005c, B:137:0x0067, B:139:0x006e, B:141:0x0075, B:143:0x007e, B:145:0x0084, B:148:0x008e, B:150:0x0094, B:152:0x009a, B:155:0x00a9, B:157:0x00af, B:159:0x00b5, B:163:0x00c1, B:165:0x00c7, B:167:0x00cd, B:171:0x00d9, B:172:0x00f1, B:174:0x00f7, B:176:0x0102, B:180:0x0109, B:182:0x010d, B:183:0x0111, B:169:0x00d5, B:161:0x00bd, B:154:0x00a4, B:147:0x008c, B:140:0x0073, B:136:0x0065, B:130:0x0053), top: B:190:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean t(int r28, int r29, com.tencent.mm.plugin.appbrand.appcache.v7 r30) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.appcache.h7.t(int, int, com.tencent.mm.plugin.appbrand.appcache.v7):boolean");
    }
}
