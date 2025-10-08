package be3;

import android.media.MediaPlayer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.VideoView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes12.dex */
public final class e implements MediaPlayer.OnInfoListener {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.c0 f14726a;

    /* renamed from: b */
    public final /* synthetic */ f f14727b;

    /* renamed from: c */
    public final /* synthetic */ long f14728c;

    /* renamed from: d */
    public final /* synthetic */ VideoView f14729d;

    public e(kotlin.jvm.internal.c0 c0Var, f fVar, long j16, VideoView videoView) {
        this.f14726a = c0Var;
        this.f14727b = fVar;
        this.f14728c = j16;
        this.f14729d = videoView;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i16, int i17) {
        if (i16 == 3) {
            kotlin.jvm.internal.c0 c0Var = this.f14726a;
            if (!c0Var.f292771d) {
                c0Var.f292771d = true;
                boolean z16 = x8.f182599a;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f14728c;
                f fVar = this.f14727b;
                fVar.f14739v = jCurrentTimeMillis;
                m2.j("MicroMsg.PalmGuideDialog", "[setVideoAndPlay] MEDIA_INFO_VIDEO_RENDERING_START, dialogVideoLoadCost:" + fVar.f14739v, null);
                this.f14729d.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                ImageView imageView = fVar.f14735r;
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            }
        }
        return true;
    }
}
