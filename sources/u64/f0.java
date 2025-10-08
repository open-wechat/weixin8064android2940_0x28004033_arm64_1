package u64;

import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.effect.EffectManager;

/* loaded from: classes13.dex */
public final class f0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f370301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(h0 h0Var) {
        super(0);
        this.f370301d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f370301d.f370306a, "release", null);
        h0 h0Var = this.f370301d;
        h0Var.f370323r = false;
        lm0.c cVar = h0Var.f370319n;
        if (cVar != null) {
            cVar.close();
        }
        h0 h0Var2 = this.f370301d;
        h0Var2.f370319n = null;
        EffectManager effectManager = h0Var2.f370318m;
        if (effectManager != null) {
            effectManager.f();
        }
        this.f370301d.f370317l.b();
        lm0.c cVar2 = this.f370301d.f370322q;
        if (cVar2 != null) {
            cVar2.close();
        }
        rm0.e eVar = this.f370301d.f370321p;
        if (eVar != null) {
            eVar.n();
        }
        um0.h hVar = this.f370301d.f370312g;
        if (hVar != null) {
            um0.i.f374260a.s(hVar);
        }
        h0 h0Var3 = this.f370301d;
        h0Var3.f370312g = null;
        HandlerThread handlerThread = h0Var3.f370311f;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        h0 h0Var4 = this.f370301d;
        h0Var4.f370311f = null;
        h0Var4.f370310e = null;
        SurfaceTexture surfaceTexture = h0Var4.f370309d;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        this.f370301d.E = false;
        this.f370301d.getClass();
        this.f370301d.getClass();
        EffectManager effectManager2 = this.f370301d.f370318m;
        if (effectManager2 != null) {
            effectManager2.k();
        }
        this.f370301d.f370318m = null;
        return oh5.f0.f319900a;
    }
}
