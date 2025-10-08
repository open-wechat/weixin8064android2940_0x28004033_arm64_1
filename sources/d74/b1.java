package d74;

import android.view.Surface;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.s3;
import com.tencent.mm.pluginsdk.ui.tools.t3;
import com.tencent.mm.pluginsdk.ui.tools.v3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes4.dex */
public final class b1 implements ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnSeekCompleteListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerVideoView f208572d;

    public b1(ThumbPlayerVideoView thumbPlayerVideoView) {
        this.f208572d = thumbPlayerVideoView;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer player) {
        kotlin.jvm.internal.o.g(player, "player");
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        m2.j(thumbPlayerVideoView.f164601h, "onCompletion", null);
        thumbPlayerVideoView.q();
        for (c74.d report : thumbPlayerVideoView.f164600J) {
            kotlin.jvm.internal.o.g(report, "$this$report");
            report.d();
        }
        r3 r3Var = thumbPlayerVideoView.f164607q.f208638d;
        if (r3Var != null) {
            r3Var.onCompletion();
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        m2.e(thumbPlayerVideoView.f164601h, "onError: type=" + i16 + ", code=" + i17 + ", " + j16 + ", " + j17, null);
        thumbPlayerVideoView.n(new w0(i17));
        thumbPlayerVideoView.m();
        r3 r3Var = thumbPlayerVideoView.f164607q.f208638d;
        if (r3Var != null) {
            r3Var.onError(i17, i16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        if (i16 == 3) {
            s3 s3Var = thumbPlayerVideoView.f164607q.f208635a;
            if (s3Var != null) {
                s3Var.k(3, 0);
            }
        } else if (i16 == 150) {
            m2.j(thumbPlayerVideoView.f164601h, "loop start", null);
            u0 loopStartCallback = thumbPlayerVideoView.getLoopStartCallback();
            if (loopStartCallback != null) {
                loopStartCallback.a();
            }
        } else if (i16 == 1006) {
            m2.j(thumbPlayerVideoView.f164601h, "download progress updated", null);
        } else if (i16 == 1014) {
            m2.j(thumbPlayerVideoView.f164601h, "player stopped", null);
        } else if (i16 == 105) {
            m2.j(thumbPlayerVideoView.f164601h, "first audio frame rendered", null);
        } else if (i16 == 106) {
            m2.j(thumbPlayerVideoView.f164601h, "first video frame rendered", null);
            t0 t0Var = thumbPlayerVideoView.f164607q;
            v3 v3Var = t0Var.f208636b;
            if (v3Var != null) {
                m2.j(thumbPlayerVideoView.f164601h, "notify onTextureUpdate", null);
                v3Var.q();
                t0Var.f208636b = null;
            }
            if (!thumbPlayerVideoView.f164609s) {
                thumbPlayerVideoView.f164609s = true;
                Iterator it = thumbPlayerVideoView.f164600J.iterator();
                while (it.hasNext()) {
                    c74.d report = (c74.d) it.next();
                    kotlin.jvm.internal.o.g(report, "$this$report");
                    report.w();
                }
            }
            thumbPlayerVideoView.p();
        } else if (i16 == 200) {
            long j18 = thumbPlayerVideoView.f164610t;
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j18;
            boolean z17 = jCurrentTimeMillis <= 300;
            String str = thumbPlayerVideoView.f164601h;
            if (z17) {
                x0 x0Var = new x0(thumbPlayerVideoView);
                thumbPlayerVideoView.f164615y = x0Var;
                thumbPlayerVideoView.postDelayed(x0Var, 300 - jCurrentTimeMillis);
            } else {
                s3 s3Var2 = thumbPlayerVideoView.f164607q.f208635a;
                if (s3Var2 != null) {
                    s3Var2.k(701, 0);
                }
            }
            for (c74.d report2 : thumbPlayerVideoView.f164600J) {
                kotlin.jvm.internal.o.g(report2, "$this$report");
                report2.h();
            }
        } else if (i16 != 201) {
            m2.j(thumbPlayerVideoView.f164601h, "unhandled event: what=" + i16 + ", (" + j16 + ", " + j17 + ')', null);
        } else {
            String str2 = thumbPlayerVideoView.f164601h;
            Objects.toString(thumbPlayerVideoView.f164615y);
            Runnable runnable = thumbPlayerVideoView.f164615y;
            if (runnable != null) {
                thumbPlayerVideoView.removeCallbacks(runnable);
                thumbPlayerVideoView.f164615y = null;
            } else {
                s3 s3Var3 = thumbPlayerVideoView.f164607q.f208635a;
                if (s3Var3 != null) {
                    s3Var3.k(702, 0);
                }
            }
            for (c74.d report3 : thumbPlayerVideoView.f164600J) {
                kotlin.jvm.internal.o.g(report3, "$this$report");
                report3.k();
            }
        }
        y0 y0Var = new y0(i16, j16, j17);
        int i17 = ThumbPlayerVideoView.M;
        thumbPlayerVideoView.n(y0Var);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        m2.j(thumbPlayerVideoView.f164601h, "onPrepared", null);
        if (iTPPlayer != null) {
            thumbPlayerVideoView.C = (int) Long.valueOf(iTPPlayer.getPropertyLong(205)).longValue();
        }
        Surface surface = thumbPlayerVideoView.f164608r.f208575e;
        if (surface != null && iTPPlayer != null) {
            iTPPlayer.setSurface(surface, 1);
        }
        r3 r3Var = thumbPlayerVideoView.f164607q.f208638d;
        if (r3Var != null) {
            r3Var.onPrepared();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new a1(thumbPlayerVideoView, iTPPlayer, null), 3, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        m2.j(thumbPlayerVideoView.f164601h, "onSeekComplete: shouldPlay=" + thumbPlayerVideoView.f164604n + ", isPlaying=" + thumbPlayerVideoView.isPlaying(), null);
        if (thumbPlayerVideoView.f164604n) {
            thumbPlayerVideoView.start();
        }
        for (c74.d report : thumbPlayerVideoView.f164600J) {
            kotlin.jvm.internal.o.g(report, "$this$report");
            report.u();
        }
        t3 t3Var = thumbPlayerVideoView.f164607q.f208639e;
        if (t3Var != null) {
            t3Var.r(thumbPlayerVideoView.f164604n);
        }
        thumbPlayerVideoView.f164604n = false;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        m2.j(thumbPlayerVideoView.f164601h, "preState=" + i16 + ", curState=" + i17, null);
        thumbPlayerVideoView.f164611u = i17;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        ThumbPlayerVideoView thumbPlayerVideoView = this.f208572d;
        m2.j(thumbPlayerVideoView.f164601h, "onVideoSizeChanged: " + j16 + " x " + j17, null);
        int i16 = (int) j16;
        int i17 = (int) j17;
        m2.j(thumbPlayerVideoView.f164601h, "setVideoSize: videoWidth=" + thumbPlayerVideoView.f164614x + ", videoHeight=" + thumbPlayerVideoView.f164613w + ", width=" + i16 + ", height=" + i17, null);
        if (thumbPlayerVideoView.f164614x != i16 || thumbPlayerVideoView.f164613w != i17) {
            thumbPlayerVideoView.f164614x = i16;
            thumbPlayerVideoView.f164613w = i17;
            thumbPlayerVideoView.o();
            thumbPlayerVideoView.requestLayout();
        }
        r3 r3Var = thumbPlayerVideoView.f164607q.f208638d;
        if (r3Var != null) {
            r3Var.R4(i16, i17);
        }
    }
}
