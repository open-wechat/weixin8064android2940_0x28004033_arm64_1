package cy1;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.ma;

/* loaded from: classes14.dex */
public abstract class a {
    public static String a() {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return "-1";
        }
        String strC = gx1.c.c("mmkv_async_biz_dao" + i16);
        if (strC == null || strC.isEmpty()) {
            return null;
        }
        return strC;
    }

    public static void b(String str) {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return;
        }
        if (str == null) {
            str = "";
        }
        try {
            gx1.c.e("mmkv_async_biz_dao" + i16, str);
        } catch (Exception e16) {
            m2.n("HABBYGE-MALI.AsyncBizDao", e16, "AsyncBizDao._write crash: %s", e16.getMessage());
        }
    }

    public static void c(ma maVar) {
        int i16 = fx1.b.i();
        if (i16 == 0) {
            return;
        }
        try {
            byte[] byteArray = maVar.toByteArray();
            if (byteArray == null) {
                try {
                    byteArray = new byte[0];
                } catch (Exception e16) {
                    m2.n("HABBYGE-MALI.AsyncBizDao", e16, "AsyncBizDao._writeBizId crash: %s", e16.getMessage());
                    return;
                }
            }
            gx1.c.d("mmkv_async_bizid_sid" + i16, byteArray);
        } catch (IOException e17) {
            m2.n("HABBYGE-MALI.AsyncBizDao", e17, "AsyncBizDao, putBizIdOfCloudConfig, crash: %s", e17.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List d() {
        /*
            int r0 = fx1.b.i()
            r1 = 0
            if (r0 != 0) goto L9
        L7:
            r2 = r1
            goto L3b
        L9:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "mmkv_async_bizid_sid"
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            byte[] r0 = gx1.c.a(r0)
            if (r0 == 0) goto L7
            int r2 = r0.length
            if (r2 > 0) goto L21
            goto L7
        L21:
            wq4.ma r2 = new wq4.ma
            r2.<init>()
            r2.parseFrom(r0)     // Catch: java.io.IOException -> L2a
            goto L3b
        L2a:
            r0 = move-exception
            java.lang.String r2 = r0.getMessage()
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "HABBYGE-MALI.AsyncBizDao"
            java.lang.String r4 = "AsyncBizDao, _readBizId, crash: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r4, r2)
            goto L7
        L3b:
            if (r2 != 0) goto L3e
            goto L40
        L3e:
            java.util.LinkedList r1 = r2.f404793d
        L40:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: cy1.a.d():java.util.List");
    }
}
