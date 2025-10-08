package se2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import h21.a2;
import java.util.ArrayList;
import org.json.JSONException;
import qb2.d4;
import qe2.l3;
import qe2.z2;
import wq4.cu2;
import wq4.e14;
import wq4.ey3;
import wq4.la0;
import wq4.pr1;
import wq4.qt4;
import wq4.tr1;
import wq4.uc0;
import x52.nl;
import y62.sg;
import yc2.c4;
import zd2.k2;

/* loaded from: classes3.dex */
public final class m0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f355071d;

    public m0(v0 v0Var) {
        this.f355071d = v0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        boolean z16;
        com.tencent.mm.protobuf.g byteString;
        la0 la0Var;
        int i16;
        int integer;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget$initDoneDetailView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget$initDoneDetailView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        v0 v0Var = this.f355071d;
        xd2.x xVar = ((z2) v0Var.f355132a.P0(z2.class)).f336339m;
        tr1 tr1Var = xVar != null ? xVar.f422778d : null;
        if (tr1Var == null) {
            m2.e("VisitorLotteryCardDoneWidget", "onClaimClick but lotteryInfo is null!", null);
        } else {
            m2.j("VisitorLotteryCardDoneWidget", "[onClaimClick] lotteryInfo:" + ah0.b0.g(tr1Var), null);
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            c4 c4Var = c4.f433793u;
            l3 l3Var = l3.f336213a;
            pr1 pr1Var = (pr1) tr1Var.getCustom(13);
            int integer2 = pr1Var != null ? pr1Var.getInteger(0) : 0;
            yc2.p0.Md(p0Var, c4Var, integer2 != 1 ? integer2 != 2 ? integer2 != 3 ? "1" : "4" : "3" : "2", null, 0, null, 28, null);
            pr1 pr1Var2 = (pr1) tr1Var.getCustom(13);
            Integer numValueOf = pr1Var2 != null ? Integer.valueOf(pr1Var2.getInteger(0)) : null;
            if (numValueOf != null && numValueOf.intValue() == 0) {
                Context context = v0Var.f355133b.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                String str = ((zd2.v0) v0Var.f355132a.P0(zd2.v0.class)).f444185n;
                qt4 qt4Var = (qt4) tr1Var.getCustom(11);
                if (qt4Var != null) {
                    i16 = 0;
                    integer = qt4Var.getInteger(0);
                } else {
                    i16 = 0;
                    integer = 0;
                }
                String string = tr1Var.getString(i16);
                l3Var.c(context, str, integer, string == null ? "" : string, ((zd2.x0) v0Var.f355132a.P0(zd2.x0.class)).f444313m, v0Var.f355132a.f106921h);
            } else if (numValueOf != null && numValueOf.intValue() == 1) {
                Context context2 = v0Var.f355133b.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                Intent intent = new Intent();
                intent.putExtra("launch_from_select_addr", true);
                intent.putExtra("enter_scene_address", 3);
                oq4.l.o(context2, "address", ".ui.WalletSelectAddrUI", intent, 1001, false);
            } else if (numValueOf != null && numValueOf.intValue() == 2) {
                ViewGroup viewGroup = v0Var.f355133b;
                if (viewGroup.getContext() instanceof Activity) {
                    Context context3 = viewGroup.getContext();
                    kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
                    v0Var.f355156y = l3Var.a((Activity) context3, tr1Var, new u0(v0Var, tr1Var));
                } else {
                    m2.e("VisitorLotteryCardDoneWidget", "claimByCustomize but context isn't Activity!", null);
                }
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                pr1 pr1Var3 = (pr1) tr1Var.getCustom(13);
                if (pr1Var3 != null && (byteString = pr1Var3.getByteString(7)) != null) {
                    j11.w0 w0Var = new j11.w0();
                    w0Var.f275967k = 1205;
                    pr1 pr1Var4 = (pr1) tr1Var.getCustom(13);
                    if (pr1Var4 != null && pr1Var4.getInteger(3) == 0) {
                        cu2 cu2Var = new cu2();
                        try {
                            cu2Var.parseFrom(byteString.g());
                        } catch (Exception e16) {
                            m2.m("safeParser", "", e16);
                            cu2Var = null;
                        }
                        if (cu2Var != null && (la0Var = (la0) cu2Var.getCustom(8)) != null) {
                            String string2 = la0Var.getString(0);
                            if (string2 == null) {
                                string2 = "";
                            }
                            w0Var.f275952b = string2;
                            String string3 = la0Var.getString(1);
                            w0Var.f275960f = string3 != null ? string3 : "";
                            w0Var.f275971o = new l0(v0Var.f355132a);
                            float f16 = nk.b(a3.f181960a).y;
                            if (a3.f181964e.getConfiguration().orientation == 2) {
                                f16 = nk.b(a3.f181960a).x;
                            }
                            w0Var.G = new HalfScreenConfig(true, (int) ((nl.f420402a.n() / 100.0f) * f16), null, false, null, false, null, a2.f258102f, false, false, null, null, true, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -4996, 2047, null);
                            d4 d4Var = d4.f334257a;
                            Context context4 = v0Var.f355133b.getContext();
                            kotlin.jvm.internal.o.f(context4, "getContext(...)");
                            d4Var.o(context4, v0Var.f355132a.S0(), w0Var, v0Var.f355132a.X0());
                            m2.j("VisitorLotteryCardDoneWidget", "claim prize appid = " + w0Var.f275952b + ", username = " + w0Var.f275950a + ", path = " + w0Var.f275960f, null);
                        }
                    } else {
                        uc0 uc0Var = new uc0();
                        try {
                            uc0Var.parseFrom(byteString.g());
                        } catch (Exception e17) {
                            m2.m("safeParser", "", e17);
                            uc0Var = null;
                        }
                        if (uc0Var != null) {
                            String string4 = uc0Var.getString(13);
                            if (string4 == null) {
                                string4 = "";
                            }
                            w0Var.f275950a = string4;
                            String string5 = uc0Var.getString(14);
                            w0Var.f275960f = string5 != null ? string5 : "";
                            ((oc) ((b5) bv4.n0.c(b5.class))).Ia(v0Var.f355133b.getContext(), w0Var);
                            m2.j("VisitorLotteryCardDoneWidget", "claim prize appid = " + w0Var.f275952b + ", username = " + w0Var.f275950a + ", path = " + w0Var.f275960f, null);
                        }
                    }
                }
            } else if (numValueOf != null && numValueOf.intValue() == 4) {
                m2.j("VisitorLotteryCardDoneWidget", "onClaimClick open gift panel", null);
                v0Var.f355132a.K0(8);
                e14 e14Var = new e14();
                e14Var.set(2, v0Var.f355133b.getContext().getString(R.string.f47467dj5));
                e14Var.set(4, Boolean.TRUE);
                ((k2) v0Var.f355132a.P0(k2.class)).f443873p.postValue(e14Var);
            } else if (numValueOf != null && numValueOf.intValue() == 5) {
                sg sgVar = (sg) v0Var.f355132a.T0(sg.class);
                if (sgVar != null) {
                    sgVar.X3(ey3.AfterLottery, null);
                }
            } else {
                m2.e("VisitorLotteryCardDoneWidget", "onClaimClick but claim type is error!", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/card/VisitorLotteryCardDoneWidget$initDoneDetailView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
