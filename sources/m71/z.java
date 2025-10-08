package m71;

import android.media.MediaPlayer;

/* loaded from: classes13.dex */
public class z implements MediaPlayer.OnInfoListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f302999a;

    public z(d0 d0Var) {
        this.f302999a = d0Var;
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int i16, int i17) {
        return this.f302999a.F(i16, i17);
    }
}
