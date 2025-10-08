package com.tencent.mm.ui.report;

import android.os.Parcelable;

/* loaded from: classes3.dex */
public class a0 implements Parcelable.Creator {
    /* JADX WARN: Removed duplicated region for block: B:43:0x003e  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object createFromParcel(android.os.Parcel r11) {
        /*
            r10 = this;
            java.lang.String r1 = r11.readString()
            int r0 = r11.readInt()
            com.tencent.mm.ui.report.d0 r2 = com.tencent.mm.ui.report.d0.Unknown
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L1f
            if (r0 == r4) goto L1c
            if (r0 == r3) goto L19
            r5 = 3
            if (r0 == r5) goto L16
            goto L1f
        L16:
            com.tencent.mm.ui.report.d0 r0 = com.tencent.mm.ui.report.d0.SNS
            goto L1e
        L19:
            com.tencent.mm.ui.report.d0 r0 = com.tencent.mm.ui.report.d0.GroupChat
            goto L1e
        L1c:
            com.tencent.mm.ui.report.d0 r0 = com.tencent.mm.ui.report.d0.SingleChat
        L1e:
            r2 = r0
        L1f:
            int r5 = r11.readInt()
            java.lang.String r6 = r11.readString()
            java.lang.String r7 = r11.readString()
            int r11 = r11.readInt()
            com.tencent.mm.ui.report.b0 r0 = com.tencent.mm.ui.report.b0.Unknown
            if (r11 == 0) goto L3e
            if (r11 == r4) goto L3b
            if (r11 == r3) goto L38
            goto L3e
        L38:
            com.tencent.mm.ui.report.b0 r11 = com.tencent.mm.ui.report.b0.Video
            goto L3f
        L3b:
            com.tencent.mm.ui.report.b0 r11 = com.tencent.mm.ui.report.b0.Image
            goto L3f
        L3e:
            r11 = r0
        L3f:
            com.tencent.mm.ui.report.KV17560Reporter r8 = new com.tencent.mm.ui.report.KV17560Reporter
            r9 = 0
            r0 = r8
            r3 = r5
            r4 = r6
            r5 = r7
            r6 = r11
            r7 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.report.a0.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public Object[] newArray(int i16) {
        return new KV17560Reporter[i16];
    }
}
