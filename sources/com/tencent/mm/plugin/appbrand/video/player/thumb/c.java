package com.tencent.mm.plugin.appbrand.video.player.thumb;

import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes14.dex */
public final class c implements ITPPlayerListener.IOnInfoListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f85622d;

    public c(k kVar) {
        this.f85622d = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onInfo(com.tencent.thumbplayer.api.ITPPlayer r10, int r11, long r12, long r14, java.lang.Object r16) {
        /*
            r9 = this;
            r0 = r9
            r3 = r11
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            java.lang.String r1 = r1.f85632r
            java.util.Objects.toString(r16)
            r1 = 201(0xc9, float:2.82E-43)
            if (r1 != r3) goto L27
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r2 = r0.f85622d
            com.tencent.thumbplayer.api.ITPPlayer r2 = r2.f85633s
            int r2 = r2.getCurrentState()
            r4 = 7
            if (r4 != r2) goto L27
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r2 = r0.f85622d
            java.lang.String r2 = r2.f85632r
            r4 = 0
            java.lang.String r5 = "onInfo, buffering end when COMPLETE, notify seek complete"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r4)
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r2 = r0.f85622d
            r2.H()
        L27:
            r2 = 3
            r4 = 0
            r5 = 106(0x6a, float:1.49E-43)
            r6 = -1
            if (r3 == r5) goto L6c
            r5 = 200(0xc8, float:2.8E-43)
            if (r3 == r5) goto L46
            if (r3 == r1) goto L35
            goto L6b
        L35:
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            boolean r2 = r1.f85639y
            if (r2 == 0) goto L6b
            r1.f85639y = r4
            com.tencent.thumbplayer.api.ITPPlayer r1 = r1.f85633s
            int r4 = com.tencent.mm.plugin.appbrand.video.player.thumb.l.b(r1)
            r2 = 702(0x2be, float:9.84E-43)
            goto L6c
        L46:
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            com.tencent.thumbplayer.api.ITPPlayer r1 = r1.f85633s
            int r1 = r1.getCurrentState()
            r5 = 1
            if (r2 != r1) goto L53
            r1 = r5
            goto L54
        L53:
            r1 = r4
        L54:
            if (r1 != 0) goto L6b
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            boolean r1 = r1.f85638x
            if (r1 != 0) goto L6b
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            com.tencent.thumbplayer.api.ITPPlayer r1 = r1.f85633s
            int r4 = com.tencent.mm.plugin.appbrand.video.player.thumb.l.b(r1)
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            r1.f85639y = r5
            r2 = 701(0x2bd, float:9.82E-43)
            goto L6c
        L6b:
            r2 = r6
        L6c:
            if (r6 == r2) goto L73
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            r1.F(r2, r4)
        L73:
            com.tencent.mm.plugin.appbrand.video.player.thumb.k r1 = r0.f85622d
            kotlin.jvm.internal.o.d(r10)
            r2 = r10
            r3 = r11
            r4 = r12
            r6 = r14
            r8 = r16
            r1.O(r2, r3, r4, r6, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.video.player.thumb.c.onInfo(com.tencent.thumbplayer.api.ITPPlayer, int, long, long, java.lang.Object):void");
    }
}
