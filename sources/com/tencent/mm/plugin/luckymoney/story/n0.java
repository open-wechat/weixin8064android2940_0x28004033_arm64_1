package com.tencent.mm.plugin.luckymoney.story;

/* loaded from: classes4.dex */
public class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f137208d;

    public n0(EnvelopeStoryVideoManager envelopeStoryVideoManager, b1 b1Var) {
        this.f137208d = b1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r11 = this;
            com.tencent.mm.plugin.luckymoney.story.b1 r0 = r11.f137208d
            boolean r1 = r0.f137136e
            java.lang.String r2 = "MicroMsg.EnvelopeStoryVideoManager"
            r3 = 1
            r4 = 0
            r6 = 0
            if (r1 == 0) goto L4b
            com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView r1 = r0.f137144m
            com.tencent.mm.pluginsdk.ui.tools.w3 r7 = r1.f179449q
            boolean r8 = r7 instanceof com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView
            r9 = 0
            r10 = 4
            if (r8 == 0) goto L25
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r7 = (com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView) r7
            h63.j r1 = r7.f181008m
            if (r1 == 0) goto L32
            h63.n r1 = r1.f259375f
            if (r1 == 0) goto L32
            int r1 = r1.f259394j
            if (r1 != r10) goto L32
            goto L31
        L25:
            java.lang.String r7 = "MicroMsg.EnvelopeStoryVideoView"
            java.lang.String r8 = "videoview not VideoPlayerTextureView"
            com.tencent.mm.sdk.platformtools.m2.e(r7, r8, r6)
            int r1 = r1.f67525r1
            if (r1 != r10) goto L32
        L31:
            r9 = r3
        L32:
            if (r9 == 0) goto L4b
            java.lang.String r1 = "resume success, keep play"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r6)
            com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView r1 = r0.f137144m
            r1.g()
            com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView r1 = r0.f137144m
            int r1 = r1.getCurrPosSec()
            long r1 = (long) r1
            r0.f137141j = r1
            r0.f137142k = r4
            goto L67
        L4b:
            com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView r1 = r0.f137144m
            boolean r1 = r1.isPlaying()
            if (r1 == 0) goto L67
            java.lang.String r1 = "resume fail, restart play"
            com.tencent.mm.sdk.platformtools.m2.s(r2, r1, r6)
            com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView r1 = r0.f137144m
            r1.stop()
            com.tencent.mm.plugin.luckymoney.story.EnvelopeStoryVideoView r1 = r0.f137144m
            r1.start()
            r0.f137141j = r4
            r0.f137142k = r4
        L67:
            java.util.concurrent.atomic.AtomicInteger r0 = r0.f137143l
            r0.set(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.story.n0.run():void");
    }
}
