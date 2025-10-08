package x93;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f421611d;

    public b(a aVar) {
        this.f421611d = aVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i16) {
        m2.j("MicroMsg.Music.MusicAudioFocusHelper", "focus change %d", Integer.valueOf(i16));
        if (i16 == -2 || i16 == -3) {
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "audio focus lossTransient", null);
            return;
        }
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "audio focus gain", null);
            return;
        }
        if (i16 == -1) {
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "audio focus loss, passive pause", null);
            a aVar = this.f421611d;
            if (aVar.f421608a.b() != null) {
                ((AudioManager) aVar.f421608a.b()).abandonAudioFocus(aVar.f421610c);
            }
            aVar.f421609b = false;
        }
    }
}
