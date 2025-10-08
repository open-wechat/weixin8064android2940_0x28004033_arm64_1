package dw0;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class z implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ e0 f216767a;

    public z(e0 e0Var) {
        this.f216767a = e0Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        m2.j("MicroMsg.SilkPlayer", "onError", null);
        e0 e0Var = this.f216767a;
        eo.e eVar = e0Var.f216581d;
        if (eVar != null && e0Var.f216596s) {
            eVar.a();
        }
        wk.f fVar = this.f216767a.f216583f;
        if (fVar != null) {
            fVar.a();
        }
        try {
            this.f216767a.f216587j = -1;
            this.f216767a.I();
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.SilkPlayer", "setErrorListener File[" + this.f216767a.f216586i + "] ErrMsg[" + e16.getStackTrace() + "]", null);
            return false;
        }
    }
}
