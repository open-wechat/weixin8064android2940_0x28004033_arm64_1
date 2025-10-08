package v74;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import b94.b1;
import b94.c1;
import b94.v0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.api.TingMemberShipSubscribeRequest;
import com.tencent.mm.plugin.ting.membership.view.TingMembershipInfoDialog;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import gf5.d00;
import gf5.dz;
import gf5.e00;
import gf5.f00;
import gf5.g00;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.y0;
import ph5.p0;
import urgen.ur_0025.UR_B0D8;
import vj.a9;
import vj.fa;
import vj.ga;
import vj.ia;

/* loaded from: classes12.dex */
public final class z {

    /* renamed from: a */
    public final oh5.g f380090a = oh5.h.a(k.f380057d);

    /* renamed from: b */
    public r3 f380091b;

    public static final void a(a9 a9Var) {
        if (a9Var != null) {
            a9Var.a(new ga(ia.f383105e, fa.f383057f));
        }
    }

    public static void c(z zVar, Context context, dz dzVar, String str, ImageView imageView, w74.a aVar, int i16, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, View.OnClickListener onClickListener3, DialogInterface.OnCancelListener onCancelListener, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            str = null;
        }
        if ((i17 & 8) != 0) {
            imageView = null;
        }
        if ((i17 & 16) != 0) {
            aVar = w74.a.f389588d;
        }
        if ((i17 & 32) != 0) {
            i16 = context.getResources().getDimensionPixelSize(R.dimen.du);
        }
        if ((i17 & 64) != 0) {
            onClickListener = null;
        }
        if ((i17 & 128) != 0) {
            onClickListener2 = null;
        }
        if ((i17 & 256) != 0) {
            onClickListener3 = null;
        }
        if ((i17 & 512) != 0) {
            onCancelListener = null;
        }
        zVar.getClass();
        if (dzVar == null) {
            return;
        }
        m2.j("MicroMsg.TingMembershipHelper", "showTipsDialog", null);
        kotlin.jvm.internal.o.g(context, "context");
        TingMembershipInfoDialog tingMembershipInfoDialog = new TingMembershipInfoDialog(context, null);
        tingMembershipInfoDialog.setOnCancelListener(new v(onCancelListener));
        w74.b bVar = new w74.b();
        boolean[] zArr = dzVar.f239449i;
        String str2 = zArr[1] ? dzVar.f239444d : "";
        kotlin.jvm.internal.o.f(str2, "getTitle(...)");
        bVar.f389591a = str2;
        String str3 = zArr[2] ? dzVar.f239445e : "";
        kotlin.jvm.internal.o.f(str3, "getDescription(...)");
        bVar.f389592b = str3;
        String str4 = zArr[3] ? dzVar.f239446f : "";
        kotlin.jvm.internal.o.f(str4, "getConfirmText(...)");
        bVar.f389593c = str4;
        kotlin.jvm.internal.o.g(aVar, "<set-?>");
        bVar.f389594d = aVar;
        bVar.f389595e = new s(onClickListener);
        bVar.f389596f = new t(onClickListener2);
        bVar.f389597g = i16;
        if (str == null || str.length() == 0) {
            bVar.f389598h = false;
        } else {
            bVar.f389598h = true;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            bVar.f389599i = str;
        }
        bVar.f389600j = new u(onClickListener3);
        bVar.f389601k = imageView;
        tingMembershipInfoDialog.A = bVar;
        tingMembershipInfoDialog.D(bVar);
        tingMembershipInfoDialog.show();
    }

    public final Object b(d00 d00Var, int i16, Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        m2.j("MicroMsg.TingMembershipHelper", "doJoinMembership joinType: " + i16, null);
        g00 g00Var = new g00();
        String str = "";
        if (d00Var != null) {
            String str2 = d00Var.f239147q[1] ? d00Var.f239137d : "";
            if (str2 != null) {
                str = str2;
            }
        }
        g00Var.f240174e = str;
        boolean[] zArr = g00Var.f240177h;
        zArr[3] = true;
        g00Var.f240173d = i16;
        zArr[2] = true;
        b1 b1Var = (b1) ((oh5.n) this.f380090a).getValue();
        if (b1Var != null) {
            d dVar = new d(nVar);
            byte[] byteArray = g00Var.toByteArray();
            v0 v0Var = new v0();
            v0Var.f13524n = dVar;
            long cppPointer = ((c1) b1Var).getCppPointer();
            kotlin.jvm.internal.o.d(byteArray);
            UR_B0D8.UR_B317(cppPointer, byteArray, v0Var);
        }
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final void d(FragmentActivity context, TingMemberShipSubscribeRequest tingMemberShipSubscribeRequest, f00 joinMembershipInfo, a9 a9Var) {
        String str;
        String str2;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(joinMembershipInfo, "joinMembershipInfo");
        m2.j("MicroMsg.TingMembershipHelper", "showWecoinSubscribeView request: " + tingMemberShipSubscribeRequest + ", jumpType: " + joinMembershipInfo.f239785e, null);
        a aVar = new a();
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = joinMembershipInfo.b().f239459f;
        kotlin.jvm.internal.o.f(linkedList, "getPackages(...)");
        Iterator it = linkedList.iterator();
        while (true) {
            str = "";
            if (!it.hasNext()) {
                break;
            }
            d00 d00Var = (d00) it.next();
            boolean[] zArr = d00Var.f239147q;
            boolean z16 = zArr[1];
            String str3 = zArr[3] ? d00Var.f239139f : "";
            kotlin.jvm.internal.o.f(str3, "getPackageWording(...)");
            ge4.h hVar = new ge4.h(str3, (int) d00Var.f239138e, d00Var.f239140g ? ge4.i.f237842d : ge4.i.f237843e, new w(this, d00Var, aVar, null), null);
            hVar.f237839f = (int) d00Var.f239141h;
            hVar.f237838e = d00Var.f239144n;
            if (zArr[12]) {
                str = d00Var.f239145o;
            }
            hVar.f237841h = str;
            arrayList.add(hVar);
        }
        e00 e00VarB = joinMembershipInfo.b();
        String str4 = e00VarB.f239463m[1] ? e00VarB.f239457d : "";
        kotlin.jvm.internal.o.f(str4, "getTitle(...)");
        e00 e00VarB2 = joinMembershipInfo.b();
        String str5 = e00VarB2.f239463m[2] ? e00VarB2.f239458e : "";
        e00 e00VarB3 = joinMembershipInfo.b();
        String str6 = e00VarB3.f239463m[4] ? e00VarB3.f239460g : "";
        kotlin.jvm.internal.o.f(str6, "getAgreementWording(...)");
        ge4.e eVar = new ge4.e(context, str4, str5, arrayList, str6, p0.f327427d);
        if (tingMemberShipSubscribeRequest != null && (str2 = tingMemberShipSubscribeRequest.f50566g) != null) {
            str = str2;
        }
        eVar.f237827h = str;
        WeImageView weImageView = new WeImageView(context);
        weImageView.s(R.raw.ting_membership_wechat_qqmusic_union_regular, oj.C() ? R.color.BW_100_Alpha_0_5_5 : R.color.UN_BW_0_Alpha_0_2);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(context.getResources().getDimensionPixelSize(R.dimen.dt), context.getResources().getDimensionPixelSize(R.dimen.d1));
        marginLayoutParams.topMargin = context.getResources().getDimensionPixelSize(R.dimen.d9);
        marginLayoutParams.bottomMargin = context.getResources().getDimensionPixelSize(R.dimen.cs);
        weImageView.setLayoutParams(marginLayoutParams);
        eVar.f237826g = weImageView;
        kotlinx.coroutines.l.d(y0.b(), null, null, new x(arrayList, eVar, aVar, a9Var, null), 3, null);
    }

    public final void e(FragmentActivity fragmentActivity, TingMemberShipSubscribeRequest request, f00 f00Var, a9 a9Var) {
        int i16 = f00Var.f239785e;
        if (i16 == 4) {
            d(fragmentActivity, request, f00Var, a9Var);
            return;
        }
        if (i16 != 5) {
            m2.e("MicroMsg.TingMembershipHelper", "startMembershipSubscribe invalid jumpType: " + f00Var.f239785e, null);
            if (a9Var != null) {
                a9Var.a(new ga(ia.f383106f, null));
            }
        } else {
            boolean[] zArr = f00Var.f239792o;
            if ((zArr[5] ? f00Var.f239788h : new dz()) != null) {
                kotlin.jvm.internal.o.g(request, "request");
                HashMap map = new HashMap();
                map.put("view_id", "tyt_vip_qmusic_authent_panel");
                map.put("buy_vip_session", request.f50566g);
                map.put("currscene", Integer.valueOf(request.f50567h));
                ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Qb("view_exp", null, map, 5, false);
                dz dzVar = zArr[5] ? f00Var.f239788h : new dz();
                String string = fragmentActivity.getString(R.string.lgf);
                WeImageView weImageView = new WeImageView(fragmentActivity);
                weImageView.s(R.raw.ting_membership_wechat_qqmusic_union_regular, oj.C() ? R.color.BW_100_Alpha_0_5_5 : R.color.UN_BW_0_Alpha_0_2);
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(fragmentActivity.getResources().getDimensionPixelSize(R.dimen.dt), fragmentActivity.getResources().getDimensionPixelSize(R.dimen.d1));
                marginLayoutParams.topMargin = fragmentActivity.getResources().getDimensionPixelSize(R.dimen.d9);
                marginLayoutParams.bottomMargin = fragmentActivity.getResources().getDimensionPixelSize(R.dimen.cs);
                weImageView.setLayoutParams(marginLayoutParams);
                c(this, fragmentActivity, dzVar, string, weImageView, null, fragmentActivity.getResources().getDimensionPixelSize(R.dimen.dj), new o(request, this, fragmentActivity, a9Var), new p(a9Var), new q(request, this, fragmentActivity, f00Var, a9Var), new r(a9Var), 16, null);
            }
        }
    }
}
