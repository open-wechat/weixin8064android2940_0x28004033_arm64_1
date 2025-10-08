package wu3;

import android.os.Looper;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.OnlineVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final v0 f417533a;

    /* renamed from: b, reason: collision with root package name */
    public final av3.i f417534b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f417535c;

    /* renamed from: d, reason: collision with root package name */
    public final x0 f417536d;

    static {
        new w0(null);
    }

    public z0(v0 mAdLookbookStatistic) {
        kotlin.jvm.internal.o.g(mAdLookbookStatistic, "mAdLookbookStatistic");
        this.f417533a = mAdLookbookStatistic;
        av3.i iVar = new av3.i();
        this.f417534b = iVar;
        this.f417535c = new HashMap();
        SnsMethodCalculate.markStartTimeMs("setIsSingleVideoPlayMode", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        iVar.f9671c = false;
        SnsMethodCalculate.markEndTimeMs("setIsSingleVideoPlayMode", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        SnsMethodCalculate.markStartTimeMs("setShowLoadingDelayTime", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        iVar.f9672d = 1000L;
        SnsMethodCalculate.markEndTimeMs("setShowLoadingDelayTime", "com.tencent.mm.plugin.sns.ad.timeline.video.online.VideoViewManager");
        this.f417536d = new x0(this, Looper.getMainLooper());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006c A[Catch: all -> 0x0093, TryCatch #0 {all -> 0x0093, blocks: (B:14:0x0023, B:18:0x0050, B:20:0x005d, B:22:0x0066, B:25:0x0072, B:28:0x007a, B:29:0x0080, B:30:0x0086, B:23:0x006c, B:17:0x004b), top: B:38:0x0023 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(int r11, android.view.ViewGroup r12, com.tencent.mm.plugin.sns.storage.SnsInfo r13, wq4.q84 r14, boolean r15) {
        /*
            r10 = this;
            av3.i r0 = r10.f417534b
            java.lang.String r1 = "playVideo"
            java.lang.String r2 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r1, r2)
            r3 = 0
            if (r12 == 0) goto L12
            android.content.Context r4 = r12.getContext()
            goto L13
        L12:
            r4 = r3
        L13:
            java.lang.String r5 = "AdLookbookVideoManager"
            if (r4 == 0) goto Laf
            if (r13 == 0) goto Laf
            if (r14 == 0) goto L1e
            java.lang.String r4 = r14.f408099d
            goto L1f
        L1e:
            r4 = r3
        L1f:
            if (r4 != 0) goto L23
            goto Laf
        L23:
            n04.b0 r4 = new n04.b0     // Catch: java.lang.Throwable -> L93
            r4.<init>()     // Catch: java.lang.Throwable -> L93
            r4.f307991a = r14     // Catch: java.lang.Throwable -> L93
            java.lang.String r6 = r13.getLocalid()     // Catch: java.lang.Throwable -> L93
            r4.f307992b = r6     // Catch: java.lang.Throwable -> L93
            long r6 = r13.field_snsId     // Catch: java.lang.Throwable -> L93
            java.lang.String r6 = pw3.x0.t0(r6)     // Catch: java.lang.Throwable -> L93
            r4.f307994d = r6     // Catch: java.lang.Throwable -> L93
            int r13 = r13.getCreateTime()     // Catch: java.lang.Throwable -> L93
            r4.f307993c = r13     // Catch: java.lang.Throwable -> L93
            android.content.Context r13 = r12.getContext()     // Catch: java.lang.Throwable -> L93
            java.lang.String r6 = r14.f408099d     // Catch: java.lang.Throwable -> L93
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r13 = r0.a(r13, r6)     // Catch: java.lang.Throwable -> L93
            if (r13 != 0) goto L4b
            goto L50
        L4b:
            r6 = 1065353216(0x3f800000, float:1.0)
            r13.setAlpha(r6)     // Catch: java.lang.Throwable -> L93
        L50:
            java.lang.String r6 = "getVideoViewInContainer"
            java.lang.String r7 = "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r7)     // Catch: java.lang.Throwable -> L93
            boolean r8 = bv3.y0.e(r12)     // Catch: java.lang.Throwable -> L93
            if (r8 == 0) goto L6c
            r8 = 0
            android.view.View r8 = r12.getChildAt(r8)     // Catch: java.lang.Throwable -> L93
            boolean r9 = r8 instanceof com.tencent.mm.plugin.sns.ui.OnlineVideoView     // Catch: java.lang.Throwable -> L93
            if (r9 == 0) goto L6c
            com.tencent.mm.plugin.sns.ui.OnlineVideoView r8 = (com.tencent.mm.plugin.sns.ui.OnlineVideoView) r8     // Catch: java.lang.Throwable -> L93
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)     // Catch: java.lang.Throwable -> L93
            goto L70
        L6c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r7)     // Catch: java.lang.Throwable -> L93
            r8 = r3
        L70:
            if (r8 != 0) goto L76
            r10.b(r11, r13, r12, r4)     // Catch: java.lang.Throwable -> L93
            goto Lab
        L76:
            if (r8 != r13) goto L86
            if (r15 == 0) goto L80
            java.lang.String r11 = r14.f408099d     // Catch: java.lang.Throwable -> L93
            r0.f(r8, r11)     // Catch: java.lang.Throwable -> L93
            goto Lab
        L80:
            java.lang.String r11 = r14.f408099d     // Catch: java.lang.Throwable -> L93
            r0.g(r8, r11)     // Catch: java.lang.Throwable -> L93
            goto Lab
        L86:
            java.lang.String r14 = "videoView changed"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r14, r3)     // Catch: java.lang.Throwable -> L93
            bv3.y0.c(r12)     // Catch: java.lang.Throwable -> L93
            r10.b(r11, r13, r12, r4)     // Catch: java.lang.Throwable -> L93
            goto Lab
        L93:
            r11 = move-exception
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "playVideo, exp="
            r12.<init>(r13)
            r12.append(r11)
            java.lang.String r12 = r12.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r5, r12, r3)
            java.lang.String r12 = "AdLookbookVideoHelper playVideo"
            pw3.p.c(r12, r11)
        Lab:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        Laf:
            java.lang.String r11 = "playVideo params error"
            com.tencent.mm.sdk.platformtools.m2.e(r5, r11, r3)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: wu3.z0.a(int, android.view.ViewGroup, com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, boolean):void");
    }

    public final void b(int i16, OnlineVideoView onlineVideoView, ViewGroup viewGroup, n04.b0 b0Var) {
        SnsMethodCalculate.markStartTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
        m2.j("AdLookbookVideoManager", "startPlay, pos=" + i16, null);
        if (onlineVideoView != null) {
            b0Var.f307992b = pw3.l0.d(b0Var.f307992b, b0Var.f307991a.f408099d + '_');
            bv3.y0.h(onlineVideoView);
            bv3.y0.n(onlineVideoView, -1, -1);
            bv3.y0.b(viewGroup, onlineVideoView, 0);
            bv3.y0.o(onlineVideoView, true);
            SnsMethodCalculate.markStartTimeMs("alwaysShowThumb", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.Y1 = true;
            SnsMethodCalculate.markEndTimeMs("alwaysShowThumb", "com.tencent.mm.plugin.sns.ui.OnlineVideoView");
            onlineVideoView.setThumbViewScaleType(ImageView.ScaleType.CENTER_CROP);
            onlineVideoView.setVideoScaleType(k1.COVER);
            onlineVideoView.setVideoCallback(new y0(i16, onlineVideoView, this));
            Integer num = (Integer) this.f417535c.get(Integer.valueOf(i16));
            if (num == null) {
                num = 0;
            }
            this.f417534b.h(onlineVideoView, b0Var, b0Var.f307994d, b0Var.f307991a.f408099d, num.intValue());
        }
        SnsMethodCalculate.markEndTimeMs("startPlay", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
    }

    public final void c() {
        SnsMethodCalculate.markStartTimeMs("stopAll", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
        m2.e("AdLookbookVideoManager", "stopAll", null);
        try {
            this.f417536d.removeCallbacksAndMessages(null);
            this.f417534b.i();
        } catch (Throwable th6) {
            m2.e("AdLookbookVideoManager", "stopAll, exp=" + th6, null);
            pw3.p.c("AdLookbookVideoHelper stopAll", th6);
        }
        SnsMethodCalculate.markEndTimeMs("stopAll", "com.tencent.mm.plugin.sns.ad.timeline.item.lookbookcard.AdLookbookVideoManager");
    }
}
