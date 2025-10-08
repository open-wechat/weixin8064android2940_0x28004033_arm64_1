package com.tencent.mm.plugin.finder.service;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.rc0;
import pp2.t9;

/* loaded from: classes7.dex */
public final class m4 implements t9 {

    /* renamed from: a */
    public static final m4 f118706a = new m4();

    /* renamed from: b */
    public static final oh5.g f118707b = oh5.h.a(l4.f118693d);

    /* JADX WARN: Removed duplicated region for block: B:204:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x01d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void d(com.tencent.mm.plugin.finder.service.m4 r22, android.content.Context r23, int r24, java.lang.String r25, java.lang.String r26, long r27, long r29, boolean r31, java.lang.String r32, pp2.u9 r33, java.lang.Integer r34, java.lang.Integer r35, java.lang.Integer r36, java.lang.Long r37, boolean r38, boolean r39, boolean r40, boolean r41, boolean r42, byte[] r43, di5.s r44, int r45, java.lang.Object r46) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.m4.d(com.tencent.mm.plugin.finder.service.m4, android.content.Context, int, java.lang.String, java.lang.String, long, long, boolean, java.lang.String, pp2.u9, java.lang.Integer, java.lang.Integer, java.lang.Integer, java.lang.Long, boolean, boolean, boolean, boolean, boolean, byte[], di5.s, int, java.lang.Object):void");
    }

    public static int g(m4 m4Var, Integer num, String str, long j16, long j17, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, byte[] bArr, int i16, Object obj) {
        Integer num2 = (i16 & 1) != 0 ? null : num;
        String str2 = (i16 & 2) != 0 ? null : str;
        long j18 = (i16 & 4) != 0 ? 0L : j16;
        long j19 = (i16 & 8) != 0 ? 0L : j17;
        int iIntValue = 0;
        boolean z28 = (i16 & 16) != 0 ? false : z16;
        boolean z29 = (i16 & 32) != 0 ? false : z17;
        boolean z36 = (i16 & 64) != 0 ? false : z18;
        boolean z37 = (i16 & 128) != 0 ? false : z19;
        boolean z38 = (i16 & 256) != 0 ? false : z26;
        boolean z39 = (i16 & 512) != 0 ? false : z27;
        byte[] bArr2 = (i16 & 1024) != 0 ? null : bArr;
        m4Var.getClass();
        if (str2 != null) {
            return 3;
        }
        if (j18 != 0 && j19 != 0 && !z29) {
            iIntValue = z38 ? 11 : 4;
        } else if (j18 != 0 && z36) {
            iIntValue = 8;
        } else if (j18 != 0 && z39) {
            iIntValue = 6;
        } else if (j18 != 0 && z37) {
            iIntValue = 10;
        } else if (z28) {
            iIntValue = num2 != null ? num2.intValue() : 1;
        } else if (bArr2 != null) {
            iIntValue = 14;
        } else if (num2 != null) {
            iIntValue = num2.intValue();
        }
        return iIntValue;
    }

    public void b(Context context, String sessionId, Integer num, Integer num2, Integer num3, Long l16, di5.r callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sessionId, "sessionId");
        kotlin.jvm.internal.o.g(callback, "callback");
        g32.b4 b4Var = new g32.b4(sessionId, num, num2, num3, l16);
        qp2.j.r(b4Var, context, null, 1500L, 2, null);
        b4Var.j().H(new q3(callback, context));
    }

    public String c(String str, int i16) {
        return e().G0(str, i16);
    }

    public final rc0 e() {
        return (rc0) ((oh5.n) f118707b).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String f(java.lang.String r11) {
        /*
            r10 = this;
            com.tencent.mm.plugin.finder.storage.rc0 r0 = r10.e()
            t32.x1 r11 = r0.R0(r11)
            np2.b r0 = np2.b.f313277b
            java.lang.String r1 = "getSessionSender"
            java.lang.String r2 = r11.field_senderUserName
            r3 = 0
            if (r2 == 0) goto L1f
            int r2 = r2.length()
            r4 = 1
            if (r2 <= 0) goto L1a
            r2 = r4
            goto L1b
        L1a:
            r2 = r3
        L1b:
            if (r2 != r4) goto L1f
            r2 = r4
            goto L20
        L1f:
            r2 = r3
        L20:
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            com.tencent.mm.plugin.finder.service.k4 r7 = com.tencent.mm.plugin.finder.service.k4.f118663d
            r8 = 60
            r9 = 0
            ah0.z.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
            java.lang.String r11 = r11.field_senderUserName
            if (r11 != 0) goto L32
            java.lang.String r11 = ""
        L32:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.m4.f(java.lang.String):java.lang.String");
    }

    public String h(String str) {
        String str2 = e().R0(str).field_talker;
        return str2 == null ? "" : str2;
    }
}
