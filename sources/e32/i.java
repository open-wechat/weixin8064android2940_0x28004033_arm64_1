package e32;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.xa;
import sf2.r1;
import tw4.u7;
import wq4.al2;
import wq4.k92;
import wq4.ns0;
import wq4.sm;

/* loaded from: classes2.dex */
public final class i implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218180d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f218181e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f218182f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sm f218183g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r1 f218184h;

    public i(MMFragmentActivity mMFragmentActivity, al2 al2Var, boolean z16, sm smVar, r1 r1Var) {
        this.f218180d = mMFragmentActivity;
        this.f218181e = al2Var;
        this.f218182f = z16;
        this.f218183g = smVar;
        this.f218184h = r1Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws JSONException {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        Context context = a3.f181960a;
        if (ret.getInteger(1) != 0) {
            m2.j("FinderBulletPopupHelper", "remove comment black list failed:" + ret.getInteger(1), null);
            u7.makeText(context, context.getResources().getString(R.string.f1t), 0).show();
            return;
        }
        m2.j("FinderBulletPopupHelper", "remove bullet black list succ", null);
        u7.makeText(context, context.getResources().getString(R.string.f1s), 0).show();
        y yVar = y.f218296a;
        MMFragmentActivity mMFragmentActivity = this.f218180d;
        al2 al2Var = this.f218181e;
        JSONObject jSONObject = new JSONObject();
        sm smVar = this.f218183g;
        jSONObject.put("bs_id", ah0.v.t(smVar.getLong(0)));
        jSONObject.put("feedid", ah0.v.t(this.f218184h.getItemId()));
        yVar.a(mMFragmentActivity, al2Var, "already_out_blacklist", false, jSONObject, this.f218182f, smVar.getInteger(6));
    }
}
