package h90;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.tencent.matrix.lifecycle.supervisor.AppUIForegroundOwner;
import com.tencent.mm.feature.setting.MuteModeService$VolumeBroadcastReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;

@cv4.b
/* loaded from: classes9.dex */
public final class t0 extends bv4.w implements i90.q0 {

    /* renamed from: d, reason: collision with root package name */
    public ho4.j0 f260102d;

    /* renamed from: e, reason: collision with root package name */
    public AudioManager f260103e;

    /* renamed from: f, reason: collision with root package name */
    public final r0 f260104f = new r0(this);

    /* renamed from: g, reason: collision with root package name */
    public MuteModeService$VolumeBroadcastReceiver f260105g;

    public void aa() {
        if (this.f260105g != null) {
            return;
        }
        this.f260105g = new MuteModeService$VolumeBroadcastReceiver(new WeakReference(this));
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            if (eo.h.a(33)) {
                a3.f181960a.registerReceiver(this.f260105g, intentFilter);
            } else {
                a3.f181960a.registerReceiver(this.f260105g, intentFilter, 2);
            }
        } catch (Throwable th6) {
            m2.n("MuteModeService", th6, "initBrightnessObserver", new Object[0]);
        }
    }

    public void da(boolean z16) {
        m2.j("MuteModeService", "releaseAudioFocus audioFocusSession:%s", this.f260102d);
        ho4.j0 j0Var = this.f260102d;
        if (j0Var != null) {
            ((ho4.k0) bv4.n0.c(ho4.k0.class)).nh(j0Var);
        }
        this.f260102d = null;
        if (z16) {
            ga();
        }
    }

    public void fa(boolean z16) {
        m2.j("MuteModeService", "requestAudioFocus audioMgr:%s, audioFocusSession:%s", this.f260103e, this.f260102d);
        if (this.f260102d == null) {
            this.f260102d = ((ho4.k0) bv4.n0.c(ho4.k0.class)).ig(ho4.p.f263807c, null);
        }
        if (z16) {
            sa(0);
            js4.d.m(false);
        }
    }

    public final void ga() {
        if (this.f260103e == null) {
            this.f260103e = (AudioManager) a3.f181960a.getSystemService("audio");
        }
        if (this.f260103e != null) {
            int iR = rg0.j1.u().d().r(y2.USERINFO_SETTING_CARE_MODE_MUTE_VOLUME_INT, 0);
            m2.j("MuteModeService", "releaseAudioFocus beforeVolum:%s", Integer.valueOf(iR));
            sn.a.c(this.f260103e, 3, iR, 1);
        }
    }

    public void ma() {
        if (this.f260103e == null) {
            this.f260103e = (AudioManager) a3.f181960a.getSystemService("audio");
        }
        AudioManager audioManager = this.f260103e;
        if (audioManager != null) {
            kotlin.jvm.internal.o.d(audioManager);
            int streamVolume = audioManager.getStreamVolume(3);
            rg0.j1.u().d().x(y2.USERINFO_SETTING_CARE_MODE_MUTE_VOLUME_INT, Integer.valueOf(streamVolume));
            m2.j("MuteModeService", "save current Volum:%s", Integer.valueOf(streamVolume));
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountInitialized(context);
        m2.j("MuteModeService", "onAccountInitialized", null);
        AppUIForegroundOwner.INSTANCE.addLifecycleCallback(this.f260104f);
        if (js4.d.b() && js4.d.g()) {
            aa();
        }
        if (js4.d.b() && js4.d.g()) {
            fa(false);
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onAccountReleased(context);
        m2.j("MuteModeService", "onAccountReleased", null);
        AppUIForegroundOwner.INSTANCE.removeLifecycleCallback(this.f260104f);
        if (js4.d.b() && js4.d.g()) {
            da(true);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        this.f260103e = (AudioManager) context.getSystemService("audio");
        m2.j("MuteModeService", "onCreate", null);
    }

    public void sa(int i16) {
        if (this.f260103e == null) {
            this.f260103e = (AudioManager) a3.f181960a.getSystemService("audio");
        }
        AudioManager audioManager = this.f260103e;
        if (audioManager != null) {
            sn.a.c(audioManager, 3, i16, 1);
        }
    }

    public void ya() {
        if (this.f260105g != null) {
            try {
                zs4.b.g(new s0(this));
            } catch (Throwable th6) {
                m2.n("MuteModeService", th6, "unregisterContentObserver", new Object[0]);
            }
        }
    }
}
