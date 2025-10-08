package dw0;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class c1 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d1 f216564a;

    public c1(d1 d1Var) {
        this.f216564a = d1Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        d1 d1Var = this.f216564a;
        eo.e eVar = d1Var.f216572e;
        if (eVar != null && d1Var.f216574g) {
            eVar.a();
        }
        wk.f fVar = d1Var.f216571d;
        if (fVar != null) {
            fVar.a();
        }
        try {
            d1Var.f216568a.reset();
            d1Var.f216568a.release();
            d1Var.f216573f = -1;
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.VoicePlayer", "setErrorListener File[" + d1Var.f216569b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
            return false;
        }
    }
}
