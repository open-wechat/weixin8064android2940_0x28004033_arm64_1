package ep1;

import android.media.MediaPlayer;

/* loaded from: classes10.dex */
public class z0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k1 f222927a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l1 f222928b;

    public z0(l1 l1Var, k1 k1Var) {
        this.f222928b = l1Var;
        this.f222927a = k1Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.F2fRcvVoiceListener", "no need to play money this time", null);
        l1 l1Var = this.f222928b;
        l1.b(l1Var);
        l1Var.f222794g = false;
        l1Var.f222791d = null;
        boolean z16 = bp1.f.ga().f17285d;
        k1 k1Var = this.f222927a;
        if (z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14404, 4, k1Var.f222782c, "", "", Integer.valueOf(k1Var.f222781b));
        } else {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14404, 4, k1Var.f222782c, "", "", Integer.valueOf(k1Var.f222781b));
        }
        if (l1Var.f222793f.isEmpty()) {
            l1.o();
        } else {
            l1Var.y();
        }
    }
}
