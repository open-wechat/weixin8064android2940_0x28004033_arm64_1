package com.tencent.mm.plugin.ipcall.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes13.dex */
public class m {

    /* renamed from: b */
    public static final Map f134011b;

    /* renamed from: a */
    public int f134012a = -1;

    static {
        HashMap map = new HashMap();
        f134011b = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(3);
        arrayList.add(2);
        arrayList.add(8);
        arrayList.add(12);
        map.put(1, arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(12);
        arrayList2.add(8);
        map.put(2, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(4);
        arrayList3.add(5);
        arrayList3.add(8);
        arrayList3.add(12);
        map.put(3, arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(5);
        arrayList4.add(8);
        arrayList4.add(12);
        map.put(4, arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(9);
        arrayList5.add(10);
        arrayList5.add(11);
        map.put(5, arrayList5);
    }

    public static String e(int i16) {
        switch (i16) {
            case -1:
                return "RESET_STATE";
            case 0:
            case 6:
            case 7:
            default:
                return i16 + "";
            case 1:
                return "START_INVITE";
            case 2:
                return "INVITE_FAILED";
            case 3:
                return "INVITE_SUCCESS";
            case 4:
                return "RING_ING";
            case 5:
                return "USER_ACCEPT";
            case 8:
                return "USER_CANCEL";
            case 9:
                return "USER_SELF_SHUTDOWN";
            case 10:
                return "OTHER_SIDE_USER_SHUTDOWN";
            case 11:
                return "USER_SELF_SHUTDOWN_BY_ERR";
            case 12:
                return "CANCEL_BY_ERR";
        }
    }

    public String a() {
        return e(this.f134012a);
    }

    public boolean b() {
        int i16 = this.f134012a;
        return i16 == 4 || i16 == 5;
    }

    public boolean c() {
        return this.f134012a == 5;
    }

    public boolean d() {
        int i16 = this.f134012a;
        return i16 == 1 || i16 == 3 || i16 == 4 || i16 == 5;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0007  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean f(int r5) {
        /*
            r4 = this;
            int r0 = r4.f134012a
            r1 = -1
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L9
        L7:
            r0 = r3
            goto L2f
        L9:
            java.util.Map r1 = com.tencent.mm.plugin.ipcall.model.m.f134011b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.util.HashMap r1 = (java.util.HashMap) r1
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L2e
            int r0 = r4.f134012a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r0 = r1.get(r0)
            java.util.List r0 = (java.util.List) r0
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L2e
            goto L7
        L2e:
            r0 = r2
        L2f:
            java.lang.String r1 = "MicroMsg.IPCallStateIndicator"
            if (r0 == 0) goto L4a
            int r0 = r4.f134012a
            java.lang.String r0 = e(r0)
            java.lang.String r2 = e(r5)
            java.lang.Object[] r0 = new java.lang.Object[]{r0, r2}
            java.lang.String r2 = "updateState, origin: %s, new: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            r4.f134012a = r5
            return r3
        L4a:
            com.tencent.mm.plugin.ipcall.model.m r0 = com.tencent.mm.plugin.ipcall.model.r.Ia()
            java.lang.String r0 = r0.a()
            java.lang.String r5 = e(r5)
            java.lang.Object[] r5 = new java.lang.Object[]{r0, r5}
            java.lang.String r0 = "transform state error, origin state: %s, new state: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r5)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ipcall.model.m.f(int):boolean");
    }
}
