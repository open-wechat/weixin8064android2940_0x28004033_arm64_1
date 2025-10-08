package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class c1 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f222721a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l1 f222722b;

    public c1(l1 l1Var, k1 k1Var) {
        this.f222722b = l1Var;
        this.f222721a = k1Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.F2fRcvVoiceListener", "play money error: %s, %s", Integer.valueOf(i16), Integer.valueOf(i17));
        l1 l1Var = this.f222722b;
        l1Var.f222794g = false;
        l1Var.f222792e = null;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        k1 k1Var = this.f222721a;
        g0Var.c(14404, 3, k1Var.f222782c, 7, Integer.valueOf(i16), Integer.valueOf(k1Var.f222781b));
        l1.b(l1Var);
        if (l1Var.f222793f.isEmpty()) {
            l1.o();
        } else {
            l1Var.y();
        }
        return false;
    }
}
