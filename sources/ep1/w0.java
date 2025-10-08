package ep1;

import android.media.MediaPlayer;
import java.io.IOException;

/* loaded from: classes10.dex */
public class w0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f222877a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l1 f222878b;

    public w0(l1 l1Var, k1 k1Var) {
        this.f222878b = l1Var;
        this.f222877a = k1Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "start play money", null);
        l1 l1Var = this.f222878b;
        if (l1Var.f222791d != null && l1Var.f222794g && l1Var.f222792e == null) {
            l1Var.t(this.f222877a);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "has played", null);
        }
        l1Var.f222791d = null;
    }
}
