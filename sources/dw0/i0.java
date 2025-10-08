package dw0;

import android.media.MediaPlayer;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class i0 implements MediaPlayer.OnErrorListener {

    /* renamed from: a */
    public final /* synthetic */ k0 f216639a;

    public i0(k0 k0Var) {
        this.f216639a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        k0 k0Var = this.f216639a;
        eo.e eVar = k0Var.f216652l;
        if (eVar != null && k0Var.f216654n) {
            eVar.a();
        }
        wk.f fVar = this.f216639a.f216644d;
        if (fVar != null) {
            fVar.a();
        }
        try {
            this.f216639a.f216645e = -1;
            this.f216639a.m();
            try {
                k0.j(this.f216639a);
            } catch (InterruptedException e16) {
                boolean z16 = x8.f182599a;
                m2.e("MicroMsg.SpeexPlayer", "exception:%s", c4.c(e16));
            }
        } catch (Exception e17) {
            m2.e("MicroMsg.SpeexPlayer", "setErrorListener File[" + this.f216639a.f216642b + "] ErrMsg[" + e17.getStackTrace() + "]", null);
        }
        return false;
    }
}
