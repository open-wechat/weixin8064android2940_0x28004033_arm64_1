package cu0;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.t0;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes7.dex */
public class m extends ht4.l0 {

    /* renamed from: f */
    public static final String[] f206061f = {ht4.l0.getCreateSQLs(h.S, "BizChatInfo")};

    /* renamed from: g */
    public static final AtomicLong f206062g = new AtomicLong(-1);

    /* renamed from: d */
    public final ht4.i0 f206063d;

    /* renamed from: e */
    public final t0 f206064e;

    /* JADX WARN: Can't wrap try/catch for region: R(13:101|55|56|(2:93|57)|(3:89|58|(2:60|61))|(2:97|68)|69|95|70|74|(1:76)|77|78) */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0064, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0065, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizChatInfoStorage", "get max biz chat local id", r11);
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007e A[Catch: all -> 0x00aa, TryCatch #6 {, blocks: (B:55:0x0029, B:74:0x0070, B:76:0x007e, B:77:0x0084, B:78:0x00a1, B:73:0x0065, B:83:0x00a9, B:66:0x0045, B:70:0x0057), top: B:101:0x0029, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0052 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public m(ht4.i0 r11) {
        /*
            r10 = this;
            ht4.e0 r0 = cu0.h.S
            java.lang.String r1 = "BizChatInfo"
            r2 = 0
            r10.<init>(r11, r0, r1, r2)
            cu0.i r0 = new cu0.i
            r0.<init>(r10)
            r10.f206064e = r0
            r10.f206063d = r11
            java.lang.String r0 = "BizChatInfo"
            java.lang.String r1 = "CREATE INDEX IF NOT EXISTS bizChatLocalIdIndex ON BizChatInfo ( bizChatLocalId )"
            r11.i(r0, r1)
            java.lang.String r0 = "BizChatInfo"
            java.lang.String r1 = "CREATE INDEX IF NOT EXISTS bizChatIdIndex ON BizChatInfo ( bizChatServId )"
            r11.i(r0, r1)
            java.lang.String r0 = "BizChatInfo"
            java.lang.String r1 = "CREATE INDEX IF NOT EXISTS brandUserNameIndex ON BizChatInfo ( brandUserName )"
            r11.i(r0, r1)
            java.util.concurrent.atomic.AtomicLong r0 = cu0.m.f206062g
            monitor-enter(r0)
            long r3 = r0.get()     // Catch: java.lang.Throwable -> Laa
            r1 = 2
            r5 = 0
            java.lang.String r6 = "select max(bizChatLocalId) from BizChatInfo"
            android.database.Cursor r11 = r11.a(r6, r2, r1)     // Catch: java.lang.Throwable -> L43
            boolean r6 = r11.moveToFirst()     // Catch: java.lang.Throwable -> L41
            if (r6 == 0) goto L50
            int r3 = r11.getInt(r5)     // Catch: java.lang.Throwable -> L41
            long r3 = (long) r3
            goto L50
        L41:
            r6 = move-exception
            goto L45
        L43:
            r6 = move-exception
            r11 = r2
        L45:
            java.lang.String r7 = "MicroMsg.BizChatInfoStorage"
            java.lang.String r8 = "query local biz chat id"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch: java.lang.Throwable -> La3
            com.tencent.mm.sdk.platformtools.m2.e(r7, r8, r6)     // Catch: java.lang.Throwable -> La3
        L50:
            if (r11 == 0) goto L55
            r11.close()     // Catch: java.lang.Throwable -> L55
        L55:
            r6 = -1
            java.lang.String r11 = "BizChatInfo"
            com.tencent.mm.sdk.platformtools.r4 r11 = com.tencent.mm.sdk.platformtools.r4.I(r11, r1, r2)     // Catch: java.lang.Throwable -> L64
            java.lang.String r2 = "max_biz_chat_local_id"
            long r6 = r11.getLong(r2, r6)     // Catch: java.lang.Throwable -> L64
            goto L70
        L64:
            r11 = move-exception
            java.lang.String r2 = "get max biz chat local id"
            java.lang.Object[] r11 = new java.lang.Object[]{r11}     // Catch: java.lang.Throwable -> Laa
            java.lang.String r8 = "MicroMsg.BizChatInfoStorage"
            com.tencent.mm.sdk.platformtools.m2.e(r8, r2, r11)     // Catch: java.lang.Throwable -> Laa
        L70:
            long r6 = java.lang.Math.max(r3, r6)     // Catch: java.lang.Throwable -> Laa
            java.util.concurrent.atomic.AtomicLong r11 = cu0.m.f206062g     // Catch: java.lang.Throwable -> Laa
            long r8 = r11.get()     // Catch: java.lang.Throwable -> Laa
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 <= 0) goto L84
            r11.set(r6)     // Catch: java.lang.Throwable -> Laa
            r10.S0(r6)     // Catch: java.lang.Throwable -> Laa
        L84:
            java.lang.String r11 = "MicroMsg.BizChatInfoStorage"
            java.lang.String r2 = "loading new BizChat id=%d, last max=%d, db=%s"
            r8 = 3
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> Laa
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch: java.lang.Throwable -> Laa
            r8[r5] = r3     // Catch: java.lang.Throwable -> Laa
            java.lang.Long r3 = java.lang.Long.valueOf(r6)     // Catch: java.lang.Throwable -> Laa
            r4 = 1
            r8[r4] = r3     // Catch: java.lang.Throwable -> Laa
            java.lang.String r3 = r10.toString()     // Catch: java.lang.Throwable -> Laa
            r8[r1] = r3     // Catch: java.lang.Throwable -> Laa
            com.tencent.mm.sdk.platformtools.m2.j(r11, r2, r8)     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Laa
            return
        La3:
            r1 = move-exception
            if (r11 == 0) goto La9
            r11.close()     // Catch: java.lang.Throwable -> La9
        La9:
            throw r1     // Catch: java.lang.Throwable -> Laa
        Laa:
            r11 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Laa
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: cu0.m.<init>(ht4.i0):void");
    }

    public h G0(long j16) {
        h hVar = new h();
        hVar.field_bizChatLocalId = j16;
        super.get(hVar, new String[0]);
        return hVar;
    }

    public h O0(String str) {
        Cursor cursorRawQuery = rawQuery("select *  from BizChatInfo where bizChatServId = '" + str + "'  limit 1", new String[0]);
        h hVar = null;
        if (cursorRawQuery != null) {
            if (cursorRawQuery.moveToFirst()) {
                hVar = new h();
                hVar.convertFrom(cursorRawQuery);
            }
            cursorRawQuery.close();
        }
        return hVar;
    }

    public boolean R0(h hVar) {
        long jIncrementAndGet;
        if (hVar == null) {
            m2.s("MicroMsg.BizChatInfoStorage", "insert wrong argument", null);
            return false;
        }
        if (x8.K0(hVar.field_bizChatServId)) {
            m2.e("MicroMsg.BizChatInfoStorage", "insert bizchat servid null", null);
            return false;
        }
        h hVarO0 = O0(hVar.field_bizChatServId);
        if (hVarO0 != null) {
            hVar.field_bizChatLocalId = hVarO0.field_bizChatLocalId;
            m2.e("MicroMsg.BizChatInfoStorage", "insert bizchat servid exist", null);
            return true;
        }
        AtomicLong atomicLong = f206062g;
        synchronized (atomicLong) {
            jIncrementAndGet = atomicLong.incrementAndGet();
            S0(jIncrementAndGet);
            m2.j("MicroMsg.BizChatInfoStorage", "incBizChatLocalId %d, db=%s", Long.valueOf(jIncrementAndGet), toString());
        }
        hVar.field_bizChatLocalId = jIncrementAndGet;
        boolean zInsert = super.insert(hVar);
        if (zInsert) {
            k kVar = new k();
            kVar.f206053b = hVar.field_bizChatLocalId;
            kVar.f206052a = j.INSTERT;
            kVar.f206054c = hVar;
            this.f206064e.d(kVar);
            this.f206064e.c();
        }
        return zInsert;
    }

    public final void S0(long j16) {
        try {
            r4 r4VarI = r4.I("BizChatInfo", 2, null);
            if (j16 > r4VarI.getLong("max_biz_chat_local_id", -1L)) {
                r4VarI.putLong("max_biz_chat_local_id", j16);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.BizChatInfoStorage", "set max biz chat local id", th6);
        }
    }

    public boolean d1(h hVar) {
        if (hVar == null) {
            m2.s("MicroMsg.BizChatInfoStorage", "update wrong argument", null);
            return false;
        }
        long j16 = hVar.field_bizChatLocalId;
        if (j16 < 0) {
            m2.e("MicroMsg.BizChatInfoStorage", "update bizchat localid neg", null);
            return false;
        }
        h hVarG0 = G0(j16);
        if (!x8.K0(hVarG0.field_bizChatServId) && !hVarG0.field_bizChatServId.equals(hVar.field_bizChatServId)) {
            m2.e("MicroMsg.BizChatInfoStorage", "update bizchat servid nequal", null);
            return false;
        }
        if (x8.K0(hVar.field_chatName)) {
            m2.j("MicroMsg.BizChatInfoStorage", "dealWithChatNamePY null", null);
        } else {
            hVar.field_chatNamePY = yy0.k.a(hVar.field_chatName);
        }
        boolean zReplace = super.replace(hVar);
        if (zReplace) {
            r.r(hVar);
            k kVar = new k();
            kVar.f206053b = hVar.field_bizChatLocalId;
            kVar.f206052a = j.UPDATE;
            kVar.f206054c = hVar;
            t0 t0Var = this.f206064e;
            t0Var.d(kVar);
            t0Var.c();
        }
        return zReplace;
    }

    public boolean x0(long j16) {
        h hVarG0 = G0(j16);
        boolean zDelete = super.delete(hVarG0, "bizChatLocalId");
        if (zDelete) {
            k kVar = new k();
            kVar.f206053b = hVarG0.field_bizChatLocalId;
            kVar.f206052a = j.DELETE;
            kVar.f206054c = hVarG0;
            t0 t0Var = this.f206064e;
            t0Var.d(kVar);
            t0Var.c();
        }
        return zDelete;
    }
}
