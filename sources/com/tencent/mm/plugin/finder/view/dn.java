package com.tencent.mm.plugin.finder.view;

import android.app.Activity;
import android.content.Context;
import android.widget.SeekBar;
import com.tencent.mm.plugin.finder.video.FinderHorizontalLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class dn implements xm2.x3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124066a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f124067b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderHorizontalLongVideoPlayerSeekBar f124068c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f124069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f124070e;

    public dn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout, FinderThumbPlayerProxy finderThumbPlayerProxy, FinderHorizontalLongVideoPlayerSeekBar finderHorizontalLongVideoPlayerSeekBar, FinderVideoLayout finderVideoLayout, c75.s0 s0Var) {
        this.f124066a = horizontalVideoPreviewLayout;
        this.f124067b = finderThumbPlayerProxy;
        this.f124068c = finderHorizontalLongVideoPlayerSeekBar;
        this.f124069d = finderVideoLayout;
        this.f124070e = s0Var;
    }

    @Override // xm2.x3
    public void a(int i16) {
        e32.e1 bulletLifecycle = this.f124069d.getBulletLifecycle();
        if (bulletLifecycle != null) {
            bulletLifecycle.a(i16);
        }
    }

    @Override // xm2.x3
    public void b(float f16) {
    }

    @Override // xm2.x3
    public void c(long j16) {
        int i16 = (int) (j16 / 1000);
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f124066a;
        FinderThumbPlayerProxy videoView = this.f124067b;
        horizontalVideoPreviewLayout.m(videoView, i16);
        horizontalVideoPreviewLayout.getClass();
        kotlin.jvm.internal.o.g(videoView, "videoView");
        int videoDuration = videoView.getVideoDuration();
        horizontalVideoPreviewLayout.getLongVideoSeekBarLayout().getLastTimeTv().setText(md2.j4.f304079a.l(a4.a.b(videoDuration - i16, 0, videoDuration)));
        if (videoView.isPlaying()) {
            this.f124068c.setIsPlay(true);
            Context context = horizontalVideoPreviewLayout.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                activity.getWindow().getDecorView().setSystemUiVisibility(activity.getWindow().getDecorView().getSystemUiVisibility() | 4);
            }
        }
        long videoDurationMs = videoView.getVideoDurationMs();
        SeekBar seekBar = horizontalVideoPreviewLayout.L;
        if (seekBar != null) {
            seekBar.setProgress((int) (seekBar.getMax() * Math.min(1.0f, j16 / videoDurationMs)));
        }
    }

    @Override // xm2.x3
    public void d() {
    }

    @Override // xm2.x3
    public void e(boolean z16) {
        this.f124066a.setKeepScreenOn(z16);
        this.f124067b.setVideoViewFocused(z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004b  */
    @Override // xm2.x3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onVideoEnded() {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.view.HorizontalVideoPreviewLayout r0 = r7.f124066a
            r1 = 0
            r0.t(r1)
            c75.s0 r2 = r7.f124070e
            java.lang.Object r2 = r2.f20435i
            boolean r3 = r2 instanceof sf2.r1
            if (r3 == 0) goto L11
            sf2.r1 r2 = (sf2.r1) r2
            goto L12
        L11:
            r2 = 0
        L12:
            android.content.Context r3 = r0.getContext()
            java.lang.String r4 = "getContext(...)"
            kotlin.jvm.internal.o.f(r3, r4)
            d05.z r4 = d05.z.f207384a
            boolean r5 = r3 instanceof androidx.appcompat.app.AppCompatActivity
            if (r5 == 0) goto L5b
            androidx.appcompat.app.AppCompatActivity r3 = (androidx.appcompat.app.AppCompatActivity) r3
            d05.v r3 = r4.a(r3)
            java.lang.Class<com.tencent.mm.plugin.finder.viewmodel.component.yq> r4 = com.tencent.mm.plugin.finder.viewmodel.component.yq.class
            d05.b0 r3 = r3.e(r4)
            com.tencent.mm.plugin.finder.viewmodel.component.yq r3 = (com.tencent.mm.plugin.finder.viewmodel.component.yq) r3
            if (r3 == 0) goto L4c
            r4 = 1
            com.tencent.mm.plugin.finder.feed.zk r3 = r3.f128411d
            if (r2 != 0) goto L3a
            r3.getClass()
            goto L48
        L3a:
            com.tencent.mm.plugin.finder.feed.model.fa r3 = r3.f105447s
            long r5 = r2.getItemId()
            com.tencent.mm.protocal.protobuf.FinderObject r2 = r3.c(r5)
            if (r2 == 0) goto L48
            r2 = r4
            goto L49
        L48:
            r2 = r1
        L49:
            if (r2 != r4) goto L4c
            r1 = r4
        L4c:
            if (r1 != 0) goto L51
            r0.o()
        L51:
            com.tencent.mm.plugin.finder.view.HorizontalVideoSeekBarLayout r0 = r0.getLongVideoSeekBarLayout()
            r1 = 8
            r0.setVisibility(r1)
            return
        L5b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.dn.onVideoEnded():void");
    }
}
