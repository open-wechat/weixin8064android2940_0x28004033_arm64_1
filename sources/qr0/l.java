package qr0;

import android.os.Handler;

/* loaded from: classes12.dex */
public final class l extends Handler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f339202a;

    public l(p pVar) {
        this.f339202a = pVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002e  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void handleMessage(android.os.Message r8) {
        /*
            r7 = this;
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.o.g(r8, r0)
            int r0 = r8.what
            qr0.p r1 = r7.f339202a
            int r2 = r1.f339215i
            if (r0 == r2) goto Lb7
            int r2 = r1.f339216j
            int r3 = r1.f339217k
            if (r0 != r2) goto La0
            android.os.Handler r8 = r1.f339218l
            if (r8 == 0) goto L1a
            r8.removeMessages(r3)
        L1a:
            qr0.m r8 = r1.f339213g
            r0 = 1
            r2 = 0
            if (r8 == 0) goto L2e
            r3 = r8
            rr0.q r3 = (rr0.q) r3
            com.tencent.maas.base.MJID r3 = r3.M
            if (r3 == 0) goto L29
            r3 = r0
            goto L2a
        L29:
            r3 = r2
        L2a:
            if (r3 != r0) goto L2e
            r3 = r0
            goto L2f
        L2e:
            r3 = r2
        L2f:
            if (r3 == 0) goto Lb7
            r1.f339219m = r0
            qr0.n r0 = qr0.n.f339204e
            r1.f339209c = r0
            if (r8 == 0) goto Lb7
            rr0.q r8 = (rr0.q) r8
            com.tencent.maas.base.MJID r0 = r8.M
            r8.N = r0
            if (r0 == 0) goto Lb7
            boolean r1 = r8.K
            pq0.a0 r3 = r8.f348679f
            if (r1 != 0) goto L4b
            boolean r1 = r8.L
            if (r1 == 0) goto L4e
        L4b:
            pq0.i0.i(r3)
        L4e:
            r8.K = r2
            r8.L = r2
            pq0.r r1 = r3.K(r0)
            if (r1 != 0) goto L59
            goto Lb7
        L59:
            boolean r1 = r1.f329850d
            r3 = 2
            if (r1 == 0) goto L75
            mq0.h r1 = r8.f348680g
            r1.g(r0)
            com.tencent.mm.mj_publisher.finder.widgets.timelineview.BaseTimelineView r0 = r8.f348678e
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.o.g(r0, r1)
            r0.performHapticFeedback(r2, r3)
            rr0.j r8 = r8.f348683m
            if (r8 == 0) goto Lb7
            r8.g()
            goto Lb7
        L75:
            rr0.f r8 = r8.f348682i
            if (r8 == 0) goto Lb7
            cp0.n0 r8 = (cp0.n0) r8
            cp0.i1 r8 = r8.f204925a
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView r0 = r8.j4()
            r0.performHapticFeedback(r2, r3)
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.clip.timeline.ClipTimelineView r0 = r8.j4()
            r0.o()
            kotlinx.coroutines.x0 r1 = r8.getMainScope()
            r2 = 0
            r3 = 0
            cp0.m0 r4 = new cp0.m0
            r0 = 0
            r4.<init>(r8, r0)
            r5 = 3
            r6 = 0
            kotlinx.coroutines.l.d(r1, r2, r3, r4, r5, r6)
            cp0.v3.c(r8)
            goto Lb7
        La0:
            if (r0 != r3) goto La3
            goto Lb7
        La3:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unknown message "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qr0.l.handleMessage(android.os.Message):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, Handler handler) {
        super(handler.getLooper());
        kotlin.jvm.internal.o.g(handler, "handler");
        this.f339202a = pVar;
    }
}
