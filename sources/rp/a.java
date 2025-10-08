package rp;

import android.text.TextUtils;
import bq.t;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.r4;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: b */
    public static a f347646b;

    /* renamed from: a */
    public String f347647a;

    public static a f() {
        if (f347646b == null) {
            synchronized (a.class) {
                f347646b = new a();
            }
        }
        return f347646b;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean a(com.tencent.mm.storage.emotion.EmojiInfo r10) {
        /*
            r9 = this;
            r0 = 0
            java.lang.String r1 = "MicroMsg.emoji.EmojiFileEncryptMgr"
            r2 = 0
            if (r10 != 0) goto Lc
            java.lang.String r10 = "decodeEmojiData failed. emoji is null."
            com.tencent.mm.sdk.platformtools.m2.s(r1, r10, r0)
            return r2
        Lc:
            java.lang.System.currentTimeMillis()
            java.lang.String r3 = r10.X0()
            long r4 = com.tencent.mm.vfs.w6.l(r3)
            int r4 = (int) r4
            r5 = 1024(0x400, float:1.435E-42)
            if (r4 <= r5) goto L1d
            r4 = r5
        L1d:
            byte[] r4 = com.tencent.mm.vfs.w6.O(r3, r2, r4)
            long r5 = com.tencent.mm.vfs.w6.l(r3)
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 <= 0) goto L71
            if (r4 == 0) goto L71
            int r3 = r4.length
            r5 = 10
            if (r3 < r5) goto L71
            byte[] r3 = new byte[r5]
            java.lang.System.arraycopy(r4, r2, r3, r2, r5)
            boolean r3 = com.tencent.mm.sdk.platformtools.y1.e(r3)
            r5 = 1
            if (r3 == 0) goto L40
        L3e:
            r2 = r5
            goto L71
        L40:
            int r10 = r10.field_reserved4
            r10 = r10 & r5
            if (r10 != r5) goto L71
            java.lang.String r10 = r9.e()
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r10 != 0) goto L64
            java.lang.String r10 = r9.e()     // Catch: java.lang.Throwable -> L5c
            byte[] r10 = r10.getBytes()     // Catch: java.lang.Throwable -> L5c
            byte[] r0 = com.tencent.mm.jniinterface.AesEcb.aesCryptEcb(r4, r10, r2, r2)     // Catch: java.lang.Throwable -> L5c
            goto L64
        L5c:
            r10 = move-exception
            java.lang.String r3 = ""
            java.lang.Object[] r4 = new java.lang.Object[r2]
            com.tencent.mm.sdk.platformtools.m2.n(r1, r10, r3, r4)
        L64:
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.M0(r0)
            if (r10 != 0) goto L71
            boolean r10 = com.tencent.mm.sdk.platformtools.y1.e(r0)
            if (r10 == 0) goto L71
            goto L3e
        L71:
            java.lang.System.currentTimeMillis()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.a.a(com.tencent.mm.storage.emotion.EmojiInfo):boolean");
    }

    public final boolean b(IEmojiInfo iEmojiInfo, byte[] bArr) {
        String strN0;
        if (y1.h(bArr)) {
            strN0 = iEmojiInfo.n1();
            if (TextUtils.isEmpty(strN0)) {
                return true;
            }
        } else {
            strN0 = iEmojiInfo.N0();
        }
        String strB = z2.b(bArr);
        boolean z16 = (x8.K0(strN0) || x8.K0(strB) || !x8.D0(strN0, strB)) ? false : true;
        if (!z16) {
            iEmojiInfo.S();
            m2.s("MicroMsg.emoji.EmojiFileEncryptMgr", "checkFileMd5: %s", iEmojiInfo.N0());
        }
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00c8 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] c(com.tencent.mm.api.IEmojiInfo r26) {
        /*
            r25 = this;
            r1 = r25
            r2 = r26
            java.lang.String r3 = "MicroMsg.emoji.EmojiFileEncryptMgr"
            r4 = 0
            if (r2 != 0) goto Lf
            java.lang.String r0 = "decodeEmojiData failed. emoji is null."
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r4)
            return r4
        Lf:
            java.lang.String r5 = r26.X0()
            r0 = -1
            r6 = 0
            byte[] r7 = com.tencent.mm.vfs.w6.O(r5, r6, r0)
            long r8 = com.tencent.mm.vfs.w6.l(r5)
            r10 = 0
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 <= 0) goto Lca
            if (r7 == 0) goto Lca
            int r0 = r7.length
            r8 = 10
            if (r0 < r8) goto Lca
            byte[] r0 = new byte[r8]
            java.lang.System.arraycopy(r7, r6, r0, r6, r8)
            int r8 = r26.R1()
            r9 = 1
            r8 = r8 & r9
            if (r8 == r9) goto L45
            boolean r0 = com.tencent.mm.sdk.platformtools.y1.e(r0)
            if (r0 != 0) goto L3e
            goto L45
        L3e:
            boolean r0 = r1.b(r2, r7)
            if (r0 == 0) goto Lc9
            return r7
        L45:
            long r8 = java.lang.System.currentTimeMillis()
            long r10 = com.tencent.mm.vfs.w6.l(r5)
            int r0 = (int) r10
            r10 = 1024(0x400, float:1.435E-42)
            if (r0 <= r10) goto L53
            goto L54
        L53:
            r10 = r0
        L54:
            byte[] r0 = com.tencent.mm.vfs.w6.O(r5, r6, r10)
            java.lang.String r11 = r25.e()
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.K0(r11)
            if (r11 != 0) goto L77
            java.lang.String r11 = r25.e()     // Catch: java.lang.Throwable -> L6f
            byte[] r11 = r11.getBytes()     // Catch: java.lang.Throwable -> L6f
            byte[] r0 = com.tencent.mm.jniinterface.AesEcb.aesCryptEcb(r0, r11, r6, r6)     // Catch: java.lang.Throwable -> L6f
            goto L78
        L6f:
            r0 = move-exception
            java.lang.String r11 = ""
            java.lang.Object[] r12 = new java.lang.Object[r6]
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r11, r12)
        L77:
            r0 = r4
        L78:
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.M0(r0)
            if (r11 != 0) goto Lad
            boolean r11 = com.tencent.mm.sdk.platformtools.x8.M0(r7)
            if (r11 != 0) goto Lad
            java.lang.System.arraycopy(r0, r6, r7, r6, r10)
            long r5 = java.lang.System.currentTimeMillis()
            long r15 = r5 - r8
            com.tencent.mm.plugin.report.service.g0 r0 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r11 = 252(0xfc, double:1.245E-321)
            r13 = 0
            r17 = 0
            r10 = r0
            r10.idkeyStat(r11, r13, r15, r17)
            r18 = 252(0xfc, double:1.245E-321)
            r20 = 5
            r22 = 1
            r24 = 0
            r17 = r0
            r17.idkeyStat(r18, r20, r22, r24)
            boolean r0 = r1.b(r2, r7)
            if (r0 == 0) goto Lc9
            return r7
        Lad:
            com.tencent.mm.plugin.report.service.g0 r8 = com.tencent.mm.plugin.report.service.g0.INSTANCE
            r9 = 252(0xfc, double:1.245E-321)
            r11 = 2
            r13 = 1
            r15 = 0
            r8.idkeyStat(r9, r11, r13, r15)
            java.lang.String r0 = "decode emoji file failed. path:%s return original "
            java.lang.Object[] r5 = new java.lang.Object[]{r5}
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r5)
            boolean r0 = r1.b(r2, r7)
            if (r0 == 0) goto Lc9
            return r7
        Lc9:
            return r4
        Lca:
            java.lang.String r0 = "decode emoji file failed. path is no exist :%s "
            java.lang.Object[] r2 = new java.lang.Object[]{r5}
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.a.c(com.tencent.mm.api.IEmojiInfo):byte[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(com.tencent.mm.storage.emotion.EmojiInfo r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rp.a.d(com.tencent.mm.storage.emotion.EmojiInfo, boolean):boolean");
    }

    public String e() {
        if (x8.K0(this.f347647a)) {
            t tVarG = t.g();
            String[] strArr = tVarG.f17343f;
            if (strArr[0] == null) {
                synchronized (strArr) {
                    if (tVarG.f17343f[0] == null) {
                        if (a3.q()) {
                            tVarG.f17343f[0] = r4.f().c().H2();
                        } else {
                            tVarG.f17343f[0] = hs4.c.B(hs4.c.C(), "getEmojiKey", null, null).getString("key_data", "");
                        }
                    }
                }
            }
            this.f347647a = tVarG.f17343f[0];
        }
        return this.f347647a;
    }
}
