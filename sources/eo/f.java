package eo;

import android.media.AudioManager;

/* loaded from: classes13.dex */
public class f implements AudioManager.OnAudioFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ g f222306d;

    public f(g gVar) {
        this.f222306d = gVar;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i16) {
        g gVar = this.f222306d;
        if (gVar.f222309c != null) {
            gVar.f222309c.onChange(i16);
        }
    }
}
