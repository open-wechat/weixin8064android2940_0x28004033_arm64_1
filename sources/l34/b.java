package l34;

import aa0.v;
import aj0.c;
import com.tencent.mm.plugin.finder.live.plugin.ji;
import com.tencent.mm.plugin.finder.live.plugin.ki;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import o34.p;
import org.json.JSONException;
import ul2.t;
import ul2.u;

/* loaded from: classes3.dex */
public final class b extends b0 {
    @Override // l23.c0
    public String f() {
        return "reportLiveAdsAction";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        v vVar;
        t tVar;
        u uVar;
        o.g(data, "data");
        int iOptInt = data.optInt("liveAdAction", 0);
        if (iOptInt <= 0) {
            h(-1, "liveAdAction is null");
            return;
        }
        p pVar = (p) this.f295323a;
        if (pVar != null && (vVar = pVar.C) != null) {
            ki kiVar = ((ji) vVar).f107085a;
            m2.j(kiVar.f107178h, "[setFinderBubbleCallback] action=" + iOptInt, null);
            c cVar = kiVar.f107176f;
            k0 k0Var = cVar instanceof k0 ? (k0) cVar : null;
            if (k0Var != null && (tVar = (t) k0Var.getPlugin(t.class)) != null && (uVar = tVar.f374017r) != null) {
                uVar.c(iOptInt);
            }
        }
        k();
    }
}
