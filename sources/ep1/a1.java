package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class a1 implements MediaPlayer.OnErrorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f222643a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l1 f222644b;

    public a1(l1 l1Var, k1 k1Var) {
        this.f222644b = l1Var;
        this.f222643a = k1Var;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.F2fRcvVoiceListener", "no need play money error", null);
        l1 l1Var = this.f222644b;
        l1.b(l1Var);
        l1Var.f222794g = false;
        l1Var.f222791d = null;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        k1 k1Var = this.f222643a;
        g0Var.c(14404, 3, k1Var.f222782c, 7, Integer.valueOf(i16), Integer.valueOf(k1Var.f222781b));
        return false;
    }
}
