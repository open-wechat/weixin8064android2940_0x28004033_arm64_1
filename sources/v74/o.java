package v74;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bv4.n0;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.y0;
import vj.a9;

/* loaded from: classes12.dex */
public final class o implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingMemberShipSubscribeRequest f380061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z f380062e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f380063f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a9 f380064g;

    public o(TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, z zVar, FragmentActivity fragmentActivity, a9 a9Var) {
        this.f380061d = tingMemberShipSubscribeRequest;
        this.f380062e = zVar;
        this.f380063f = fragmentActivity;
        this.f380064g = a9Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/membership/TingMembershipHelper$showTingBindQQMusicDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TingMemberShipSubscribeRequest request = this.f380061d;
        kotlin.jvm.internal.o.g(request, "request");
        HashMap map = new HashMap();
        map.put("view_id", "tyt_vip_qmusic_authent_free");
        map.put("buy_vip_session", request.f50566g);
        map.put("currscene", Integer.valueOf(request.f50567h));
        ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb("view_clk", null, map, 5, false);
        z zVar = this.f380062e;
        zVar.getClass();
        kotlinx.coroutines.l.d(y0.b(), null, null, new i(zVar, this.f380063f, this.f380064g, null), 3, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ting/membership/TingMembershipHelper$showTingBindQQMusicDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
