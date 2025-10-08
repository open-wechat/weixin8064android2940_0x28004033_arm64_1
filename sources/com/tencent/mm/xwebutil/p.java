package com.tencent.mm.xwebutil;

import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public class p implements ITPPlayerListener.IOnPreparedListener, ITPPlayerListener.IOnInfoListener, ITPPlayerListener.IOnStateChangeListener, ITPPlayerListener.IOnCompletionListener, ITPPlayerListener.IOnStopAsyncCompleteListener, ITPPlayerListener.IOnErrorListener {

    /* renamed from: e */
    public final String f201488e;

    /* renamed from: f */
    public final com.tencent.xweb.j f201489f;

    /* renamed from: d */
    public boolean f201487d = false;

    /* renamed from: g */
    public int f201490g = -1;

    public p(String str, com.tencent.xweb.j jVar) {
        this.f201488e = str;
        this.f201489f = jVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnCompletionListener
    public void onCompletion(ITPPlayer iTPPlayer) {
        XWebAudioPlayerProgress xWebAudioPlayerProgressB;
        XWebAudioPlayerProgressBall xWebAudioPlayerProgressBall;
        Runnable runnable;
        try {
            m2.j("XFilesAudioPlayerLogic", "onCompletion", null);
            if (iTPPlayer.getPlayerType() == 1) {
                m2.j("XFilesAudioPlayerLogic", "onCompletion, is sys audio player, try stopAsync", null);
                iTPPlayer.stopAsync();
            }
            if (!q.b(this.f201488e) || (xWebAudioPlayerProgressB = q.f201492a.b()) == null || (xWebAudioPlayerProgressBall = xWebAudioPlayerProgressB.f201435i) == null || (runnable = xWebAudioPlayerProgressB.f201438o) == null) {
                return;
            }
            xWebAudioPlayerProgressBall.postDelayed(runnable, 5L);
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "onCompletion error: " + th6.getMessage(), null);
            q.d("onCompletion error ", th6);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        m2.e("XFilesAudioPlayerLogic", "onError, errorType = %d, errorCode = %d, arg1 = %d, arg2 = %d", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Long.valueOf(j17));
        if (!q.b(this.f201488e)) {
            m2.e("XFilesAudioPlayerLogic", "onError, sCurrentParams invalid", null);
        } else {
            r rVar = q.f201492a;
            q.c(rVar.f201499e, rVar.f201507m, i17, rVar.a(), this.f201489f);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnInfoListener
    public void onInfo(ITPPlayer iTPPlayer, int i16, long j16, long j17, Object obj) {
        m2.j("XFilesAudioPlayerLogic", "onInfo what = %d, arg1 = %d, arg2 = %d", Integer.valueOf(i16), Long.valueOf(j16), Long.valueOf(j17));
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnPreparedListener
    public void onPrepared(ITPPlayer iTPPlayer) {
        try {
            m2.j("XFilesAudioPlayerLogic", "onPrepared", null);
            if (!q.b(this.f201488e)) {
                m2.e("XFilesAudioPlayerLogic", "onPrepared, sCurrentParams invalid", null);
                return;
            }
            XWebAudioPlayerProgress xWebAudioPlayerProgressB = q.f201492a.b();
            if (xWebAudioPlayerProgressB != null) {
                xWebAudioPlayerProgressB.setTotalTime(iTPPlayer.getDurationMs());
            }
            int i16 = this.f201490g;
            if (i16 > 0 && i16 <= iTPPlayer.getDurationMs()) {
                m2.j("XFilesAudioPlayerLogic", "onPrepared, seek to " + this.f201490g, null);
                iTPPlayer.seekTo(this.f201490g);
            }
            iTPPlayer.start();
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "onPrepared error: " + th6.getMessage(), null);
            q.d("onPrepared error ", th6);
            r rVar = q.f201492a;
            q.c(rVar.f201499e, rVar.f201507m, -10, rVar.a(), this.f201489f);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStateChangeListener
    public void onStateChange(int i16, int i17) {
        try {
            m2.j("XFilesAudioPlayerLogic", "onStateChange from %d to %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (!q.b(this.f201488e)) {
                m2.e("XFilesAudioPlayerLogic", "onStateChange, sCurrentParams invalid", null);
                return;
            }
            MMActivity mMActivityA = q.f201492a.a();
            if (mMActivityA != null && !mMActivityA.isFinishing()) {
                XWebAudioPlayerProgress xWebAudioPlayerProgressB = q.f201492a.b();
                if (xWebAudioPlayerProgressB == null) {
                    m2.e("XFilesAudioPlayerLogic", "onStateChange, progressBarInParams invalid", null);
                    return;
                }
                r rVar = q.f201492a;
                eo.e eVar = rVar.f201504j;
                if (eVar == null) {
                    m2.e("XFilesAudioPlayerLogic", "onStateChange, audioFocusHelper invalid", null);
                    return;
                }
                WeakReference weakReference = rVar.f201496b;
                WeImageView weImageView = weakReference == null ? null : (WeImageView) weakReference.get();
                if (weImageView == null) {
                    m2.e("XFilesAudioPlayerLogic", "onStateChange, playBtn invalid", null);
                    return;
                }
                if (i17 != 5) {
                    eVar.a();
                    if (xWebAudioPlayerProgressB.f201437n != null) {
                        m2.j("XFilesAudioPlayerProgress", "stopTimer", null);
                        xWebAudioPlayerProgressB.f201437n.cancel(false);
                        xWebAudioPlayerProgressB.f201437n = null;
                    }
                    Drawable drawable = mMActivityA.getDrawable(R.raw.icons_filled_play);
                    gk.f(drawable, -1);
                    weImageView.setImageDrawable(drawable);
                    return;
                }
                eVar.b();
                if (xWebAudioPlayerProgressB.f201437n == null) {
                    m2.j("XFilesAudioPlayerProgress", "startTimer", null);
                    xWebAudioPlayerProgressB.f201437n = ((rd5.t0) rd5.t0.f344539d).d(new t(xWebAudioPlayerProgressB), 5L, 250L);
                }
                Drawable drawable2 = mMActivityA.getDrawable(R.raw.icons_filled_pause);
                gk.f(drawable2, -1);
                weImageView.setImageDrawable(drawable2);
                if (this.f201487d) {
                    return;
                }
                m2.j("XFilesAudioPlayerLogic", "onStateChange, first start state", null);
                this.f201487d = true;
                weImageView.postDelayed(new o(this), 2000L);
                return;
            }
            m2.e("XFilesAudioPlayerLogic", "onStateChange, activity invalid, try finishCurrentPlay", null);
            r rVar2 = q.f201492a;
            if (rVar2 == null) {
                return;
            }
            q.a(rVar2.f201500f, rVar2.f201498d);
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "onStateChange error: " + th6.getMessage(), null);
            q.d("onStateChange error ", th6);
        }
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnStopAsyncCompleteListener
    public void onStopAsyncComplete(ITPPlayer iTPPlayer) {
        XWebAudioPlayerProgress xWebAudioPlayerProgressB;
        XWebAudioPlayerProgressBall xWebAudioPlayerProgressBall;
        Runnable runnable;
        try {
            m2.j("XFilesAudioPlayerLogic", "onStopAsyncComplete", null);
            if (!q.b(this.f201488e) || (xWebAudioPlayerProgressB = q.f201492a.b()) == null || (xWebAudioPlayerProgressBall = xWebAudioPlayerProgressB.f201435i) == null || (runnable = xWebAudioPlayerProgressB.f201438o) == null) {
                return;
            }
            xWebAudioPlayerProgressBall.postDelayed(runnable, 5L);
        } catch (Throwable th6) {
            m2.e("XFilesAudioPlayerLogic", "onStopAsyncComplete error: " + th6.getMessage(), null);
            q.d("onStopAsyncComplete error ", th6);
        }
    }
}
