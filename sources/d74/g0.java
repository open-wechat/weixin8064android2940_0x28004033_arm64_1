package d74;

import android.view.Surface;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerSurfaceView;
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
public final class g0 implements ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnErrorListener, ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnSeekCompleteListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnVideoSizeChangedListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerSurfaceView f208592d;

    public g0(ThumbPlayerSurfaceView thumbPlayerSurfaceView) {
        this.f208592d = thumbPlayerSurfaceView;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer player) {
        kotlin.jvm.internal.o.g(player, "player");
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        m2.j(thumbPlayerSurfaceView.f164580d, "onCompletion", null);
        thumbPlayerSurfaceView.n();
        for (c74.d report : thumbPlayerSurfaceView.E) {
            kotlin.jvm.internal.o.g(report, "$this$report");
            report.d();
        }
        r3 r3Var = thumbPlayerSurfaceView.f164586m.f208643c;
        if (r3Var != null) {
            r3Var.onCompletion();
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        m2.e(thumbPlayerSurfaceView.f164580d, "onError: type=" + i16 + ", code=" + i17 + ", " + j16 + ", " + j17, null);
        thumbPlayerSurfaceView.k(new a0(i17));
        thumbPlayerSurfaceView.j();
        r3 r3Var = thumbPlayerSurfaceView.f164586m.f208643c;
        if (r3Var != null) {
            r3Var.onError(i17, i16);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        if (i16 == 3) {
            s3 s3Var = thumbPlayerSurfaceView.f164586m.f208641a;
            if (s3Var != null) {
                s3Var.k(3, 0);
            }
        } else if (i16 == 108) {
            thumbPlayerSurfaceView.post(new c0(thumbPlayerSurfaceView));
        } else if (i16 == 150) {
            m2.j(thumbPlayerSurfaceView.f164580d, "loop start", null);
            thumbPlayerSurfaceView.getLoopStartCallback();
        } else if (i16 == 1006) {
            m2.j(thumbPlayerSurfaceView.f164580d, "download progress updated", null);
        } else if (i16 == 1014) {
            m2.j(thumbPlayerSurfaceView.f164580d, "player stopped", null);
        } else if (i16 == 105) {
            m2.j(thumbPlayerSurfaceView.f164580d, "first audio frame rendered", null);
        } else if (i16 == 106) {
            m2.j(thumbPlayerSurfaceView.f164580d, "first video frame rendered", null);
            x xVar = thumbPlayerSurfaceView.f164586m;
            v3 v3Var = xVar.f208642b;
            if (v3Var != null) {
                m2.j(thumbPlayerSurfaceView.f164580d, "notify onTextureUpdate", null);
                v3Var.q();
                xVar.f208642b = null;
            }
            if (!thumbPlayerSurfaceView.f164588o) {
                thumbPlayerSurfaceView.f164588o = true;
                Iterator it = thumbPlayerSurfaceView.E.iterator();
                while (it.hasNext()) {
                    c74.d report = (c74.d) it.next();
                    kotlin.jvm.internal.o.g(report, "$this$report");
                    report.w();
                }
            }
            thumbPlayerSurfaceView.m();
        } else if (i16 == 200) {
            long j18 = thumbPlayerSurfaceView.f164589p;
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis() - j18;
            boolean z17 = jCurrentTimeMillis <= 300;
            String str = thumbPlayerSurfaceView.f164580d;
            if (z17) {
                b0 b0Var = new b0(thumbPlayerSurfaceView);
                thumbPlayerSurfaceView.f164597x = b0Var;
                thumbPlayerSurfaceView.postDelayed(b0Var, 300 - jCurrentTimeMillis);
            } else {
                s3 s3Var2 = thumbPlayerSurfaceView.f164586m.f208641a;
                if (s3Var2 != null) {
                    s3Var2.k(701, 0);
                }
            }
            for (c74.d report2 : thumbPlayerSurfaceView.E) {
                kotlin.jvm.internal.o.g(report2, "$this$report");
                report2.h();
            }
        } else if (i16 != 201) {
            m2.j(thumbPlayerSurfaceView.f164580d, "unhandled event: what=" + i16 + ", (" + j16 + ", " + j17 + ')', null);
        } else {
            String str2 = thumbPlayerSurfaceView.f164580d;
            Objects.toString(thumbPlayerSurfaceView.f164597x);
            Runnable runnable = thumbPlayerSurfaceView.f164597x;
            if (runnable != null) {
                thumbPlayerSurfaceView.removeCallbacks(runnable);
                thumbPlayerSurfaceView.f164597x = null;
            } else {
                s3 s3Var3 = thumbPlayerSurfaceView.f164586m.f208641a;
                if (s3Var3 != null) {
                    s3Var3.k(702, 0);
                }
            }
            for (c74.d report3 : thumbPlayerSurfaceView.E) {
                kotlin.jvm.internal.o.g(report3, "$this$report");
                report3.k();
            }
        }
        d0 d0Var = new d0(i16, j16, j17);
        int i17 = ThumbPlayerSurfaceView.G;
        thumbPlayerSurfaceView.k(d0Var);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        m2.j(thumbPlayerSurfaceView.f164580d, "onPrepared", null);
        a74.h hVar = thumbPlayerSurfaceView.f164590q;
        hVar.getClass();
        String logTag = thumbPlayerSurfaceView.f164580d;
        kotlin.jvm.internal.o.g(logTag, "logTag");
        hVar.f1493f = true;
        hVar.f1489b = logTag.concat(".MMSurfaceViewSwitchHelper");
        if (iTPPlayer != null) {
            Long.valueOf(iTPPlayer.getPropertyLong(205)).longValue();
        }
        Surface surface = thumbPlayerSurfaceView.f164587n.f208596e;
        if (surface != null && iTPPlayer != null) {
            iTPPlayer.setSurface(surface, 2);
        }
        hVar.e(thumbPlayerSurfaceView.f164591r);
        r3 r3Var = thumbPlayerSurfaceView.f164586m.f208643c;
        if (r3Var != null) {
            r3Var.onPrepared();
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new f0(iTPPlayer, thumbPlayerSurfaceView, null), 3, null);
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnSeekCompleteListener
    public void onSeekComplete(ITPPlayer iTPPlayer) {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        m2.j(thumbPlayerSurfaceView.f164580d, "onSeekComplete: shouldPlay=" + thumbPlayerSurfaceView.f164583g + ", isPlaying=" + thumbPlayerSurfaceView.isPlaying(), null);
        if (thumbPlayerSurfaceView.f164583g) {
            thumbPlayerSurfaceView.start();
        }
        for (c74.d report : thumbPlayerSurfaceView.E) {
            kotlin.jvm.internal.o.g(report, "$this$report");
            report.u();
        }
        t3 t3Var = thumbPlayerSurfaceView.f164586m.f208644d;
        if (t3Var != null) {
            t3Var.r(thumbPlayerSurfaceView.f164583g);
        }
        thumbPlayerSurfaceView.f164583g = false;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        m2.j(thumbPlayerSurfaceView.f164580d, "preState=" + i16 + ", curState=" + i17, null);
        thumbPlayerSurfaceView.f164593t = i17;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnVideoSizeChangedListener
    public void onVideoSizeChanged(ITPPlayer iTPPlayer, long j16, long j17) {
        ThumbPlayerSurfaceView thumbPlayerSurfaceView = this.f208592d;
        m2.j(thumbPlayerSurfaceView.f164580d, "onVideoSizeChanged: " + j16 + " x " + j17, null);
        int i16 = (int) j16;
        int i17 = (int) j17;
        m2.j(thumbPlayerSurfaceView.f164580d, "setVideoSize: videoWidth=" + thumbPlayerSurfaceView.f164596w + ", videoHeight=" + thumbPlayerSurfaceView.f164595v + ", width=" + i16 + ", height=" + i17, null);
        if (thumbPlayerSurfaceView.f164596w != i16 || thumbPlayerSurfaceView.f164595v != i17) {
            thumbPlayerSurfaceView.f164596w = i16;
            thumbPlayerSurfaceView.f164595v = i17;
            thumbPlayerSurfaceView.l();
            thumbPlayerSurfaceView.f164591r.a(thumbPlayerSurfaceView.f164596w, thumbPlayerSurfaceView.f164595v);
        }
        r3 r3Var = thumbPlayerSurfaceView.f164586m.f208643c;
        if (r3Var != null) {
            r3Var.R4(i16, i17);
        }
    }
}
