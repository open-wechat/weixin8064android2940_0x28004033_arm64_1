package vd4;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f381142d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f381143e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(x1 x1Var, di5.a aVar) {
        super(0);
        this.f381142d = x1Var;
        this.f381143e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var;
        c0 c0Var2;
        c0 c0Var3;
        x1 x1Var = this.f381142d;
        n0 n0Var = x1Var.f381149d;
        if (n0Var != null) {
            q[] qVarArr = {n0Var.f381066g, n0Var.f381067h, n0Var.f381068i};
            for (int i16 = 0; i16 < 3; i16++) {
                q qVar = qVarArr[i16];
                if (qVar != null && (c0Var3 = x1Var.f381147b) != null) {
                    c0.c(c0Var3, qVar, null, 2, null);
                }
            }
        }
        d2 d2Var = x1Var.f381148c;
        if (d2Var != null) {
            q[] qVarArr2 = {d2Var.f381066g, d2Var.f381067h, d2Var.f381068i};
            for (int i17 = 0; i17 < 3; i17++) {
                q qVar2 = qVarArr2[i17];
                if (qVar2 != null && (c0Var2 = x1Var.f381147b) != null) {
                    c0.c(c0Var2, qVar2, null, 2, null);
                }
            }
        }
        h hVar = x1Var.f381150e;
        if (hVar != null) {
            q[] qVarArr3 = {hVar.f381069j, hVar.f381068i, hVar.A};
            for (int i18 = 0; i18 < 3; i18++) {
                q qVar3 = qVarArr3[i18];
                if (qVar3 != null && (c0Var = x1Var.f381147b) != null) {
                    c0.c(c0Var, qVar3, null, 2, null);
                }
            }
        }
        h hVar2 = x1Var.f381150e;
        if (hVar2 != null) {
            hVar2.e();
        }
        d2 d2Var2 = x1Var.f381148c;
        if (d2Var2 != null) {
            o.k(d2Var2, null, 1, null);
        }
        d2 d2Var3 = x1Var.f381148c;
        if (d2Var3 != null) {
            d2Var3.e();
        }
        n0 n0Var2 = x1Var.f381149d;
        if (n0Var2 != null) {
            o.k(n0Var2, null, 1, null);
        }
        n0 n0Var3 = x1Var.f381149d;
        if (n0Var3 != null) {
            n0Var3.e();
        }
        c0 c0Var4 = x1Var.f381147b;
        if (c0Var4 != null) {
            m2.j("MicroMsg.PboSurfaceRender", "stop", null);
            c0Var4.b(new z(c0Var4));
        }
        c0 c0Var5 = x1Var.f381147b;
        if (c0Var5 != null) {
            m2.j("MicroMsg.PboSurfaceRender", "stop", null);
            c0Var5.f380995m.clear();
            c0Var5.f380996n.clear();
            q1 q1Var = c0Var5.f380987e;
            if (q1Var != null) {
                q1Var.n();
            }
            c0Var5.f380990h = false;
            m2.j("MicroMsg.PboSurfaceRender", "stop set pauseRender", null);
            c0Var5.f380993k = true;
            Surface surface = c0Var5.f380989g;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = c0Var5.f380988f;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            lm0.c cVar = c0Var5.f380991i;
            if (cVar != null) {
                cVar.close();
            }
            m2.j("MicroMsg.PboSurfaceRender", "destroy finish", null);
        }
        di5.a aVar = this.f381143e;
        if (aVar != null) {
            aVar.invoke();
        }
        return oh5.f0.f319900a;
    }
}
