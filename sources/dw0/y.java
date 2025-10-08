package dw0;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class y implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ e0 f216764a;

    public y(e0 e0Var) {
        this.f216764a = e0Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        e0 e0Var = this.f216764a;
        if (e0Var.f216581d != null && e0Var.f216596s) {
            m2.j("MicroMsg.SilkPlayer", "silkPlayer play onCompletion abandonFocus", null);
            this.f216764a.f216581d.a();
        }
        try {
            this.f216764a.f216587j = 0;
            this.f216764a.I();
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.SilkPlayer", "exception:%s", c4.c(e16));
            m2.e("MicroMsg.SilkPlayer", "setCompletion File[" + this.f216764a.f216586i + "] ErrMsg[" + e16.getStackTrace() + "]", null);
        }
    }
}
