package u64;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes10.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f370285d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f370286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(h0 h0Var, di5.l lVar) {
        super(0);
        this.f370285d = h0Var;
        this.f370286e = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j(this.f370285d.f370306a, "createVideoTexture", null);
        lm0.c cVar = this.f370285d.f370319n;
        if (cVar != null) {
            cVar.close();
        }
        this.f370285d.f370319n = new lm0.c(false, 15L);
        h0 h0Var = this.f370285d;
        lm0.c cVar2 = h0Var.f370319n;
        if (cVar2 != null) {
            di5.l lVar = this.f370286e;
            if (cVar2.f298746e > 0) {
                SurfaceTexture surfaceTexture = new SurfaceTexture(cVar2.f298746e);
                h0Var.f370320o = surfaceTexture;
                surfaceTexture.setOnFrameAvailableListener(new z(h0Var));
                ((t0) t0.f344539d).B(new a0(lVar, h0Var));
            } else {
                m2.e(h0Var.f370306a, "create videoPlayTexture error texID:" + cVar2.f298746e, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
