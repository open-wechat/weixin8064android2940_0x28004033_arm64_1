package com.tencent.mm.plugin.mmsight.segment;

import java.util.concurrent.Callable;

/* loaded from: classes13.dex */
public final class n0 implements Callable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBarExtend f140257d;

    public n0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend) {
        this.f140257d = recyclerThumbSeekBarExtend;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005a  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call() {
        /*
            r7 = this;
            com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBarExtend r0 = r7.f140257d
            java.lang.String r1 = r0.f140085d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L16
            java.lang.String r1 = r0.f140085d
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            if (r1 == 0) goto L16
            r1 = r2
            goto L17
        L16:
            r1 = r3
        L17:
            if (r1 == 0) goto L6f
            java.lang.String r1 = r0.f140085d
            boolean r1 = com.tencent.mm.modelvideoh265toh264.j.h(r1)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r4 = new java.lang.Object[]{r4}
            java.lang.String r5 = "RecyclerThumbSeekBar"
            java.lang.String r6 = "get thumb fetcher, ish265: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r6, r4)
            if (r1 != 0) goto L5a
            java.lang.String r1 = r0.f140085d
            com.tencent.mm.plugin.sight.base.b r1 = com.tencent.mm.plugin.sight.base.e.c(r1, r2)
            java.lang.Class<iw1.e0> r2 = iw1.e0.class
            bv4.m r2 = bv4.n0.c(r2)
            iw1.e0 r2 = (iw1.e0) r2
            iw1.d0 r4 = iw1.d0.clicfg_use_ffmpeg_frame_retriever
            oy1.e r2 = (oy1.e) r2
            boolean r2 = r2.Na(r4, r3)
            if (r1 == 0) goto L5a
            int r3 = r1.f152632c
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r3 >= r4) goto L5a
            int r1 = r1.f152633d
            if (r1 >= r4) goto L5a
            if (r2 == 0) goto L5a
            com.tencent.mm.plugin.mmsight.segment.FFmpegSightJNIThumbFetcher r1 = new com.tencent.mm.plugin.mmsight.segment.FFmpegSightJNIThumbFetcher
            r1.<init>()
            goto L5b
        L5a:
            r1 = 0
        L5b:
            if (r1 != 0) goto L62
            com.tencent.mm.plugin.mmsight.segment.p r1 = new com.tencent.mm.plugin.mmsight.segment.p
            r1.<init>()
        L62:
            java.lang.String r2 = r0.f140085d
            long r3 = r0.f140098t
            int r3 = (int) r3
            int r4 = r0.f140088g
            int r0 = r0.f140087f
            r1.init(r2, r3, r4, r0)
            return r1
        L6f:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "create thumb fetcher error, file not exist"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.segment.n0.call():java.lang.Object");
    }
}
