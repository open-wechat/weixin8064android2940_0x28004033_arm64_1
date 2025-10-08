package x85;

import a95.a1;
import a95.r;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.TextView;
import b95.g0;
import bd4.y;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.voipmp.v2.render.VoIPMPVoIPVideoView;
import de4.t;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.o;
import s85.h0;
import s85.p0;

/* loaded from: classes13.dex */
public final class m extends y {
    public final j B;
    public final i C;
    public int D;
    public int E;
    public VoIPMPVoIPVideoView F;
    public ArrayList G;
    public t H;
    public final Map I;

    public m(j userActionHandler, i renderViewOp) {
        o.g(userActionHandler, "userActionHandler");
        o.g(renderViewOp, "renderViewOp");
        this.B = userActionHandler;
        this.C = renderViewOp;
        this.D = -1;
        this.H = t.MP_ROOM_TYPE_VIDEO;
        this.I = new LinkedHashMap();
    }

    @Override // bd4.y, bd4.z0
    public void b(boolean z16, boolean z17, boolean z18) {
        FrameLayout frameLayout;
        a1 a1Var;
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "dismissCard() called with: quickHide = " + z16 + ", releaseViewAndIntent = " + z17 + ", keepIncomingCard = " + z18 + ", mid: " + this.D + ", renderView: " + this.F, null);
        super.b(z16, z17, z18);
        if (this.f14638z) {
            VoIPMPVoIPVideoView voIPMPVoIPVideoView = this.F;
            if (voIPMPVoIPVideoView != null) {
                int i16 = this.D;
                d dVar = (d) this.C;
                dVar.getClass();
                m2.j("MicroMsg.VoIPMPFloatCardController", "unbindRenderTarget() called with: mid = " + i16 + ", renderTarget = " + voIPMPVoIPVideoView, null);
                a aVar = dVar.f421541a.f421545a;
                if (aVar != null && (a1Var = ((h0) aVar).f353898a.f353948h.f1923b) != null) {
                    a1Var.g(i16, voIPMPVoIPVideoView);
                }
                View view = this.f14661q;
                if (view != null && (frameLayout = (FrameLayout) view.findViewById(R.id.kg3)) != null) {
                    frameLayout.removeView(voIPMPVoIPVideoView);
                }
            }
            this.F = null;
        }
        this.f14636x = false;
        this.A = false;
        ((LinkedHashMap) this.I).clear();
        this.G = null;
        this.E = 0;
    }

    @Override // bd4.z0
    public void h() {
        if (this.f14662r == 1) {
            ((s95.o) n0.c(s95.o.class)).Ag(this.H);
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
        Objects.toString(this.F);
        if (!this.f14638z || this.D < 0 || this.F != null || this.f14662r == 3) {
            if (!this.A || (view = this.f14649e) == null) {
                return;
            }
            TextView textView = (TextView) view.findViewById(R.id.kg1);
            textView.setVisibility(0);
            textView.setText(R.string.h22);
            GridLayout gridLayout = (GridLayout) view.findViewById(R.id.kg2);
            gridLayout.setVisibility(0);
            gridLayout.setColumnCount(13);
            view.post(new l(this, gridLayout, toUser));
            return;
        }
        View view2 = this.f14649e;
        if (view2 == null || (frameLayout = (FrameLayout) view2.findViewById(R.id.kg3)) == null) {
            return;
        }
        Context context = frameLayout.getContext();
        o.f(context, "getContext(...)");
        VoIPMPVoIPVideoView voIPMPVoIPVideoView = new VoIPMPVoIPVideoView(context, null);
        int i16 = this.D;
        d dVar = (d) this.C;
        dVar.getClass();
        m2.j("MicroMsg.VoIPMPFloatCardController", "startVideoPreview() called with: mid = " + i16 + ", renderTarget = " + voIPMPVoIPVideoView, null);
        a aVar = dVar.f421541a.f421545a;
        if (aVar != null) {
            r rVar = ((h0) aVar).f353898a.f353948h;
            rVar.getClass();
            a1 a1Var = rVar.f1923b;
            if (a1Var != null) {
                a1Var.b(i16, voIPMPVoIPVideoView);
            }
        }
        this.F = voIPMPVoIPVideoView;
        view2.post(new k(frameLayout, voIPMPVoIPVideoView));
    }

    @Override // bd4.z0
    public boolean j() {
        return this.H == t.MP_ROOM_TYPE_VIDEO;
    }

    @Override // bd4.y, bd4.z0
    public void k(Intent intent) {
        o.g(intent, "intent");
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "onAccept: ", null);
        super.k(intent);
        a aVar = ((c) this.B).f421540a.f421545a;
        if (aVar != null) {
            ((h0) aVar).a(b.f421536e);
        }
    }

    @Override // bd4.z0
    public boolean m() {
        a aVar = ((c) this.B).f421540a.f421545a;
        if (aVar == null) {
            return true;
        }
        ((h0) aVar).a(b.f421538g);
        return true;
    }

    @Override // bd4.y, bd4.z0
    public void r() {
        a aVar;
        super.r();
        m2.j("MicroMsg.ILinkVoIPFloatCardManager", "onReject: mid " + this.D, null);
        if (this.f14638z) {
            int i16 = this.D;
            VoIPMPVoIPVideoView voIPMPVoIPVideoView = this.F;
            d dVar = (d) this.C;
            dVar.getClass();
            m2.j("MicroMsg.VoIPMPFloatCardController", "stopVideoPreview() called with: mid = " + i16 + ", renderTarget = " + voIPMPVoIPVideoView, null);
            if (voIPMPVoIPVideoView != null && (aVar = dVar.f421541a.f421545a) != null) {
                p0 p0Var = ((h0) aVar).f353898a;
                a1 a1Var = p0Var.f353948h.f1923b;
                if (a1Var != null) {
                    a1Var.g(i16, voIPMPVoIPVideoView);
                }
                r rVar = p0Var.f353948h;
                rVar.getClass();
                m2.j("MicroMsg.VoIPMPRenderController", "closeCamera", null);
                g0 g0Var = rVar.f1927f;
                if (g0Var != null) {
                    m2.j("MicroMsg.ILinkVoIPCameraHelper", "stopCamera: ", null);
                    g0Var.f13587o = false;
                    rd4.a aVar2 = g0Var.f13581f;
                    if (aVar2 != null) {
                        aVar2.e();
                    }
                }
            }
        }
        a aVar3 = ((c) this.B).f421540a.f421545a;
        if (aVar3 != null) {
            ((h0) aVar3).a(b.f421537f);
        }
    }

    @Override // bd4.z0
    public boolean t() {
        a aVar = ((c) this.B).f421540a.f421545a;
        if (aVar == null) {
            return true;
        }
        ((h0) aVar).a(b.f421535d);
        return true;
    }
}
