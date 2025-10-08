package ix4;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import ph5.n0;

/* loaded from: classes6.dex */
public abstract class e0 {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.Map a(com.tencent.mm.storage.i8 r12) {
        /*
            int r0 = r12.getType()
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            r1 = 49
            r2 = 0
            if (r0 != r1) goto L46
            qn4.c r1 = new qn4.c     // Catch: java.lang.Exception -> L2d
            r1.<init>()     // Catch: java.lang.Exception -> L2d
            java.lang.String r3 = r12.X1()     // Catch: java.lang.Exception -> L2d
            if (r3 != 0) goto L1a
            java.lang.String r3 = ""
        L1a:
            r4 = 1
            r1.fromXml(r3, r4)     // Catch: java.lang.Exception -> L2d
            bn4.b r1 = r1.m()     // Catch: java.lang.Exception -> L2d
            if (r1 == 0) goto L46
            int r3 = r1.f437858d     // Catch: java.lang.Exception -> L2d
            int r3 = r3 + 6
            int r1 = r1.getInteger(r3)     // Catch: java.lang.Exception -> L2d
            goto L47
        L2d:
            r1 = move-exception
            int r3 = r12.getType()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.String r4 = r12.j()
            java.lang.Object[] r3 = new java.lang.Object[]{r3, r4}
            java.lang.String r4 = "MicroMsg.AppMsgLogicFeatureService"
            java.lang.String r5 = "toSimpleMsgInfo type:%s content:%s"
            com.tencent.mm.sdk.platformtools.m2.n(r4, r1, r5, r3)
        L46:
            r1 = r2
        L47:
            long r3 = r12.getMsgId()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            oh5.l r4 = new oh5.l
            java.lang.String r5 = "msgid"
            r4.<init>(r5, r3)
            long r5 = r12.P0()
            java.lang.Long r3 = java.lang.Long.valueOf(r5)
            oh5.l r5 = new oh5.l
            java.lang.String r6 = "svrid"
            r5.<init>(r6, r3)
            java.lang.String r3 = r12.V0()
            java.lang.String r3 = com.tencent.mm.sdk.platformtools.x8.G1(r3)
            oh5.l r6 = new oh5.l
            java.lang.String r7 = "talker"
            r6.<init>(r7, r3)
            boolean r3 = r12.n2()
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            oh5.l r7 = new oh5.l
            java.lang.String r8 = "isAppMsg"
            r7.<init>(r8, r3)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oh5.l r8 = new oh5.l
            java.lang.String r3 = "type"
            r8.<init>(r3, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            oh5.l r9 = new oh5.l
            java.lang.String r1 = "appmsgtype"
            r9.<init>(r1, r0)
            long r0 = r12.getCreateTime()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            oh5.l r10 = new oh5.l
            java.lang.String r1 = "createtime"
            r10.<init>(r1, r0)
            java.lang.String r12 = r12.j()
            java.lang.String r12 = com.tencent.mm.sdk.platformtools.x8.G1(r12)
            java.lang.String r0 = "secPrint(...)"
            kotlin.jvm.internal.o.f(r12, r0)
            java.lang.String r0 = ","
            java.lang.String r1 = ";"
            java.lang.String r12 = wk5.i0.r(r12, r0, r1, r2)
            oh5.l r11 = new oh5.l
            java.lang.String r0 = "content"
            r11.<init>(r0, r12)
            oh5.l[] r12 = new oh5.l[]{r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.Map r12 = ph5.c1.k(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ix4.e0.a(com.tencent.mm.storage.i8):java.util.Map");
    }

    public static final Map b(Map map) {
        List listD0 = n0.D0(map.entrySet(), new d0());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = listD0.size() - 1;
        int i16 = 0;
        while (i16 < size) {
            Map.Entry entry = (Map.Entry) listD0.get(i16);
            i16++;
            linkedHashMap.put(entry.getKey(), Long.valueOf(((Number) ((Map.Entry) listD0.get(i16)).getValue()).longValue() - ((Number) entry.getValue()).longValue()));
        }
        return linkedHashMap;
    }
}
