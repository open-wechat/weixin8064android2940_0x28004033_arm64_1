package td2;

import ah0.v;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.tencent.mm.live.core.trtc.TRTCVideoRatioLayout;
import com.tencent.mm.plugin.finder.live.plugin.h70;
import com.tencent.mm.plugin.finder.live.plugin.s9;
import com.tencent.mm.plugin.finder.live.plugin.sa;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import de2.f;
import de2.k4;
import de2.l4;
import de2.v2;
import de2.w2;
import kotlin.jvm.internal.o;
import sf2.j5;
import th0.q;
import vh0.p;
import zd2.c6;
import zd2.v0;

/* loaded from: classes3.dex */
public abstract class a extends k0 {

    /* renamed from: d, reason: collision with root package name */
    public l4 f363686d;

    /* renamed from: e, reason: collision with root package name */
    public k4 f363687e;

    /* renamed from: f, reason: collision with root package name */
    public f f363688f;

    /* renamed from: g, reason: collision with root package name */
    public q f363689g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Fragment fragment, AttributeSet attributeSet) {
        super(context, fragment, attributeSet);
        o.g(context, "context");
        MMFinderUI mMFinderUI = (MMFinderUI) context;
        this.f363686d = new l4(mMFinderUI);
        this.f363687e = new k4(mMFinderUI);
        this.f363688f = new f(mMFinderUI);
    }

    public final q getLiveCore() {
        return this.f363689g;
    }

    public final f getLiveEndUIC() {
        return this.f363688f;
    }

    public final l4 getLivePrepareUIC() {
        return this.f363686d;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public abstract /* synthetic */ int getLiveRole();

    public final k4 getLiveStartUIC() {
        return this.f363687e;
    }

    public final k4 getStartUIC() {
        return this.f363687e;
    }

    public void prepareToStart(boolean z16) {
        TRTCVideoRatioLayout renderRatioLayout;
        s9 s9Var;
        int i16;
        p pVar;
        k4 k4Var = this.f363687e;
        if (!z16) {
            k4Var.B();
            return;
        }
        a aVar = k4Var.f389172c;
        boolean z17 = false;
        if (aVar != null) {
            k0.hideLoadingLayer$default(aVar, false, 1, null);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW", true);
        a aVar2 = k4Var.f389172c;
        if (aVar2 != null) {
            aVar2.statusChange(aj0.b.f3784n, bundle);
        }
        q qVar = k4Var.f389174e;
        if (qVar != null && (pVar = qVar.D) != null && pVar.f381735i) {
            z17 = true;
        }
        if (z17 && (s9Var = k4Var.f210434h) != null && (i16 = ((v0) s9Var.P0(v0.class)).f444147f5) != 0) {
            h70 h70Var = s9Var.f108235u;
            h70Var.l(i16);
            h70Var.j();
            s9Var.x1(true);
        }
        s9 s9Var2 = k4Var.f210434h;
        if (s9Var2 != null && (renderRatioLayout = s9Var2.f108232r.getRenderRatioLayout()) != null) {
            renderRatioLayout.post(new v2(k4Var));
        }
        sa saVar = k4Var.W;
        if (saVar != null) {
            saVar.B1();
        }
        v.T(200L, new w2(k4Var));
        c6 c6Var = (c6) k4Var.c(c6.class);
        j5 j5Var = ((c6) k4Var.f389186a.a(c6.class)).f443668w;
        dz0.sa saVar2 = j5Var instanceof dz0.sa ? (dz0.sa) j5Var : null;
        c6Var.f443670x = saVar2 != null ? saVar2.c() : 0L;
        a aVar3 = k4Var.f389172c;
        if (aVar3 != null) {
            md2.k4.f304092a.E2(k4Var.f389186a, aVar3);
        }
        ((r62.p) k4Var.c(r62.p.class)).A3();
    }

    public final void setLiveCore(q qVar) {
        this.f363689g = qVar;
    }

    public final void setLiveEndUIC(f fVar) {
        o.g(fVar, "<set-?>");
        this.f363688f = fVar;
    }

    public final void setLivePrepareUIC(l4 l4Var) {
        o.g(l4Var, "<set-?>");
        this.f363686d = l4Var;
    }

    public final void setLiveStartUIC(k4 k4Var) {
        o.g(k4Var, "<set-?>");
        this.f363687e = k4Var;
    }
}
