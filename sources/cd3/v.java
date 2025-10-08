package cd3;

import android.media.AudioManager;
import com.tencent.mm.plugin.normsg.api.AudioModeStatus;

/* loaded from: classes11.dex */
public class v implements AudioManager.OnModeChangedListener {

    /* renamed from: a */
    public final /* synthetic */ w f23133a;

    public v(w wVar) {
        this.f23133a = wVar;
    }

    @Override // android.media.AudioManager.OnModeChangedListener
    public void onModeChanged(int i16) {
        AudioModeStatus audioModeStatus;
        AudioModeStatus audioModeStatus2 = this.f23133a.f23136d;
        synchronized (audioModeStatus2) {
            audioModeStatus2.f143574f = audioModeStatus2.f143572d;
            audioModeStatus2.f143575g = audioModeStatus2.f143573e;
            audioModeStatus2.f143572d = i16;
            audioModeStatus2.f143573e = System.currentTimeMillis() / 1000;
        }
        yo3.l lVar = yo3.l.INSTANCE;
        AudioModeStatus audioModeStatus3 = this.f23133a.f23136d;
        synchronized (audioModeStatus3) {
            audioModeStatus = new AudioModeStatus();
            audioModeStatus.f143572d = audioModeStatus3.f143572d;
            audioModeStatus.f143573e = audioModeStatus3.f143573e;
            audioModeStatus.f143574f = audioModeStatus3.f143574f;
            audioModeStatus.f143575g = audioModeStatus3.f143575g;
        }
        lVar.Z6(540999712, audioModeStatus);
    }
}
