package xj2;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.view.FinderLiveMiniView;
import java.lang.ref.SoftReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class l2 implements m2 {

    /* renamed from: a */
    public final SoftReference f424187a;

    public l2(SoftReference sReplayMiniView) {
        kotlin.jvm.internal.o.g(sReplayMiniView, "sReplayMiniView");
        this.f424187a = sReplayMiniView;
    }

    @Override // xj2.m2
    public void a(boolean z16) {
    }

    @Override // xj2.m2
    public void b(boolean z16) {
    }

    @Override // xj2.m2
    public void c(String userId, boolean z16) {
        kotlin.jvm.internal.o.g(userId, "userId");
    }

    @Override // xj2.m2
    public void d() {
    }

    @Override // xj2.m2
    public void e() {
    }

    @Override // xj2.m2
    public void f(boolean z16, boolean z17) {
        FinderLiveMiniView finderLiveMiniViewM;
        ek2.t tVar = (ek2.t) this.f424187a.get();
        if (tVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("SeiProcessCallbackMiniProxy", "getMiniView fail!", null);
        }
        if (tVar == null || (finderLiveMiniViewM = tVar.m()) == null) {
            return;
        }
        finderLiveMiniViewM.i(z16);
    }

    @Override // xj2.m2
    public void g(String str) {
    }

    @Override // xj2.m2
    public void h(JSONArray jSONArray) {
    }

    @Override // xj2.m2
    public void i(JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // xj2.m2
    public boolean j(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, boolean z16, oh5.l lVar) {
        ek2.t tVar = (ek2.t) this.f424187a.get();
        if (tVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("SeiProcessCallbackMiniProxy", "getMiniView fail!", null);
        }
        if (tVar == null) {
            return false;
        }
        tVar.q(3, jSONObject, jSONObject2, jSONObject3, true);
        return false;
    }

    @Override // xj2.m2
    public void k() {
    }

    @Override // xj2.m2
    public void l() {
    }

    @Override // xj2.m2
    public void statusChange(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
    }
}
