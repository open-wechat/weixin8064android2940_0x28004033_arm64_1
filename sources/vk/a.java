package vk;

import android.os.Build;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;

/* loaded from: classes13.dex */
public class a implements ho4.f {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f383650d;

    public a(j jVar) {
        this.f383650d = jVar;
    }

    @Override // ho4.f
    public void k(boolean z16) {
        String str;
        String str2;
        Boolean boolValueOf = Boolean.valueOf(z16);
        j jVar = this.f383650d;
        m2.j("MicroMsg.SceneVoicePlayer", "onPause: %b, isPlaying\uff1a%s", boolValueOf, Boolean.valueOf(jVar.b()));
        if (jVar.b()) {
            if (js4.d.b() && js4.d.g() && jVar.f383666g == null) {
                jVar.g(false);
                return;
            }
            if (jVar.f383673n || (str = jVar.f383667h) == null || (str2 = j.f383659q) == null || str.equals(str2)) {
                if (!(((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_target26_voice_focus_shield_sw, 0) == 0)) {
                    m2.j("MicroMsg.SceneVoicePlayer", "no shield", null);
                } else if (z16 && eo.h.c(26)) {
                    m2.j("MicroMsg.SceneVoicePlayer", "focusChange == AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK %s", Integer.valueOf(Build.VERSION.SDK_INT));
                    return;
                }
                m2.j("MicroMsg.SceneVoicePlayer", "real onPause: ", null);
                jVar.c(false);
            }
        }
    }

    @Override // ho4.f
    public void onResume() {
        m2.j("MicroMsg.SceneVoicePlayer", "onResume: audioFocusChange", null);
        this.f383650d.d();
    }

    @Override // ho4.f
    public void onStop() {
        m2.j("MicroMsg.SceneVoicePlayer", "onStop: audioFocusChange", null);
        this.f383650d.g(false);
    }
}
