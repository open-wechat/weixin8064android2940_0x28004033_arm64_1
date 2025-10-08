package y62;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import com.tencent.mm.plugin.finder.live.plugin.oz;
import com.tencent.mm.plugin.finder.live.widget.v30;
import wq4.jb1;

/* loaded from: classes3.dex */
public final class t0 extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public final String f431742m;

    /* renamed from: n, reason: collision with root package name */
    public l62.k f431743n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431742m = "Finder.ChargeLiveController";
    }

    public static final void Q3(t0 t0Var) {
        v30 v30Var;
        ld0 ld0Var;
        oz ozVar;
        com.tencent.mm.plugin.finder.live.view.kc kcVar = t0Var.f208501e;
        if (kcVar != null && (ozVar = (oz) kcVar.getPlugin(oz.class)) != null) {
            ozVar.Q0();
        }
        com.tencent.mm.plugin.finder.live.view.kc kcVar2 = t0Var.f208501e;
        if (kcVar2 != null && (ld0Var = (ld0) kcVar2.getPlugin(ld0.class)) != null) {
            ld0Var.Q0();
        }
        com.tencent.mm.plugin.finder.live.view.kc kcVar3 = t0Var.f208501e;
        if (kcVar3 == null || (v30Var = (v30) kcVar3.getPlugin(v30.class)) == null) {
            return;
        }
        v30Var.Q0();
    }

    public final synchronized void N3(String str) {
        oh5.f0 f0Var;
        fe2.l5 startUIC;
        String str2 = this.f431742m;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(" checkReJoinLive:");
        jb1 jb1Var = (jb1) ((kotlinx.coroutines.flow.g3) ((zd2.t4) business(zd2.t4.class)).f444102z).getValue();
        boolean z16 = false;
        sb6.append(jb1Var != null ? Integer.valueOf(jb1Var.getInteger(0)) : null);
        sb6.append(",pluginLayout:");
        sb6.append(this.f208501e);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        jb1 jb1Var2 = (jb1) ((kotlinx.coroutines.flow.g3) ((zd2.t4) business(zd2.t4.class)).f444102z).getValue();
        if (jb1Var2 != null && jb1Var2.getInteger(0) == 1) {
            z16 = true;
        }
        if (z16) {
            ((kotlinx.coroutines.flow.g3) ((zd2.t4) business(zd2.t4.class)).f444102z).i(null);
            if (!((zd2.g0) business(zd2.g0.class)).G3()) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f431742m, "checkReJoinLive ReJoinLive but live is purchase!", null);
                return;
            }
            com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
            td2.c cVar = kcVar instanceof td2.c ? (td2.c) kcVar : null;
            if (cVar == null || (startUIC = cVar.getStartUIC()) == null) {
                f0Var = null;
            } else {
                fe2.h.f228097a.d(startUIC);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e(this.f431742m, "checkReJoinLive but StartUIC is null!", null);
            }
        }
    }

    public final ei0.v0 O3() {
        return ni0.b.T1.c(((zd2.x0) business(zd2.x0.class)).f444317q.getLong(0));
    }

    public final void P3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431742m, "release!", null);
        l62.k kVar = this.f431743n;
        if (kVar != null) {
            l62.e.a(kVar, kVar.f296152a, true, false, 4, null);
            kVar.f296155d = null;
        }
        this.f431743n = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431742m, "onLiveActivate!", null);
        ((zd2.g0) business(zd2.g0.class)).f443782h = new m0(this);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        P3();
        ((zd2.g0) business(zd2.g0.class)).f443782h = null;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431742m, "onLiveDeactivate!", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStartFromWindow() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431742m, "onLiveStartFromWindow!", null);
        N3("onLiveStartFromWindow");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        ld2.u.p(this, null, null, new o0(this, null), 3, null);
    }

    @Override // d72.e
    public void resume() {
        N3("pluginLayoutResume");
    }
}
