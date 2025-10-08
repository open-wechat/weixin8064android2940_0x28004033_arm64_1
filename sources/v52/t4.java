package v52;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.FinderLiveVisitorPluginLayout;
import org.json.JSONException;
import org.json.JSONObject;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class t4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u4 f378663d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f378664e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f378665f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xd2.m f378666g;

    public t4(u4 u4Var, int i16, int i17, xd2.m mVar) {
        this.f378663d = u4Var;
        this.f378664e = i16;
        this.f378665f = i17;
        this.f378666g = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        String str;
        tb2.e eVar;
        jp1 jp1Var;
        tb2.e eVar2;
        u4 u4Var = this.f378663d;
        u4Var.getClass();
        int i16 = this.f378664e;
        if (i16 == -1 || i16 == this.f378665f) {
            return;
        }
        yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
        FinderLiveVisitorPluginLayout finderLiveVisitorPluginLayout = u4Var.f378679e;
        Context context = finderLiveVisitorPluginLayout != null ? finderLiveVisitorPluginLayout.getContext() : null;
        p0Var.getClass();
        JSONObject jSONObject = new JSONObject();
        xd2.m mVar = this.f378666g;
        if (mVar == null || (eVar2 = mVar.f422691e) == null || (str = ((zd2.v0) eVar2.a(zd2.v0.class)).f444185n) == null) {
            str = "";
        }
        jSONObject.put(gl.d4.COL_USERNAME, str);
        long j16 = (mVar == null || (eVar = mVar.f422691e) == null || (jp1Var = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q) == null) ? 0L : jp1Var.getLong(0);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        jSONObject.put("liveId", fx1.b.s(j16));
        yc2.p0.Ma(p0Var, yc2.q3.f434376r, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        yc2.t3 t3Var = yc2.t3.f434554i;
        xd2.n nVar = nc.D;
        yc2.p0.Qe(p0Var, context, t3Var, nVar != null ? nVar.f422715k : null, false, null, 24, null);
    }
}
