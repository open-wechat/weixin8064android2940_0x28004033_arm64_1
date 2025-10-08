package q31;

import android.media.AudioManager;
import b31.o;
import com.tencent.mm.plugin.ap.WVAPJNI;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import rd5.t0;
import v93.i;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a */
    public final String f332863a;

    /* renamed from: b */
    public final Map f332864b = new HashMap();

    /* renamed from: c */
    public final a f332865c = new a();

    /* renamed from: d */
    public final AudioManager f332866d;

    /* renamed from: e */
    public final int f332867e;

    /* renamed from: f */
    public int f332868f;

    /* renamed from: g */
    public final e f332869g;

    /* renamed from: h */
    public final v93.b f332870h;

    /* renamed from: i */
    public long f332871i;

    /* renamed from: j */
    public final Runnable f332872j;

    /* renamed from: k */
    public wk.c f332873k;

    /* renamed from: l */
    public final WeakReference f332874l;

    /* renamed from: m */
    public boolean f332875m;

    /* renamed from: n */
    public boolean f332876n;

    public f(t8 t8Var) {
        AudioManager audioManager = (AudioManager) a3.f181960a.getSystemService("audio");
        this.f332866d = audioManager;
        this.f332867e = audioManager.getStreamMaxVolume(3);
        this.f332869g = new e(this, null);
        this.f332870h = new c(this);
        this.f332871i = 0L;
        this.f332872j = new d(this);
        this.f332875m = true;
        this.f332876n = true;
        m2.j("MicroMsg.GameRecordAudioLogic", "game record audio: create audio logic", null);
        this.f332863a = "MicroMsg.GameRecordAudioLogic" + hashCode();
        this.f332874l = new WeakReference((o) t8Var.l0().P0(o.class));
    }

    public final synchronized boolean a() {
        return this.f332876n;
    }

    public final synchronized boolean b() {
        return this.f332875m;
    }

    public void c() {
        m2.j("MicroMsg.GameRecordAudioLogic", "pause, mIsPaused: " + a(), null);
        if (a()) {
            return;
        }
        synchronized (this) {
            this.f332876n = true;
        }
        i.s().H();
        if (this.f332874l.get() != null) {
            ((b31.a) ((o) this.f332874l.get())).N0(null);
        }
        ((t0) t0.f344539d).A(this.f332863a);
    }

    public void d() {
        m2.j("MicroMsg.GameRecordAudioLogic", "resume, mIsPaused: " + a(), null);
        if (a()) {
            synchronized (this) {
                this.f332876n = false;
            }
            i.s().P(this.f332870h);
            if (this.f332874l.get() != null) {
                ((b31.a) ((o) this.f332874l.get())).N0(this.f332870h);
            }
            this.f332871i = 0L;
            ((t0) t0.f344539d).h(this.f332872j, this.f332863a);
        }
    }

    public void e() {
        m2.j("MicroMsg.GameRecordAudioLogic", "stop, mIsStopped: " + b(), null);
        if (b()) {
            return;
        }
        synchronized (this) {
            this.f332875m = true;
        }
        a3.f181960a.getContentResolver().unregisterContentObserver(this.f332869g);
        c();
        Iterator it = ((HashMap) this.f332864b).values().iterator();
        while (it.hasNext()) {
            ((b) it.next()).c();
        }
        ((HashMap) this.f332864b).clear();
        a aVar = this.f332865c;
        synchronized (aVar) {
            try {
                try {
                    WVAPJNI.nativeMixerUninit(aVar.f332828b);
                } catch (Exception e16) {
                    m2.e("MicroMsg.GameLiveAudioMixer", "[hilive] nativeMixerUninit Exception " + e16.getMessage(), null);
                } catch (UnsatisfiedLinkError e17) {
                    m2.e("MicroMsg.GameLiveAudioMixer", "[hilive] nativeMixerUninit UnsatisfiedLinkError " + e17.getMessage(), null);
                }
            } finally {
            }
        }
    }
}
