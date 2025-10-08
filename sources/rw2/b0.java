package rw2;

import android.media.AudioManager;
import android.net.LocalServerSocket;
import bv4.n0;
import com.tencent.mm.plugin.findersdk.receiver.HeadsetReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import pp2.s6;
import qw2.r1;
import qw2.v0;

@cv4.b(dependencies = {j20.x.class})
/* loaded from: classes8.dex */
public class b0 extends bv4.w implements k0, vp2.b {
    public final Runnable A;

    /* renamed from: f, reason: collision with root package name */
    public q3 f350296f;

    /* renamed from: g, reason: collision with root package name */
    public q3 f350297g;

    /* renamed from: h, reason: collision with root package name */
    public LocalServerSocket f350298h;

    /* renamed from: p, reason: collision with root package name */
    public final AudioManager f350303p;

    /* renamed from: q, reason: collision with root package name */
    public final int f350304q;

    /* renamed from: r, reason: collision with root package name */
    public int f350305r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f350306s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f350307t;

    /* renamed from: u, reason: collision with root package name */
    public final a0 f350308u;

    /* renamed from: v, reason: collision with root package name */
    public long f350309v;

    /* renamed from: w, reason: collision with root package name */
    public WeakReference f350310w;

    /* renamed from: x, reason: collision with root package name */
    public String f350311x;

    /* renamed from: y, reason: collision with root package name */
    public final vp2.a f350312y;

    /* renamed from: z, reason: collision with root package name */
    public final v93.b f350313z;

    /* renamed from: d, reason: collision with root package name */
    public rd5.f f350294d = null;

    /* renamed from: e, reason: collision with root package name */
    public ObjectOutputStream f350295e = null;

    /* renamed from: i, reason: collision with root package name */
    public final Map f350299i = new HashMap();

    /* renamed from: m, reason: collision with root package name */
    public final q31.a f350300m = new q31.a();

    /* renamed from: n, reason: collision with root package name */
    public long f350301n = 0;

    /* renamed from: o, reason: collision with root package name */
    public OutputStream f350302o = null;

    public b0() {
        AudioManager audioManager = (AudioManager) a3.f181960a.getSystemService("audio");
        this.f350303p = audioManager;
        this.f350304q = audioManager.getStreamMaxVolume(3);
        this.f350306s = true;
        this.f350307t = true;
        this.f350308u = new a0(this, null);
        this.f350309v = 0L;
        this.f350311x = "MicroMsgGameLiveAudio";
        ((j00.p) ((s6) n0.c(s6.class))).getClass();
        this.f350312y = new HeadsetReceiver();
        this.f350313z = new u(this);
        this.A = new z(this);
    }

    @Override // vp2.b
    public void X3(boolean z16) {
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "onHeadsetStateChange %b", Boolean.valueOf(z16));
        aa(true, z16);
    }

    public void aa(boolean z16, boolean z17) {
        boolean z18 = false;
        if (da()) {
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "switch disabled", null);
            this.f350307t = false;
            sa();
            return;
        }
        if (!z16) {
            z17 = ((HeadsetReceiver) this.f350312y).a();
        }
        boolean z19 = !Boolean.valueOf(((v0) ((r1) n0.c(r1.class))).f340652g).booleanValue();
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "checkDisableMusicCapture headset: %b isMute:%b", Boolean.valueOf(z17), Boolean.valueOf(z19));
        synchronized (this) {
            boolean z26 = this.f350307t;
            if (!z17 && !z19) {
                z18 = true;
            }
            this.f350307t = z18;
            if (z26 == z18) {
                return;
            }
            sa();
        }
    }

    public final boolean da() {
        return ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_finder_live_wagame_disable_mic_capture_music, 0) == 1;
    }

    public synchronized void fa() {
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "pause %b", Boolean.valueOf(this.f350306s));
        if (this.f350306s) {
            return;
        }
        this.f350306s = true;
        sa();
    }

    public synchronized void ga() {
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "resume %b", Boolean.valueOf(this.f350306s));
        if (this.f350306s) {
            this.f350306s = false;
            sa();
        }
    }

    public void ma() {
        Object[] objArr = new Object[1];
        WeakReference weakReference = this.f350310w;
        objArr[0] = weakReference == null ? 0 : weakReference.get();
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "stop appbrand audio, gameLogic: %s", objArr);
        this.f350306s = true;
        this.f350307t = true;
        sa();
        try {
            OutputStream outputStream = this.f350302o;
            if (outputStream != null) {
                outputStream.close();
            }
        } catch (IOException unused) {
        }
        Map map = this.f350299i;
        Iterator it = ((HashMap) map).values().iterator();
        while (it.hasNext()) {
            ((q31.b) it.next()).c();
        }
        ((HashMap) map).clear();
        if (this.f350296f != null) {
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "quit handler", null);
            this.f350296f.getLooper().quit();
            this.f350296f.quit();
        }
        if (this.f350297g != null) {
            m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "quit ipcHandler", null);
            this.f350297g.getLooper().quit();
            this.f350297g.quit();
        }
        if (this.f350298h != null) {
            try {
                this.f350295e.write(1);
                this.f350295e.flush();
                this.f350295e.close();
                this.f350295e = null;
                this.f350298h.close();
            } catch (IOException e16) {
                m2.e("MicroMsg.GameLiveAppbrandAudioMgrService", "close localServerSocket exception", e16);
            }
        }
        rd5.f fVar = this.f350294d;
        if (fVar != null) {
            fVar.shutdownNow();
            this.f350294d = null;
        }
        this.f350298h = null;
        this.f350296f = null;
        this.f350297g = null;
        a3.f181960a.getContentResolver().unregisterContentObserver(this.f350308u);
        if (da()) {
            return;
        }
        ((HeadsetReceiver) this.f350312y).c(a3.f181960a);
    }

    public final void sa() {
        m2.j("MicroMsg.GameLiveAppbrandAudioMgrService", "enabled: %d", Integer.valueOf(1 ^ (this.f350307t ? 1 : 0)));
        boolean z16 = this.f350307t;
        Runnable runnable = this.A;
        if (z16 || this.f350306s) {
            v93.i.s().H();
            WeakReference weakReference = this.f350310w;
            if (weakReference != null && weakReference.get() != null) {
                ((b31.a) ((b31.o) this.f350310w.get())).N0(null);
            }
            q3 q3Var = this.f350296f;
            if (q3Var != null) {
                q3Var.removeCallbacks(runnable);
            }
            ((HashMap) this.f350299i).clear();
            return;
        }
        v93.i iVarS = v93.i.s();
        v93.b bVar = this.f350313z;
        iVarS.P(bVar);
        WeakReference weakReference2 = this.f350310w;
        if (weakReference2 != null && weakReference2.get() != null) {
            ((b31.a) ((b31.o) this.f350310w.get())).N0(bVar);
        }
        q3 q3Var2 = this.f350296f;
        if (q3Var2 != null) {
            q3Var2.post(runnable);
        }
    }
}
