package di0;

import android.content.Context;
import android.graphics.Point;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.liteav.audio.TXAudioEffectManager;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import lf0.g;
import ni0.s;
import vi0.g0;
import xh0.t;
import xh0.w;

/* loaded from: classes3.dex */
public final class b extends s {
    public static b T1;
    public final e4 S1;

    public b() {
        super(false, 1, null);
        this.S1 = new e4("anchor_secondary_sei_sender", (d4) new a(this), true);
    }

    @Override // ei0.v0
    public void J0(String privateMapKey) {
        o.g(privateMapKey, "privateMapKey");
        if (x8.K0(privateMapKey)) {
            return;
        }
        g gVar = new g();
        gVar.h("privateMapKey", privateMapKey);
        g gVar2 = new g();
        gVar2.h(ProviderConstants.API_PATH, "updatePrivateMapKey");
        gVar2.h("params", gVar);
        m2.j("MicroMsg.LiveCoreSecondaryDevice", "updatePrivateMapKey:" + gVar2 + ' ', null);
        R().callExperimentalAPI(gVar2.toString());
    }

    @Override // ni0.s
    public boolean U0() {
        return true;
    }

    @Override // ni0.s, ei0.v0
    public boolean V() {
        return false;
    }

    @Override // ni0.s
    public void Z0(boolean z16) {
        TXAudioEffectManager.AudioMusicParam audioMusicParam;
        w wVar = this.G1.f356126a;
        if (wVar != null) {
            ((t) wVar).D(z16);
        }
        if (z16) {
            TXAudioEffectManager.AudioMusicParam audioMusicParam2 = this.L;
            if (audioMusicParam2 != null) {
                R().getAudioEffectManager().pausePlayMusic(audioMusicParam2.f27776id);
                return;
            }
            return;
        }
        if (!this.N || (audioMusicParam = this.L) == null) {
            return;
        }
        R().getAudioEffectManager().resumePlayMusic(audioMusicParam.f27776id);
    }

    @Override // ei0.v0, gi0.f
    public void a(int i16) {
        super.a(i16);
        this.S1.d();
    }

    @Override // ni0.s
    public boolean b1() {
        return true;
    }

    @Override // ni0.s, ei0.v0, gi0.f
    public void e(long j16) {
        super.e(j16);
        if (j16 > 0) {
            this.S1.c(1000L, 1000L);
        }
    }

    @Override // ei0.v0
    public Point x(Context context, boolean z16) {
        o.g(context, "context");
        return g0.f381988a.a(this.J1, this.K1);
    }
}
