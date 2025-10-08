package k83;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;

/* loaded from: classes13.dex */
public final class d5 implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultitalkFrameView f287357d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f287358e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f287359f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f287360g;

    public d5(MultitalkFrameView multitalkFrameView, Bitmap bitmap, int i16, int i17) {
        this.f287357d = multitalkFrameView;
        this.f287358e = bitmap;
        this.f287359f = i16;
        this.f287360g = i17;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "drawBitmap";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089 A[Catch: Exception -> 0x0093, all -> 0x00b5, TryCatch #2 {Exception -> 0x0093, blocks: (B:31:0x0085, B:33:0x0089, B:34:0x008c), top: B:49:0x0085, outer: #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r20 = this;
            r1 = r20
            com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView r0 = r1.f287357d
            android.widget.ImageView r0 = r0.f141532g
            if (r0 != 0) goto L9
            goto Le
        L9:
            r2 = 8
            r0.setVisibility(r2)
        Le:
            com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView r0 = r1.f287357d
            com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView r0 = r0.f141530e
            r2 = 0
            if (r0 != 0) goto L16
            goto L19
        L16:
            r0.setVisibility(r2)
        L19:
            com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView r10 = r1.f287357d
            android.graphics.Bitmap r0 = r1.f287358e
            int r8 = r1.f287359f
            int r9 = r1.f287360g
            monitor-enter(r10)
            r11 = 0
            if (r0 == 0) goto L9f
            boolean r3 = r0.isRecycled()     // Catch: java.lang.Throwable -> Lb5
            if (r3 == 0) goto L2d
            goto L9f
        L2d:
            com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView r3 = r10.f141530e     // Catch: java.lang.Throwable -> Lb5
            if (r3 != 0) goto L34
            monitor-exit(r10)
            goto Lb4
        L34:
            android.graphics.Canvas r12 = r3.lockCanvas(r11)     // Catch: java.lang.Throwable -> Lb5
            if (r12 != 0) goto L43
            java.lang.String r0 = "MicroMsg.MultitalkFrameView"
            java.lang.String r2 = "getCanvasError"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r11)     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r10)
            goto Lb4
        L43:
            int r4 = r12.getWidth()     // Catch: java.lang.Throwable -> Lb5
            int r5 = r12.getHeight()     // Catch: java.lang.Throwable -> Lb5
            int r6 = r0.getWidth()     // Catch: java.lang.Throwable -> Lb5
            int r7 = r0.getHeight()     // Catch: java.lang.Throwable -> Lb5
            r3 = r10
            android.graphics.Matrix r3 = r3.i(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> Lb5
            int r4 = r0.getWidth()     // Catch: java.lang.Throwable -> Lb5
            r10.f141543u = r4     // Catch: java.lang.Throwable -> Lb5
            int r4 = r0.getHeight()     // Catch: java.lang.Throwable -> Lb5
            r10.f141544v = r4     // Catch: java.lang.Throwable -> Lb5
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.CLEAR     // Catch: java.lang.Throwable -> Lb5
            r12.drawColor(r2, r4)     // Catch: java.lang.Throwable -> Lb5
            java.lang.String r4 = "#232323"
            int r4 = android.graphics.Color.parseColor(r4)     // Catch: java.lang.Throwable -> Lb5
            r12.drawColor(r4)     // Catch: java.lang.Throwable -> Lb5
            boolean r4 = r0.isRecycled()     // Catch: java.lang.Throwable -> Lb5
            if (r4 != 0) goto L85
            android.graphics.Paint r4 = r10.f141537o     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> Lb5
            r12.drawBitmap(r0, r3, r4)     // Catch: java.lang.Exception -> L7e java.lang.Throwable -> Lb5
            goto L85
        L7e:
            java.lang.String r0 = "MicroMsg.MultitalkFrameView"
            java.lang.String r3 = "draw bitmap error"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r3, r11)     // Catch: java.lang.Throwable -> Lb5
        L85:
            com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView r0 = r10.f141530e     // Catch: java.lang.Exception -> L93 java.lang.Throwable -> Lb5
            if (r0 == 0) goto L8c
            r0.unlockCanvasAndPost(r12)     // Catch: java.lang.Exception -> L93 java.lang.Throwable -> Lb5
        L8c:
            int r0 = r10.f141540r     // Catch: java.lang.Exception -> L93 java.lang.Throwable -> Lb5
            int r0 = r0 + 1
            r10.f141540r = r0     // Catch: java.lang.Exception -> L93 java.lang.Throwable -> Lb5
            goto L9d
        L93:
            r0 = move-exception
            java.lang.String r3 = "MicroMsg.MultitalkFrameView"
            java.lang.String r4 = "drawBitmap unlockCanvasAndPost crash"
            java.lang.Object[] r2 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Lb5
            com.tencent.mm.sdk.platformtools.m2.n(r3, r0, r4, r2)     // Catch: java.lang.Throwable -> Lb5
        L9d:
            monitor-exit(r10)
            goto Lb4
        L9f:
            java.lang.String r0 = "MicroMsg.MultitalkFrameView"
            java.lang.String r2 = "DrawBitmap, bitmap is null or recycled"
            com.tencent.mm.sdk.platformtools.m2.e(r0, r2, r11)     // Catch: java.lang.Throwable -> Lb5
            com.tencent.mm.plugin.report.service.g0 r12 = com.tencent.mm.plugin.report.service.g0.INSTANCE     // Catch: java.lang.Throwable -> Lb5
            r13 = 220(0xdc, double:1.087E-321)
            r15 = 27
            r17 = 1
            r19 = 0
            r12.idkeyStat(r13, r15, r17, r19)     // Catch: java.lang.Throwable -> Lb5
            monitor-exit(r10)
        Lb4:
            return
        Lb5:
            r0 = move-exception
            monitor-exit(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.d5.run():void");
    }
}
