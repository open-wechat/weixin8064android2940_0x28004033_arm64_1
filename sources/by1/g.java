package by1;

import android.text.TextUtils;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import gw1.l;
import iw1.f0;
import rg0.j1;
import ux1.o;
import wq4.tm3;

@cv4.b(dependencies = {l.class})
/* loaded from: classes4.dex */
public final class g extends w implements f0 {
    public static g aa() {
        return (g) n0.c(g.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Map da() {
        /*
            r5 = this;
            jy1.q r0 = jy1.q.a()
            java.lang.String r1 = r0.f284677d
            jy1.j r0 = r0.b(r1)
            r1 = 0
            if (r0 != 0) goto Le
            goto L6c
        Le:
            px1.f r2 = r0.f284639d
            if (r2 == 0) goto L15
            java.util.Map r2 = r2.f331649f
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L1f
            boolean r3 = r2.isEmpty()
            if (r3 != 0) goto L1f
            goto L6b
        L1f:
            px1.f r0 = r0.f284639d
            if (r0 == 0) goto L26
            java.util.Map r0 = r0.f331648e
            goto L27
        L26:
            r0 = r1
        L27:
            if (r0 == 0) goto L6c
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L30
            goto L6c
        L30:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L3d:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L64
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 != 0) goto L4c
            goto L3d
        L4c:
            java.lang.Object r4 = r3.getValue()
            px1.h r4 = (px1.h) r4
            java.lang.Object r3 = r3.getKey()
            java.lang.String r3 = (java.lang.String) r3
            wq4.xv5 r4 = r4.f331673a
            boolean r4 = r4.f414686z
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r2.put(r3, r4)
            goto L3d
        L64:
            boolean r0 = r2.isEmpty()
            if (r0 == 0) goto L6b
            goto L6c
        L6b:
            r1 = r2
        L6c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: by1.g.da():java.util.Map");
    }

    public String fa() {
        return o.f376770m + "_" + o.f376771n;
    }

    public int ga() {
        try {
            if (j1.a()) {
                return ((Integer) j1.u().d().m(y2.USERINFO_FINDER_REPORT_SDK_SPECIAL_SOURCE_INT_SYNC, 1)).intValue();
            }
            return 1;
        } catch (Exception unused) {
            return 1;
        }
    }

    public void ma(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        m2.j("MicroMsg.HellBizService", "HABBYGE-MALI, %d putBizData key[%s] data[%s]", Integer.valueOf(hashCode()), str, str2);
        tm3 tm3Var = new tm3();
        tm3Var.f410867f = str;
        tm3Var.f410865d = str2;
        hx1.e.a().e(500, tm3Var);
    }

    public String sa() {
        return ay1.c.g().d();
    }

    public String ya() {
        String strC = j.c();
        m2.j("MicroMsg.HellBizService", "HABBYGE-MALI, HellBizService, requestSessionPageId: %s", strC);
        return strC;
    }
}
