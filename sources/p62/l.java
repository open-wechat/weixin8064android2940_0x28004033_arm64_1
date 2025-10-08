package p62;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import qb2.nc;
import wq4.jo1;
import wq4.tf1;
import wq4.th1;
import wq4.ub1;
import wq4.wc1;
import wq4.xa1;

/* loaded from: classes3.dex */
public final class l implements a {

    /* renamed from: d */
    public final View f324898d;

    /* renamed from: e */
    public final Context f324899e;

    /* renamed from: f */
    public final tb2.e f324900f;

    /* renamed from: g */
    public final aj0.c f324901g;

    /* renamed from: h */
    public final com.tencent.mm.plugin.finder.live.view.k0 f324902h;

    /* renamed from: i */
    public final kotlinx.coroutines.x0 f324903i;

    /* renamed from: m */
    public kotlinx.coroutines.q2 f324904m;

    /* renamed from: n */
    public b f324905n;

    /* renamed from: o */
    public final kotlinx.coroutines.x0 f324906o;

    public l(View viewRoot, Context context, tb2.e liveData, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.view.k0 basePluginLayout) {
        kotlin.jvm.internal.o.g(viewRoot, "viewRoot");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePluginLayout, "basePluginLayout");
        this.f324898d = viewRoot;
        this.f324899e = context;
        this.f324900f = liveData;
        this.f324901g = statusMonitor;
        this.f324902h = basePluginLayout;
        this.f324903i = kotlinx.coroutines.y0.b();
        this.f324906o = kotlinx.coroutines.y0.b();
    }

    public static final void c(l lVar, String str, int i16, String str2) {
        LinkedList linkedList;
        String str3;
        ld2.j1 j1Var;
        lVar.getClass();
        qb2.w6 w6Var = qb2.w6.f335063a;
        z52.h hVarE = w6Var.e(str);
        boolean zG = w6Var.g(hVarE);
        if (hVarE == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePresenter", "#addLocalGiftMsg giftInfo is null,giftId:" + str + ",cnt:" + i16 + ",comboId:" + str2, null);
            return;
        }
        xa1 xa1Var = new xa1();
        wc1 wc1Var = new wc1();
        wc1Var.set(0, hVarE.field_rewardProductId);
        wc1Var.set(3, hVarE.e1());
        xa1Var.set(4, com.tencent.mm.protobuf.g.b(wc1Var.toByteArray()));
        th1 th1Var = new th1();
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        LinkedList linkedList2 = v0Var != null ? v0Var.f444155h : null;
        if (linkedList2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList2) {
                if (((tf1) obj).getInteger(0) != 4) {
                    arrayList.add(obj);
                }
            }
            linkedList = new LinkedList(arrayList);
        } else {
            linkedList = null;
        }
        th1Var.set(11, linkedList);
        md2.k4 k4Var = md2.k4.f304092a;
        th1Var.set(0, k4Var.o0(lVar.f324900f));
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var.set(13, th1Var);
        xa1Var.set(1, 20009);
        ld2.g1 g1Var = new ld2.g1(xa1Var);
        g1Var.f297633h = str2;
        g1Var.f297634i = i16;
        g1Var.f297630e = i16 > 1 ? zG ? ld2.h1.f297663d : ld2.h1.f297665f : zG ? ld2.h1.f297664e : ld2.h1.f297666g;
        zd2.v0 v0Var2 = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var2 == null || (str3 = v0Var2.f444185n) == null) {
            str3 = "";
        }
        g1Var.f297641s = str3;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePresenter", "#addLocalGiftMsg local add GiftShowInfo:" + g1Var, null);
        zd2.v0 v0Var3 = (zd2.v0) ncVar.i(zd2.v0.class);
        if (v0Var3 == null || (j1Var = v0Var3.f444149g) == null) {
            return;
        }
        ((ld2.e1) j1Var).g(g1Var);
    }

    public static final void e(l lVar, String str, String str2, int i16) {
        String string;
        jo1 jo1Var;
        List list;
        lVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePresenter", "#addSelfGiftToComment giftId:" + str + " comboCount:" + i16 + ",comboId:" + str2, null);
        if ((str == null || str.length() == 0) || i16 <= 0) {
            return;
        }
        if (str2 == null || str2.length() == 0) {
            return;
        }
        xa1 xa1Var = new xa1();
        th1 th1Var = new th1();
        md2.k4 k4Var = md2.k4.f304092a;
        th1Var.set(0, k4Var.o0(lVar.f324900f));
        nc ncVar = nc.f334681a;
        zd2.v0 v0Var = (zd2.v0) ncVar.i(zd2.v0.class);
        th1Var.set(11, v0Var != null ? v0Var.f444155h : null);
        th1Var.set(7, Integer.valueOf(k4Var.h0()));
        xa1Var.set(13, th1Var);
        xa1Var.set(1, 20013);
        qb2.m4 m4Var = new qb2.m4(xa1Var);
        m4Var.f334632d = true;
        ub1 ub1Var = new ub1();
        ub1Var.set(0, str);
        ub1Var.set(4, str2);
        ub1Var.set(3, Integer.valueOf(i16));
        z52.h hVarE = qb2.w6.f335063a.e(str);
        ub1Var.set(1, hVarE != null ? hVarE.e1() : null);
        m4Var.f334631c = ub1Var;
        zd2.t4 t4Var = (zd2.t4) ncVar.i(zd2.t4.class);
        if (t4Var != null && (list = t4Var.f444085f) != null) {
            list.add(m4Var);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAllowanceGiftBubblePresenter", "#addSelfGiftToComment comboCount:" + i16 + ",comboId:" + str2 + ",username:" + m4Var.a(), null);
        xi0.h.f423953a.a();
        Object[] objArr = new Object[3];
        objArr[0] = m4Var.i();
        ub1 ub1Var2 = m4Var.f334631c;
        if (ub1Var2 == null || (jo1Var = (jo1) ub1Var2.getCustom(1)) == null || (string = jo1Var.getString(8)) == null) {
            string = "";
        }
        objArr[1] = string;
        objArr[2] = String.valueOf(i16);
        String string2 = lVar.f324899e.getString(R.string.d_w, objArr);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        lVar.f324898d.announceForAccessibility(string2);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p62.l.f():void");
    }

    @Override // gj2.a
    public void onDetach() {
        b bVar = this.f324905n;
        if (bVar != null) {
            ((o) bVar).a();
        }
        kotlinx.coroutines.q2 q2Var = this.f324904m;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
    }
}
