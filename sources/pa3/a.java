package pa3;

import android.media.AudioManager;
import ca3.t;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class a implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f326163d;

    public a(b bVar) {
        this.f326163d = bVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i16) {
        m2.j("MicroMsg.Music.MusicAudioFocusHelper", "focus change %d", Integer.valueOf(i16));
        if (i16 == -2 || i16 == -3) {
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "audio focus lossTransient", null);
            if (t.g().a().g()) {
                t.g().a().b();
                return;
            }
            return;
        }
        if (i16 == 1 || i16 == 2 || i16 == 3) {
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "audio focus gain", null);
            if (t.g().a().g()) {
                t.g().a().j(false);
                return;
            }
            return;
        }
        if (i16 == -1) {
            m2.j("MicroMsg.Music.MusicAudioFocusHelper", "audio focus loss, passive pause", null);
            if (t.g().a().g()) {
                t.g().a().b();
                t.g().c();
                t.g().p(600000);
            }
            b bVar = this.f326163d;
            AudioManager audioManager = bVar.f326164a;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(bVar.f326165b);
            }
        }
    }
}
