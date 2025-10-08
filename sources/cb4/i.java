package cb4;

import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class i extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f21838d;

    /* renamed from: e */
    public final /* synthetic */ int f21839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, int i16) {
        super(0);
        this.f21838d = lVar;
        this.f21839e = i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0023 A[Catch: all -> 0x003a, TryCatch #1 {, blocks: (B:32:0x0007, B:33:0x000d, B:35:0x0011, B:39:0x001a, B:41:0x0023, B:42:0x002a, B:44:0x002e, B:45:0x0031, B:38:0x0018), top: B:54:0x0007, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x002e A[Catch: all -> 0x003a, TryCatch #1 {, blocks: (B:32:0x0007, B:33:0x000d, B:35:0x0011, B:39:0x001a, B:41:0x0023, B:42:0x002a, B:44:0x002e, B:45:0x0031, B:38:0x0018), top: B:54:0x0007, inners: #0 }] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r6 = this;
            cb4.l r0 = r6.f21838d
            java.lang.Object r1 = r0.f21854m
            int r2 = r6.f21839e
            monitor-enter(r1)
            cb4.c r3 = r0.f21851j     // Catch: java.lang.Throwable -> L3a
            cb4.b r2 = r3.c(r2)     // Catch: java.lang.Throwable -> L3a
            cb4.d r3 = r0.f21852k     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L3a
            if (r3 == 0) goto L1a
            java.nio.ByteBuffer r4 = r2.f21800b     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L3a
            r3.c(r4)     // Catch: java.lang.Exception -> L17 java.lang.Throwable -> L3a
            goto L1a
        L17:
            r3 = 1
            r0.f21855n = r3     // Catch: java.lang.Throwable -> L3a
        L1a:
            cb4.c r3 = r0.f21851j     // Catch: java.lang.Throwable -> L3a
            r3.d()     // Catch: java.lang.Throwable -> L3a
            com.tencent.tav.decoder.RenderContext r3 = r0.f21844c     // Catch: java.lang.Throwable -> L3a
            if (r3 == 0) goto L2a
            android.media.MediaCodec$BufferInfo r2 = r2.f21799a     // Catch: java.lang.Throwable -> L3a
            long r4 = r2.presentationTimeUs     // Catch: java.lang.Throwable -> L3a
            r3.setPresentationTime(r4)     // Catch: java.lang.Throwable -> L3a
        L2a:
            com.tencent.tav.decoder.RenderContext r2 = r0.f21844c     // Catch: java.lang.Throwable -> L3a
            if (r2 == 0) goto L31
            r2.swapBuffers()     // Catch: java.lang.Throwable -> L3a
        L31:
            java.lang.Object r0 = r0.f21854m     // Catch: java.lang.Throwable -> L3a
            r0.notifyAll()     // Catch: java.lang.Throwable -> L3a
            monitor-exit(r1)
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        L3a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cb4.i.invoke():java.lang.Object");
    }
}
