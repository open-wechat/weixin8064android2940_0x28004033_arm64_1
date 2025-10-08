package ao0;

/* loaded from: classes6.dex */
public abstract class u {
    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final com.tencent.maas.model.MJMusicInfo a(com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo r19, boolean r20) {
        /*
            r0 = r19
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.o.g(r0, r1)
            com.tencent.maas.model.time.MJTime r1 = com.tencent.maas.model.time.MJTime.ZeroTime
            boolean r2 = r19.d()
            if (r2 == 0) goto L15
            long r1 = r0.E
            com.tencent.maas.model.time.MJTime r1 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r1)
        L15:
            r8 = r1
            java.util.ArrayList r1 = r0.f146498g
            r2 = 0
            if (r1 == 0) goto L6f
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r1.size()
            r5 = r2
        L25:
            if (r5 >= r4) goto L65
            java.lang.Object r6 = r1.get(r5)
            ii3.h r6 = (ii3.h) r6
            int r6 = r6.f270352b
            long r6 = (long) r6
            com.tencent.maas.model.time.MJTime r6 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r6)
            int r7 = r5 + 1
            int r9 = r1.size()
            if (r7 >= r9) goto L4a
            java.lang.Object r9 = r1.get(r7)
            ii3.h r9 = (ii3.h) r9
            int r9 = r9.f270352b
            long r9 = (long) r9
            com.tencent.maas.model.time.MJTime r9 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r9)
            goto L51
        L4a:
            int r9 = r0.f146505q
            long r9 = (long) r9
            com.tencent.maas.model.time.MJTime r9 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r9)
        L51:
            com.tencent.maas.model.MJLyricInfo r10 = new com.tencent.maas.model.MJLyricInfo
            java.lang.Object r5 = r1.get(r5)
            ii3.h r5 = (ii3.h) r5
            java.lang.String r5 = r5.f270351a
            java.lang.String r11 = ""
            r10.<init>(r6, r9, r5, r11)
            r3.add(r10)
            r5 = r7
            goto L25
        L65:
            com.tencent.maas.model.MJLyricInfo[] r1 = new com.tencent.maas.model.MJLyricInfo[r2]
            java.lang.Object[] r1 = r3.toArray(r1)
            com.tencent.maas.model.MJLyricInfo[] r1 = (com.tencent.maas.model.MJLyricInfo[]) r1
            if (r1 != 0) goto L71
        L6f:
            com.tencent.maas.model.MJLyricInfo[] r1 = new com.tencent.maas.model.MJLyricInfo[r2]
        L71:
            r9 = r1
            if (r20 == 0) goto L77
            java.lang.String r1 = r0.C
            goto L7d
        L77:
            int r1 = r0.f146496e
            java.lang.String r1 = java.lang.String.valueOf(r1)
        L7d:
            r3 = r1
            com.tencent.maas.model.MJMusicInfo r1 = new com.tencent.maas.model.MJMusicInfo
            java.lang.String r4 = r0.f146508t
            java.util.ArrayList r10 = r0.f146499h
            java.lang.String r11 = ", "
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 62
            r18 = 0
            java.lang.String r5 = ph5.n0.e0(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            java.lang.String r6 = r0.f146510v
            int r0 = r0.f146505q
            long r10 = (long) r0
            com.tencent.maas.model.time.MJTime r7 = com.tencent.maas.model.time.MJTime.fromMilliseconds(r10)
            r2 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ao0.u.a(com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo, boolean):com.tencent.maas.model.MJMusicInfo");
    }
}
