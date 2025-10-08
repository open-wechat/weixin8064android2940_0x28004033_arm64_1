package wk2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.pa;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.f14;
import wq4.gu2;
import wq4.ks5;

/* loaded from: classes3.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f392775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ks5 f392776e;

    public a0(i0 i0Var, tb2.e eVar, ks5 ks5Var) {
        this.f392775d = i0Var;
        this.f392776e = ks5Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shopping/holder/FinderLiveCouponListEntranceViewHolder$setupVipItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i0 i0Var = this.f392775d;
        i0Var.getClass();
        j11.w0 w0Var = new j11.w0();
        w0Var.H = h21.f3.TRANSPARENT;
        h21.e3 e3Var = h21.e3.DISABLED;
        w0Var.R = e3Var;
        w0Var.S = e3Var;
        pa paVar = (pa) bv4.n0.c(pa.class);
        Context context = i0Var.f392913b.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        f14 f14Var = new f14();
        ks5 ks5Var = this.f392776e;
        f14Var.set(1, (FinderJumpInfo) ks5Var.getCustom(6));
        Boolean bool = Boolean.TRUE;
        f14Var.set(5, bool);
        f14Var.set(7, bool);
        ((dz0.d2) paVar).fa(context, f14Var, w0Var, null);
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        yc2.q3 q3Var = yc2.q3.f434379s;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("commerceAction", 1076);
        jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "live");
        yc2.p0.Ma(p0Var, q3Var, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        yc2.p0 p0Var2 = (yc2.p0) mVarC2;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("commerceAction", 1035);
        gu2 gu2Var = (gu2) ks5Var.getCustom(3);
        if (gu2Var == null || (string = gu2Var.getString(1)) == null) {
            string = "";
        }
        jSONObject2.put("url", string);
        yc2.p0.Ma(p0Var2, q3Var, jSONObject2.toString(), 0L, null, null, null, null, null, 252, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shopping/holder/FinderLiveCouponListEntranceViewHolder$setupVipItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
