package tm3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ht4.l0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import xu4.a0;

/* loaded from: classes4.dex */
public final class b extends l0 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f365890e = {l0.getCreateSQLs(a.f365889p, "RtosQuickReplyInfo")};

    /* renamed from: d, reason: collision with root package name */
    public final a0 f365891d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a0 db6) {
        super(db6, a.f365889p, "RtosQuickReplyInfo", null);
        o.g(db6, "db");
        this.f365891d = db6;
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x004e: MOVE (r10 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:23:0x004e */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0036 A[PHI: r1
  0x0036: PHI (r1v3 android.database.Cursor) = (r1v2 android.database.Cursor), (r1v5 android.database.Cursor) binds: [B:19:0x0049, B:12:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.ArrayList G0() throws java.lang.Throwable {
        /*
            r11 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r4 = ""
            r5 = 0
            java.lang.String r8 = "orderIndex ASC"
            r10 = 0
            xu4.a0 r1 = r11.f365891d     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            java.lang.String r2 = "RtosQuickReplyInfo"
            r3 = 0
            r6 = 0
            r7 = 0
            r9 = 2
            android.database.Cursor r1 = r1.k(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L3a java.lang.Exception -> L3c
            if (r1 == 0) goto L34
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L4d
            if (r2 == 0) goto L34
        L20:
            tm3.a r2 = new tm3.a     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L4d
            r2.<init>()     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L4d
            r2.convertFrom(r1)     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L4d
            r0.add(r2)     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L4d
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Exception -> L32 java.lang.Throwable -> L4d
            if (r2 != 0) goto L20
            goto L34
        L32:
            r2 = move-exception
            goto L3e
        L34:
            if (r1 == 0) goto L4c
        L36:
            r1.close()
            goto L4c
        L3a:
            r0 = move-exception
            goto L4f
        L3c:
            r2 = move-exception
            r1 = r10
        L3e:
            java.lang.String r3 = "MicroMsg.Rtos.RtosQuickReplyInfoStorage"
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L4d
            java.lang.String r2 = com.tencent.mm.sdk.platformtools.c4.c(r2)     // Catch: java.lang.Throwable -> L4d
            com.tencent.mm.sdk.platformtools.m2.e(r3, r2, r10)     // Catch: java.lang.Throwable -> L4d
            if (r1 == 0) goto L4c
            goto L36
        L4c:
            return r0
        L4d:
            r0 = move-exception
            r10 = r1
        L4f:
            if (r10 == 0) goto L54
            r10.close()
        L54:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tm3.b.G0():java.util.ArrayList");
    }

    public final boolean O0(ArrayList arrayList) {
        long jB;
        StringBuilder sb6 = new StringBuilder("insertList size = ");
        a0 a0Var = null;
        sb6.append(arrayList != null ? Integer.valueOf(arrayList.size()) : null);
        m2.j("MicroMsg.Rtos.RtosQuickReplyInfoStorage", sb6.toString(), null);
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        a0 a0Var2 = this.f365891d;
        if (a0Var2 instanceof a0) {
            o.d(a0Var2);
            jB = a0Var2.b(Thread.currentThread().getId());
            a0Var = a0Var2;
        } else {
            jB = -1;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (a0Var2.d("RtosQuickReplyInfo", "orderIndex", ((a) it.next()).convertTo()) < 0) {
                if (a0Var != null) {
                    a0Var.h(jB);
                }
                return false;
            }
        }
        if (a0Var == null) {
            return true;
        }
        a0Var.h(jB);
        return true;
    }

    public final boolean R0(a info) {
        o.g(info, "info");
        if (x8.K0(info.field_quickMsg)) {
            m2.j("MicroMsg.Rtos.RtosQuickReplyInfoStorage", "insertOrUpdate fail. msg is empty.", null);
            return false;
        }
        if (get(info, new String[0])) {
            m2.j("MicroMsg.Rtos.RtosQuickReplyInfoStorage", "insertOrUpdate exist update", null);
            return super.replace(info, false);
        }
        boolean zInsertNotify = super.insertNotify(info, false);
        m2.j("MicroMsg.Rtos.RtosQuickReplyInfoStorage", "insertOrUpdate ret=" + zInsertNotify, null);
        return zInsertNotify;
    }

    public final boolean x0() {
        int iDelete = this.f365891d.delete("RtosQuickReplyInfo", "", null);
        m2.j("MicroMsg.Rtos.RtosQuickReplyInfoStorage", "deleteAll result=" + iDelete, null);
        return iDelete >= 0;
    }
}
