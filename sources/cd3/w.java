package cd3;

import android.media.AudioManager;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes11.dex */
public enum w {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public final AudioModeStatus f23136d = AudioModeStatus.a();

    w() {
    }

    public final void h() {
        try {
            ((AudioManager) a3.f181960a.getSystemService("audio")).addOnModeChangedListener(((t0) t0.f344539d).o("n_asm_task"), new v(this));
        } catch (Throwable th6) {
            m2.e("MicroMsg.ASM", "start asm failed: " + th6, null);
        }
    }
}
