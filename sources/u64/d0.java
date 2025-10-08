package u64;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xeffect.VLogDirector;
import com.tencent.mm.xeffect.effect.EffectManager;
import rd5.t0;

/* loaded from: classes13.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f370290d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f370291e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(h0 h0Var, di5.a aVar) {
        super(0);
        this.f370290d = h0Var;
        this.f370291e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        h0 h0Var = this.f370290d;
        h0Var.getClass();
        h0Var.f370322q = new lm0.c(true, 15L);
        h0Var.f370321p = new rm0.e(0, 0, 0, 0, 1, 1, 12, null);
        this.f370290d.f370317l = new VLogDirector();
        this.f370290d.f370317l.c();
        String str = this.f370290d.f370306a;
        StringBuilder sb6 = new StringBuilder("finished init and set effectManager, effectManager.nPtr:");
        EffectManager effectManager = this.f370290d.f370318m;
        sb6.append(effectManager != null ? Long.valueOf(effectManager.f201427a) : null);
        m2.j(str, sb6.toString(), null);
        this.f370290d.E = true;
        h0 h0Var2 = this.f370290d;
        SurfaceTexture surfaceTexture = h0Var2.f370309d;
        if (surfaceTexture != null) {
            h0Var2.c(surfaceTexture);
        }
        ((t0) t0.f344539d).B(new c0(this.f370291e));
        return oh5.f0.f319900a;
    }
}
