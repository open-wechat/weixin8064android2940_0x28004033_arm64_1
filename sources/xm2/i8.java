package xm2;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.thumbplayer.api.ITPPlayerListener;

/* loaded from: classes2.dex */
public final class i8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f424969d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f424970e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f424971f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f424972g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f424973h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ITPPlayerListener.IOnSeekCompleteListener f424974i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(FinderVideoLayout finderVideoLayout, long j16, boolean z16, int i16, float f16, ITPPlayerListener.IOnSeekCompleteListener iOnSeekCompleteListener) {
        super(0);
        this.f424969d = finderVideoLayout;
        this.f424970e = j16;
        this.f424971f = z16;
        this.f424972g = i16;
        this.f424973h = f16;
        this.f424974i = iOnSeekCompleteListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r11 = this;
            com.tencent.mm.plugin.finder.video.FinderVideoLayout r0 = r11.f424969d
            xm2.o9 r1 = r0.getVideoView()
            boolean r1 = r1 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            boolean r2 = r11.f424971f
            int r3 = r11.f424972g
            long r4 = r11.f424970e
            r6 = 0
            if (r1 == 0) goto L2d
            xm2.o9 r1 = r0.getVideoView()
            boolean r7 = r1 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            if (r7 == 0) goto L1c
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r1 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r1
            goto L1d
        L1c:
            r1 = r6
        L1d:
            if (r1 == 0) goto L43
            com.tencent.thumbplayer.api.ITPPlayerListener$IOnSeekCompleteListener r7 = r11.f424974i
            r1.setOnSeekCompleteListener(r7)
            boolean r1 = r1.b0(r4, r2, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L44
        L2d:
            xm2.o9 r1 = r0.getVideoView()
            if (r1 == 0) goto L43
            double r7 = (double) r4
            r9 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r7 = r7 / r9
            boolean r1 = r1.w(r7, r2, r3)
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            goto L44
        L43:
            r1 = r6
        L44:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r1 = kotlin.jvm.internal.o.b(r1, r2)
            float r2 = r11.f424973h
            if (r1 != 0) goto L55
            r0.f122945r1 = r4
            r0.f122947s1 = r3
            r0.f122949t1 = r2
            goto L73
        L55:
            xm2.o9 r1 = r0.getVideoView()
            boolean r3 = r1 instanceof com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy
            if (r3 == 0) goto L60
            r6 = r1
            com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy r6 = (com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy) r6
        L60:
            if (r6 == 0) goto L65
            r6.setPlaySpeed(r2)
        L65:
            e32.e1 r0 = r0.getBulletLifecycle()
            if (r0 == 0) goto L73
            r1 = 1000(0x3e8, float:1.401E-42)
            long r1 = (long) r1
            long r4 = r4 / r1
            int r1 = (int) r4
            r0.a(r1)
        L73:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xm2.i8.invoke():java.lang.Object");
    }
}
