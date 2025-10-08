package j85;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import bd4.y;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.voipmp.render.ILinkVoIPVideoView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.o;
import u75.c4;
import u75.o6;
import u75.t2;
import u75.y1;
import u75.z1;

/* loaded from: classes13.dex */
public final class e extends y {
    public final b B;
    public final a C;
    public boolean D;
    public int E;
    public int F;
    public ILinkVoIPVideoView G;
    public List H;
    public final Map I;

    public e(b userActionHandler, a renderViewOp) {
        o.g(userActionHandler, "userActionHandler");
        o.g(renderViewOp, "renderViewOp");
        this.B = userActionHandler;
        this.C = renderViewOp;
        this.E = -1;
        this.I = new LinkedHashMap();
    }

    @Override // bd4.y, bd4.z0
    public void b(boolean z16, boolean z17, boolean z18) {
        FrameLayout frameLayout;
        c4 c4Var;
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "dismissCard() called with: quickHide = " + z16 + ", releaseViewAndIntent = " + z17 + ", keepIncomingCard = " + z18 + ", mid: " + this.E + ", renderView: " + this.G, null);
        super.b(z16, z17, z18);
        if (this.f14638z) {
            ILinkVoIPVideoView iLinkVoIPVideoView = this.G;
            if (iLinkVoIPVideoView != null) {
                int i16 = this.E;
                ((z1) this.C).getClass();
                m2.j("MicroMsg.ILinkVoIPLauncher", "unbindRenderTarget() called with: mid = " + i16 + ", renderTarget = " + iLinkVoIPVideoView, null);
                o6 o6Var = t2.f371185i;
                if (o6Var != null && (c4Var = o6Var.G) != null) {
                    c4Var.g(i16, iLinkVoIPVideoView);
                }
                View view = this.f14661q;
                if (view != null && (frameLayout = (FrameLayout) view.findViewById(R.id.kg3)) != null) {
                    frameLayout.removeView(iLinkVoIPVideoView);
                }
            }
            this.G = null;
        }
        this.f14636x = false;
        this.A = false;
        ((LinkedHashMap) this.I).clear();
        this.H = null;
        this.F = 0;
    }

    @Override // bd4.z0
    public void h() {
        if (this.f14662r == 1) {
            t2 t2Var = t2.f371180d;
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            t2Var.v(context, this.f14638z);
        }
        super.h();
    }

    @Override // bd4.z0
    public void i(Intent intent, String toUser) throws Resources.NotFoundException {
        View view;
        FrameLayout frameLayout;
        o.g(intent, "intent");
        o.g(toUser, "toUser");
        super.i(intent, toUser);
        intent.toString();
        Objects.toString(this.G);
        if (!this.f14638z || this.E < 0 || this.G != null || this.f14662r == 3) {
            if (!this.A || (view = this.f14649e) == null) {
                return;
            }
            TextView textView = (TextView) view.findViewById(R.id.kg1);
            textView.setVisibility(0);
            textView.setText(R.string.h22);
            GridLayout gridLayout = (GridLayout) view.findViewById(R.id.kg2);
            gridLayout.setVisibility(0);
            gridLayout.setColumnCount(13);
            view.post(new d(this, gridLayout, toUser));
            return;
        }
        View view2 = this.f14649e;
        if (view2 == null || (frameLayout = (FrameLayout) view2.findViewById(R.id.kg3)) == null) {
            return;
        }
        Context context = frameLayout.getContext();
        o.f(context, "getContext(...)");
        ILinkVoIPVideoView iLinkVoIPVideoView = new ILinkVoIPVideoView(context, null);
        int i16 = this.E;
        ((z1) this.C).getClass();
        m2.j("MicroMsg.ILinkVoIPLauncher", "startVideoPreview() called with: mid = " + i16 + ", renderTarget = " + iLinkVoIPVideoView, null);
        o6 o6Var = t2.f371185i;
        if (o6Var != null) {
            o6Var.G.b(i16, iLinkVoIPVideoView);
        }
        this.G = iLinkVoIPVideoView;
        view2.post(new c(frameLayout, iLinkVoIPVideoView));
    }

    @Override // bd4.z0
    public boolean j() {
        t2 t2Var = t2.f371180d;
        return t2.f371189p;
    }

    @Override // bd4.y, bd4.z0
    public void k(Intent intent) {
        o.g(intent, "intent");
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "onAccept: ", null);
        super.k(intent);
        boolean z16 = this.D;
        ((y1) this.B).getClass();
        if (z16) {
            f fVar = t2.f371184h;
            if (fVar != null) {
                fVar.z();
                return;
            }
            return;
        }
        t2 t2Var = t2.f371180d;
        if (t2.f371190q) {
            t2Var.f(true, false);
        } else {
            t2Var.f(!t2.f371189p, false);
        }
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        t2.u(t2Var, context, false, t2.f371190q, false, 10, null);
    }

    @Override // bd4.y, bd4.z0
    public void o() {
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "onFling: " + this.f14662r, null);
        super.o();
        if (this.f14662r == 1) {
            t2 t2Var = t2.f371180d;
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            t2Var.v(context, this.f14638z);
        }
    }

    @Override // bd4.y, bd4.z0
    public void p(Intent intent) {
        o.g(intent, "intent");
        if (this.f14662r == 1) {
            t2 t2Var = t2.f371180d;
            Context context = a3.f181960a;
            o.f(context, "getContext(...)");
            t2.u(t2Var, context, false, this.A, false, 10, null);
        }
        super.p(intent);
    }

    @Override // bd4.y, bd4.z0
    public void r() {
        super.r();
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "onReject: mid " + this.E, null);
        if (this.f14638z && !this.D) {
            int i16 = this.E;
            ILinkVoIPVideoView iLinkVoIPVideoView = this.G;
            ((z1) this.C).getClass();
            m2.j("MicroMsg.ILinkVoIPLauncher", "stopVideoPreview() called with: mid = " + i16 + ", renderTarget = " + iLinkVoIPVideoView, null);
            o6 o6Var = t2.f371185i;
            if (o6Var != null) {
                if (iLinkVoIPVideoView != null) {
                    o6Var.G.g(i16, iLinkVoIPVideoView);
                }
                o6Var.closeCamera();
            }
        }
        boolean z16 = this.D;
        ((y1) this.B).getClass();
        t2.f371180d.t(z16);
    }
}
