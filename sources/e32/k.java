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
public final class k implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMFragmentActivity f218192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ al2 f218193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f218194f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sm f218195g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ r1 f218196h;

    public k(MMFragmentActivity mMFragmentActivity, al2 al2Var, boolean z16, sm smVar, r1 r1Var) {
        this.f218192d = mMFragmentActivity;
        this.f218193e = al2Var;
        this.f218194f = z16;
        this.f218195g = smVar;
        this.f218196h = r1Var;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) throws JSONException {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        Context context = a3.f181960a;
        if (ret.getInteger(1) != 0) {
            m2.j("FinderBulletPopupHelper", "comment black list failed:" + ret.getInteger(1), null);
            u7.makeText(context, context.getResources().getString(R.string.e7h), 0).show();
            return;
        }
        m2.j("FinderBulletPopupHelper", "bullet black list succ", null);
        u7.makeText(context, context.getResources().getString(R.string.e7g), 0).show();
        y yVar = y.f218296a;
        MMFragmentActivity mMFragmentActivity = this.f218192d;
        al2 al2Var = this.f218193e;
        JSONObject jSONObject = new JSONObject();
        sm smVar = this.f218195g;
        jSONObject.put("bs_id", ah0.v.t(smVar.getLong(0)));
        jSONObject.put("feedid", ah0.v.t(this.f218196h.getItemId()));
        yVar.a(mMFragmentActivity, al2Var, "already_into_blacklist", false, jSONObject, this.f218194f, smVar.getInteger(6));
    }
}
