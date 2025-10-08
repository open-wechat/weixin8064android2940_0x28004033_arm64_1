package td2;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import dz0.sa;
import ee2.g;
import ee2.r2;
import ee2.s2;
import ei0.v0;
import kotlin.jvm.internal.o;
import md2.k4;
import r62.p;
import sf2.j5;
import zd2.c6;

/* loaded from: classes3.dex */
public abstract class b extends k0 {

    /* renamed from: d, reason: collision with root package name */
    public s2 f363690d;

    /* renamed from: e, reason: collision with root package name */
    public r2 f363691e;

    /* renamed from: f, reason: collision with root package name */
    public g f363692f;

    /* renamed from: g, reason: collision with root package name */
    public v0 f363693g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, Fragment fragment, AttributeSet attributeSet) {
        super(context, fragment, attributeSet);
        o.g(context, "context");
        MMFinderUI mMFinderUI = (MMFinderUI) context;
        this.f363690d = new s2(mMFinderUI);
        this.f363691e = new r2(mMFinderUI);
        this.f363692f = new g(mMFinderUI);
    }

    public final v0 getLiveCore() {
        return this.f363693g;
    }

    public final g getLiveEndUIC() {
        return this.f363692f;
    }

    public final s2 getLivePrepareUIC() {
        return this.f363690d;
    }

    @Override // com.tencent.mm.plugin.finder.live.view.k0, com.tencent.mm.live.view.BaseLivePluginLayout, aj0.c
    public abstract /* synthetic */ int getLiveRole();

    public final r2 getLiveStartUIC() {
        return this.f363691e;
    }

    public final r2 getStartUIC() {
        return this.f363691e;
    }

    public void prepareToStart(boolean z16) throws Throwable {
        r2 r2Var = this.f363691e;
        if (!z16) {
            r2Var.k();
            return;
        }
        b bVar = r2Var.f389178c;
        if (bVar != null) {
            k0.hideLoadingLayer$default(bVar, false, 1, null);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_START_BY_MINI_WINDOW", true);
        b bVar2 = r2Var.f389178c;
        if (bVar2 != null) {
            bVar2.statusChange(aj0.b.f3784n, bundle);
        }
        r2Var.i(true);
        c6 c6Var = (c6) r2Var.c(c6.class);
        j5 j5Var = ((c6) r2Var.f389186a.a(c6.class)).f443668w;
        sa saVar = j5Var instanceof sa ? (sa) j5Var : null;
        c6Var.f443670x = saVar != null ? saVar.c() : 0L;
        b bVar3 = r2Var.f389178c;
        if (bVar3 != null) {
            k4.f304092a.E2(r2Var.f389186a, bVar3);
        }
        com.tencent.mm.plugin.finder.live.plugin.sa saVar2 = r2Var.f220695i0;
        if (saVar2 != null) {
            saVar2.B1();
        }
        ((p) r2Var.c(p.class)).A3();
    }

    public final void setLiveCore(v0 v0Var) {
        this.f363693g = v0Var;
    }

    public final void setLiveEndUIC(g gVar) {
        o.g(gVar, "<set-?>");
        this.f363692f = gVar;
    }

    public final void setLivePrepareUIC(s2 s2Var) {
        o.g(s2Var, "<set-?>");
        this.f363690d = s2Var;
    }

    public final void setLiveStartUIC(r2 r2Var) {
        o.g(r2Var, "<set-?>");
        this.f363691e = r2Var;
    }
}
