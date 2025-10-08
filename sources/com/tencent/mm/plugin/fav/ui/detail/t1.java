package com.tencent.mm.plugin.fav.ui.detail;

/* loaded from: classes7.dex */
public abstract class t1 {
    /* JADX WARN: Removed duplicated region for block: B:51:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.tencent.mm.ui.MMActivity r5, vz1.d2 r6) {
        /*
            int r0 = r6.field_type
            r1 = 14
            if (r1 != r0) goto L16
            wq4.tl0 r0 = r6.field_favProto
            java.lang.String r0 = r0.f410846q
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto L16
            wq4.tl0 r0 = r6.field_favProto
            java.lang.String r0 = r0.f410846q
            goto L8c
        L16:
            wq4.tl0 r0 = r6.field_favProto
            wq4.bm0 r0 = r0.f410836d
            if (r0 == 0) goto L86
            java.lang.String r1 = r0.f395711o
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L86
            java.lang.String r1 = r0.f395711o
            java.lang.String r1 = vz1.o1.w(r1)
            java.lang.String r2 = nt0.w1.s()
            java.lang.String r3 = r0.f395705f
            boolean r2 = r2.equals(r3)
            java.lang.String r3 = " - "
            java.lang.String r4 = ""
            if (r2 == 0) goto L61
            java.lang.String r2 = r0.f395707h
            java.lang.String r2 = vz1.o1.y(r2)
            if (r2 != 0) goto L43
            goto L44
        L43:
            r4 = r2
        L44:
            java.lang.String r0 = r0.f395707h
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L5f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L8c
        L5f:
            r0 = r1
            goto L8c
        L61:
            java.lang.String r2 = r0.f395705f
            java.lang.String r2 = vz1.o1.y(r2)
            if (r2 != 0) goto L6a
            goto L6b
        L6a:
            r4 = r2
        L6b:
            java.lang.String r0 = r0.f395705f
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L5f
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            r0.append(r3)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            goto L8c
        L86:
            java.lang.String r0 = r6.field_fromUser
            java.lang.String r0 = vz1.o1.y(r0)
        L8c:
            java.lang.String r1 = "yyyy/M/d"
            long r2 = r6.field_updateTime
            java.lang.CharSequence r6 = android.text.format.DateFormat.format(r1, r2)
            r1 = 2131761101(0x7f1017cd, float:1.9153241E38)
            java.lang.String r1 = r5.getString(r1)
            java.lang.Object[] r6 = new java.lang.Object[]{r0, r6}
            java.lang.String r6 = java.lang.String.format(r1, r6)
            r5.setMMSubTitle(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fav.ui.detail.t1.a(com.tencent.mm.ui.MMActivity, vz1.d2):void");
    }
}
