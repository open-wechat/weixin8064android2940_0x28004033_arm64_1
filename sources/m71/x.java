package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class x implements MediaPlayer.OnVideoSizeChangedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302997a;

    public x(d0 d0Var) {
        this.f302997a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i16, int i17) {
        this.f302997a.I(i16, i17);
    }
}
