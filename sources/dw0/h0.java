package dw0;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class h0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ k0 f216636a;

    public h0(k0 k0Var) {
        this.f216636a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        k0 k0Var = this.f216636a;
        eo.e eVar = k0Var.f216652l;
        if (eVar != null && k0Var.f216654n) {
            eVar.a();
        }
        try {
            this.f216636a.f216645e = 0;
            this.f216636a.m();
            try {
                k0.j(this.f216636a);
            } catch (InterruptedException e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
            }
        } catch (Exception e17) {
            boolean z17 = x8.f182599a;
            m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e17));
            m2.e("MicroMsg.SpeexPlayer", "setCompletion File[" + this.f216636a.f216642b + "] ErrMsg[" + e17.getStackTrace() + "]", null);
        }
    }
}
