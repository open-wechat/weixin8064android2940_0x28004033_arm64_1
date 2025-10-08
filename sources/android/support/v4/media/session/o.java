package android.support.v4.media.session;

import android.content.Intent;
import android.media.session.MediaSession;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import v4.o0;

/* loaded from: classes11.dex */
public abstract class o {

    /* renamed from: c */
    public boolean f4845c;

    /* renamed from: e */
    public m f4847e;

    /* renamed from: a */
    public final Object f4843a = new Object();

    /* renamed from: b */
    public final MediaSession.Callback f4844b = new n(this);

    /* renamed from: d */
    public WeakReference f4846d = new WeakReference(null);

    public void a(p pVar, Handler handler) {
        if (this.f4845c) {
            this.f4845c = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackStateCompatR = pVar.r();
            long j16 = playbackStateCompatR == null ? 0L : playbackStateCompatR.f4811h;
            boolean z16 = playbackStateCompatR != null && playbackStateCompatR.f4807d == 3;
            boolean z17 = (516 & j16) != 0;
            boolean z18 = (j16 & 514) != 0;
            if (z16 && z18) {
                c();
            } else {
                if (z16 || !z17) {
                    return;
                }
                d();
            }
        }
    }

    public boolean b(Intent intent) {
        p pVar;
        m mVar;
        KeyEvent keyEvent;
        if (Build.VERSION.SDK_INT >= 27) {
            return false;
        }
        synchronized (this.f4843a) {
            pVar = (p) this.f4846d.get();
            mVar = this.f4847e;
        }
        if (pVar == null || mVar == null || (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) == null || keyEvent.getAction() != 0) {
            return false;
        }
        o0 o0VarD = pVar.d();
        int keyCode = keyEvent.getKeyCode();
        if (keyCode != 79 && keyCode != 85) {
            a(pVar, mVar);
            return false;
        }
        if (keyEvent.getRepeatCount() != 0) {
            a(pVar, mVar);
        } else if (this.f4845c) {
            mVar.removeMessages(1);
            this.f4845c = false;
            PlaybackStateCompat playbackStateCompatR = pVar.r();
            if (((playbackStateCompatR == null ? 0L : playbackStateCompatR.f4811h) & 32) != 0) {
                g();
            }
        } else {
            this.f4845c = true;
            mVar.sendMessageDelayed(mVar.obtainMessage(1, o0VarD), ViewConfiguration.getDoubleTapTimeout());
        }
        return true;
    }

    public void c() {
    }

    public void d() {
    }

    public void e(String str, Bundle bundle) {
    }

    public void f(long j16) {
    }

    public void g() {
    }

    public void h() {
    }

    public void i() {
    }

    public void j(p pVar, Handler handler) {
        synchronized (this.f4843a) {
            this.f4846d = new WeakReference(pVar);
            m mVar = this.f4847e;
            m mVar2 = null;
            if (mVar != null) {
                mVar.removeCallbacksAndMessages(null);
            }
            if (pVar != null && handler != null) {
                mVar2 = new m(this, handler.getLooper());
            }
            this.f4847e = mVar2;
        }
    }
}
