package wd2;

import android.content.Context;
import android.widget.RelativeLayout;
import android.widget.Toast;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.LiveAudienceCommodityLogStruct;
import tw4.u7;

/* loaded from: classes.dex */
public final class o0 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x3 f390986a;

    public o0(x3 x3Var) {
        this.f390986a = x3Var;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        x3 x3Var = this.f390986a;
        if (z16 && x3Var.Z1) {
            x3Var.K3().setCheck(false);
            Toast toastMakeText = u7.makeText(x3Var.getContext(), x3Var.getContext().getResources().getString(R.string.e0y), 0);
            toastMakeText.setGravity(17, 0, 0);
            toastMakeText.show();
            return;
        }
        ((RelativeLayout) ((oh5.n) x3Var.K).getValue()).setVisibility(z16 ? 0 : 8);
        lf0.g gVar = new lf0.g();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        gVar.h("finderuin", np2.c.e(context));
        gVar.o("result", z16 ? 1 : 2);
        String string = gVar.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        LiveAudienceCommodityLogStruct liveAudienceCommodityLogStruct = new LiveAudienceCommodityLogStruct();
        liveAudienceCommodityLogStruct.p("click_reserve_wtih_coupon_switch");
        liveAudienceCommodityLogStruct.q(wk5.i0.r(string, ",", ";", false));
        liveAudienceCommodityLogStruct.k();
    }
}
