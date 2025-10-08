package v74;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import gf5.f00;
import java.util.ArrayList;
import java.util.HashMap;
import vj.a9;

/* loaded from: classes12.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMemberShipSubscribeRequest f380066d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f380067e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f380068f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f00 f380069g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a9 f380070h;

    public q(TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, z zVar, FragmentActivity fragmentActivity, f00 f00Var, a9 a9Var) {
        this.f380066d = tingMemberShipSubscribeRequest;
        this.f380067e = zVar;
        this.f380068f = fragmentActivity;
        this.f380069g = f00Var;
        this.f380070h = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/membership/TingMembershipHelper$showTingBindQQMusicDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TingMemberShipSubscribeRequest request = this.f380066d;
        kotlin.jvm.internal.o.g(request, "request");
        HashMap map = new HashMap();
        map.put("view_id", "tyt_vip_qmusic_authent_wxbean");
        map.put("buy_vip_session", request.f50566g);
        map.put("currscene", Integer.valueOf(request.f50567h));
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb("view_clk", null, map, 5, false);
        this.f380067e.d(this.f380068f, request, this.f380069g, this.f380070h);
        ie0.a.h(this, "com/tencent/mm/plugin/ting/membership/TingMembershipHelper$showTingBindQQMusicDialog$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
