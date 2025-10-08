package com.tencent.mm.plugin.mmsight.segment;

import java.util.concurrent.Callable;

/* loaded from: classes13.dex */
public class q implements Callable {

    /* renamed from: d */
    public final /* synthetic */ RecyclerThumbSeekBar f140270d;

    public q(RecyclerThumbSeekBar recyclerThumbSeekBar) {
        this.f140270d = recyclerThumbSeekBar;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0055  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object call() {
        /*
            r5 = this;
            com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBar r0 = r5.f140270d
            java.lang.String r1 = r0.f140069d
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L69
            java.lang.String r1 = r0.f140069d
            boolean r1 = com.tencent.mm.vfs.w6.k(r1)
            if (r1 == 0) goto L69
            java.lang.String r1 = r0.f140069d
            boolean r1 = com.tencent.mm.modelvideoh265toh264.j.h(r1)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            java.lang.String r3 = "RecyclerThumbSeekBar"
            java.lang.String r4 = "get thumb fetcher, ish265: %s"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r4, r2)
            if (r1 != 0) goto L55
            java.lang.String r1 = r0.f140069d
            r2 = 1
            com.tencent.mm.plugin.sight.base.b r1 = com.tencent.mm.plugin.sight.base.e.c(r1, r2)
            java.lang.Class<iw1.e0> r2 = iw1.e0.class
            bv4.m r2 = bv4.n0.c(r2)
            iw1.e0 r2 = (iw1.e0) r2
            iw1.d0 r3 = iw1.d0.clicfg_use_ffmpeg_frame_retriever
            r4 = 0
            oy1.e r2 = (oy1.e) r2
            boolean r2 = r2.Na(r3, r4)
            if (r1 == 0) goto L55
            int r3 = r1.f152632c
            r4 = 2000(0x7d0, float:2.803E-42)
            if (r3 >= r4) goto L55
            int r1 = r1.f152633d
            if (r1 >= r4) goto L55
            if (r2 == 0) goto L55
            com.tencent.mm.plugin.mmsight.segment.FFmpegSightJNIThumbFetcher r1 = new com.tencent.mm.plugin.mmsight.segment.FFmpegSightJNIThumbFetcher
            r1.<init>()
            goto L56
        L55:
            r1 = 0
        L56:
            if (r1 != 0) goto L5d
            com.tencent.mm.plugin.mmsight.segment.p r1 = new com.tencent.mm.plugin.mmsight.segment.p
            r1.<init>()
        L5d:
            java.lang.String r2 = r0.f140069d
            int r3 = r0.f140070e
            int r4 = r0.f140073h
            int r0 = r0.f140072g
            r1.init(r2, r3, r4, r0)
            return r1
        L69:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "create thumb fetcher error, file not exist"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.segment.q.call():java.lang.Object");
    }
}
