package od4;

import android.media.MediaPlayer;
import bv4.n0;

/* loaded from: classes13.dex */
public class h0 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a */
    public final /* synthetic */ k0 f318796a;

    public h0(k0 k0Var) {
        this.f318796a = k0Var;
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        mediaPlayer.release();
        long jCurrentTimeMillis = System.currentTimeMillis();
        k0 k0Var = this.f318796a;
        if (jCurrentTimeMillis - k0Var.f318810h > 5000) {
            k0Var.f318808f = 8;
            bv4.m mVarC = n0.c(nf1.f.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            mf1.h jVar = ((nf1.f) mVarC).f310834e;
            if (jVar == null) {
                jVar = new mf1.j();
                bv4.m mVarC2 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                ((nf1.f) mVarC2).f310834e = jVar;
                bv4.m mVarC3 = n0.c(nf1.f.class);
                kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
                ((nf1.f) mVarC3).f310836g[0] = "music";
            }
            jVar.u();
        }
    }
}
