package dw0;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b1 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ d1 f216561a;

    public b1(d1 d1Var) {
        this.f216561a = d1Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        d1 d1Var = this.f216561a;
        eo.e eVar = d1Var.f216572e;
        if (eVar != null && d1Var.f216574g) {
            eVar.a();
        }
        wk.e eVar2 = d1Var.f216570c;
        if (eVar2 != null) {
            eVar2.onCompletion();
        }
        try {
            d1Var.f216568a.reset();
            d1Var.f216568a.release();
            d1Var.f216573f = 0;
        } catch (Exception e16) {
            m2.e("MicroMsg.VoicePlayer", "setCompletion File[" + d1Var.f216569b + "] ErrMsg[" + e16.getStackTrace() + "]", null);
        }
    }
}
