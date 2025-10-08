package v93;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.qqmusic.mediaplayer.BaseMediaPlayer;
import com.tencent.qqmusic.mediaplayer.PlayerListenerCallback;
import com.tencent.qqmusic.mediaplayer.util.Logger;

/* loaded from: classes13.dex */
public class a0 implements PlayerListenerCallback {

    /* renamed from: d */
    public yt0.b f380353d = null;

    /* renamed from: e */
    public final /* synthetic */ d0 f380354e;

    public a0(d0 d0Var) {
        this.f380354e = d0Var;
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onBufferingUpdate(BaseMediaPlayer baseMediaPlayer, int i16) {
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onCompletion(BaseMediaPlayer baseMediaPlayer) {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "onCompletion", null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onError(BaseMediaPlayer baseMediaPlayer, int i16, int i17, int i18) {
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        Integer numValueOf3 = Integer.valueOf(i18);
        d0 d0Var = this.f380354e;
        m2.e("MicroMsg.Audio.QQAudioPlayer", "onError what:%d, extra:%d, errCode:%d, audioId:%s", numValueOf, numValueOf2, numValueOf3, d0Var.f380361c);
        if (this.f380353d == null) {
            m2.e("MicroMsg.Audio.QQAudioPlayer", "onError, currentParam is null", null);
            return;
        }
        boolean zS = w4.s(a3.f181960a);
        if (i17 == 80 && zS) {
            m2.e("MicroMsg.Audio.QQAudioPlayer", "connect success, but download is fail!", null);
        }
        int i19 = d0Var.f380371m;
        if (i19 >= 1) {
            m2.e("MicroMsg.Audio.QQAudioPlayer", "errorCount %d", Integer.valueOf(i19));
            return;
        }
        d0Var.f380365g = false;
        d0Var.f380371m = i19 + 1;
        d0Var.f380372n = i17;
        d0Var.f380380v = System.currentTimeMillis();
        d0Var.t(i17);
        if (d0Var.f380361c.equalsIgnoreCase(this.f380353d.f439313a)) {
            d0Var.stopPlay();
            x3.h(new y(this));
        }
        d0Var.l(i17);
        c0 c0Var = d0Var.f380368j;
        if (c0Var != null) {
            c0Var.f380359d = true;
            d0Var.f380368j = null;
        }
        if (i16 == 91 && i17 == 55) {
            m2.j("MicroMsg.Audio.QQAudioPlayer", "unknow format ,delete file", null);
            String str = d0Var.f380370l;
            u2 u2Var = y93.h.f433251a;
            Logger.i("MicroMsg.Music.PieceFileCache", "deleteFileByUrl");
            y93.i.a(pa3.c.d(str));
        }
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onPrepared(BaseMediaPlayer baseMediaPlayer) {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "onPrepared", null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onSeekComplete(BaseMediaPlayer baseMediaPlayer, int i16) {
        this.f380354e.f380378t.post(new x(this, i16));
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onStarted(BaseMediaPlayer baseMediaPlayer) {
        m2.j("MicroMsg.Audio.QQAudioPlayer", "onStarted", null);
    }

    @Override // com.tencent.qqmusic.mediaplayer.PlayerListenerCallback
    public void onStateChanged(BaseMediaPlayer baseMediaPlayer, int i16) {
        this.f380354e.f380378t.post(new z(this, i16));
    }
}
