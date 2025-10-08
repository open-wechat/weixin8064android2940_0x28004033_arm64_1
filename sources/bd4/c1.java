package bd4;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public final class c1 extends y {
    public VoIPRenderTextureView B;
    public WeakReference C = new WeakReference(null);

    @Override // bd4.z0
    public void h() {
        super.h();
        com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
        if (gVar != null) {
            gVar.U(false);
        }
    }

    @Override // bd4.z0
    public void i(Intent intent, String toUser) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        super.i(intent, toUser);
        View view = this.f14649e;
        if (view == null || !this.f14638z || this.f14662r == 3) {
            return;
        }
        VoIPRenderTextureView voIPRenderTextureView = (VoIPRenderTextureView) view.findViewById(R.id.kg9);
        voIPRenderTextureView.setVisibility(0);
        com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
        if (gVar != null) {
            gVar.k(voIPRenderTextureView, 0);
        }
        this.B = voIPRenderTextureView;
        view.post(new a1(voIPRenderTextureView, view));
    }

    @Override // bd4.z0
    public boolean j() {
        return yc4.v.fa().f166579f;
    }

    @Override // bd4.y, bd4.z0
    public void k(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (this.f14662r == 0) {
            m2.s("MircoMsg.VoipFloatCardManager", "onAccept, cardType is null, ignore", null);
            return;
        }
        super.k(intent);
        if (this.f14638z) {
            com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
            if (gVar != null) {
                gVar.l();
                return;
            }
            return;
        }
        com.tencent.mm.plugin.voip.ui.g gVar2 = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
        if (gVar2 != null) {
            gVar2.p();
        }
    }

    @Override // bd4.y, bd4.z0
    public void o() {
        if (this.f14662r == 1) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            b1 b1Var = new b1(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(b1Var, 200L, false);
        }
    }

    @Override // bd4.y, bd4.z0
    public void r() {
        super.r();
        if (this.f14638z) {
            com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
            if (gVar != null) {
                gVar.t();
                return;
            }
            return;
        }
        com.tencent.mm.plugin.voip.ui.g gVar2 = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
        if (gVar2 != null) {
            gVar2.V();
        }
    }

    @Override // bd4.y
    public void x(Context context, Intent intent, long j16, int i16, boolean z16, String toUser, boolean z17, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(toUser, "toUser");
        this.f14662r = i17;
        this.f14638z = z16;
        if (i17 != 3) {
            yc4.v.aa().f269431k = false;
        }
        super.x(context, intent, j16, i16, z16, toUser, z17, i17);
        com.tencent.mm.plugin.voip.ui.g gVar = (com.tencent.mm.plugin.voip.ui.g) this.C.get();
        if (gVar != null) {
            gVar.Y(z16, false, toUser);
        }
    }
}
