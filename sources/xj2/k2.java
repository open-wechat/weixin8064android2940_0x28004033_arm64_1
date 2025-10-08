package xj2;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.a8;
import com.tencent.mm.plugin.finder.live.plugin.c8;
import com.tencent.mm.plugin.finder.replay.FinderLiveThumbPlayerProxy;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class k2 implements m2 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f424179a;

    public k2(WeakReference rReplayPluginLayout) {
        kotlin.jvm.internal.o.g(rReplayPluginLayout, "rReplayPluginLayout");
        this.f424179a = rReplayPluginLayout;
    }

    @Override // xj2.m2
    public void a(boolean z16) {
    }

    @Override // xj2.m2
    public void b(boolean z16) {
        c8 c8Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM == null || (c8Var = (c8) k0VarM.getPlugin(c8.class)) == null) {
            return;
        }
        ah0.v.V(new a8(c8Var, z16));
    }

    @Override // xj2.m2
    public void c(String userId, boolean z16) {
        ka2.w wVar;
        kotlin.jvm.internal.o.g(userId, "userId");
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM == null || (wVar = (ka2.w) k0VarM.getPlugin(ka2.w.class)) == null) {
            return;
        }
        wVar.F1(userId, z16);
    }

    @Override // xj2.m2
    public void d() {
    }

    @Override // xj2.m2
    public void e() {
        ka2.w wVar;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM == null || (wVar = (ka2.w) k0VarM.getPlugin(ka2.w.class)) == null) {
            return;
        }
        wVar.C1();
    }

    @Override // xj2.m2
    public void f(boolean z16, boolean z17) {
        bk2.u1 u1Var;
        ek2.a0 a0Var;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM == null || (u1Var = (bk2.u1) k0VarM.getPlugin(bk2.u1.class)) == null || (a0Var = u1Var.f16795q) == null) {
            return;
        }
        FinderLiveThumbPlayerProxy finderLiveThumbPlayerProxy = a0Var.f221889a;
        Object obj = finderLiveThumbPlayerProxy.f117997h;
        if (obj == null) {
            kotlin.jvm.internal.o.o("textureView");
            throw null;
        }
        ((View) obj).forceLayout();
        Object obj2 = finderLiveThumbPlayerProxy.f117997h;
        if (obj2 == null) {
            kotlin.jvm.internal.o.o("textureView");
            throw null;
        }
        View view = (View) obj2;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(view.getMeasuredWidth(), 1073741824);
        Object obj3 = finderLiveThumbPlayerProxy.f117997h;
        if (obj3 != null) {
            view.measure(iMakeMeasureSpec, View.MeasureSpec.makeMeasureSpec(((View) obj3).getMeasuredHeight(), 1073741824));
        } else {
            kotlin.jvm.internal.o.o("textureView");
            throw null;
        }
    }

    @Override // xj2.m2
    public void g(String str) {
        ka2.w wVar;
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM == null || (wVar = (ka2.w) k0VarM.getPlugin(ka2.w.class)) == null) {
            return;
        }
        wVar.I1(str);
    }

    @Override // xj2.m2
    public void h(JSONArray jSONArray) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM == null) {
            return;
        }
        k0VarM.setLastRoomPkMicUserList(jSONArray);
    }

    @Override // xj2.m2
    public void i(JSONObject jSONObject, JSONObject jSONObject2) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM != null) {
            k0VarM.setFullSEIData(jSONObject);
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM2 = m();
        if (k0VarM2 == null) {
            return;
        }
        k0VarM2.setCurrentMicData(jSONObject2);
    }

    @Override // xj2.m2
    public boolean j(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, oh5.l lVar) {
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM != null) {
            return com.tencent.mm.plugin.finder.live.view.k0.notifySEIMicUserChange$default(k0VarM, jSONObject, jSONObject2, jSONObject3, false, null, 24, null);
        }
        return false;
    }

    @Override // xj2.m2
    public void k() {
    }

    @Override // xj2.m2
    public void l() {
    }

    public final com.tencent.mm.plugin.finder.live.view.k0 m() {
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = (com.tencent.mm.plugin.finder.live.view.k0) this.f424179a.get();
        if (k0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("SeiProcessCallbackFullUIProxy", "getPluginLayout fail!", null);
        }
        return k0Var;
    }

    @Override // xj2.m2
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        com.tencent.mm.plugin.finder.live.view.k0 k0VarM = m();
        if (k0VarM != null) {
            k0VarM.statusChange(status, bundle);
        }
    }
}
