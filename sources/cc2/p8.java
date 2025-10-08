package cc2;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.plugin.finder.view.LoadingSwitchBtn;
import com.tencent.mm.plugin.finder.view.cq;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMActivity;
import com.tencent.rtmp.TXLiveConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import qb2.dd;
import qb2.nc;
import wq4.ay1;
import wq4.bk1;
import wq4.jp1;
import y62.xu;

/* loaded from: classes.dex */
public final class p8 {
    public final int A;
    public final int B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;

    /* renamed from: J */
    public final int f22514J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public final int Q;
    public final int R;
    public final int S;
    public final int T;
    public final int U;
    public final int V;
    public final int W;
    public final int X;
    public final int Y;
    public final int Z;

    /* renamed from: a */
    public final String f22515a;

    /* renamed from: a0 */
    public final int f22516a0;

    /* renamed from: b */
    public final tb2.e f22517b;

    /* renamed from: b0 */
    public final int f22518b0;

    /* renamed from: c */
    public final int f22519c;

    /* renamed from: c0 */
    public final int f22520c0;

    /* renamed from: d */
    public final MMActivity f22521d;

    /* renamed from: d0 */
    public final int f22522d0;

    /* renamed from: e */
    public final aj0.c f22523e;

    /* renamed from: e0 */
    public final int f22524e0;

    /* renamed from: f */
    public final e8 f22525f;

    /* renamed from: f0 */
    public final int f22526f0;

    /* renamed from: g */
    public final l8 f22527g;

    /* renamed from: g0 */
    public final int f22528g0;

    /* renamed from: h */
    public dc2.e f22529h;

    /* renamed from: h0 */
    public final int f22530h0;

    /* renamed from: i */
    public bk1 f22531i;

    /* renamed from: i0 */
    public final int f22532i0;

    /* renamed from: j */
    public final int f22533j;

    /* renamed from: j0 */
    public final int f22534j0;

    /* renamed from: k */
    public final int f22535k;

    /* renamed from: k0 */
    public final int f22536k0;

    /* renamed from: l */
    public final int f22537l;

    /* renamed from: l0 */
    public final int f22538l0;

    /* renamed from: m */
    public final int f22539m;

    /* renamed from: m0 */
    public final int f22540m0;

    /* renamed from: n */
    public final int f22541n;

    /* renamed from: n0 */
    public final int f22542n0;

    /* renamed from: o */
    public final int f22543o;

    /* renamed from: o0 */
    public final int f22544o0;

    /* renamed from: p */
    public final int f22545p;

    /* renamed from: p0 */
    public final int f22546p0;

    /* renamed from: q */
    public final int f22547q;

    /* renamed from: q0 */
    public final int f22548q0;

    /* renamed from: r */
    public final int f22549r;

    /* renamed from: r0 */
    public final int f22550r0;

    /* renamed from: s */
    public final int f22551s;

    /* renamed from: s0 */
    public final int f22552s0;

    /* renamed from: t */
    public final int f22553t;

    /* renamed from: t0 */
    public final int f22554t0;

    /* renamed from: u */
    public final int f22555u;

    /* renamed from: u0 */
    public final int f22556u0;

    /* renamed from: v */
    public final int f22557v;

    /* renamed from: v0 */
    public final int f22558v0;

    /* renamed from: w */
    public final int f22559w;

    /* renamed from: w0 */
    public final int f22560w0;

    /* renamed from: x */
    public final int f22561x;

    /* renamed from: x0 */
    public final int f22562x0;

    /* renamed from: y */
    public final int f22563y;

    /* renamed from: z */
    public final int f22564z;

    public p8(xu controller, MMActivity activity) {
        kotlin.jvm.internal.o.g(controller, "controller");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f22515a = "Finder.MoreActionHelper";
        this.f22533j = 1;
        this.f22535k = 2;
        this.f22537l = 5;
        this.f22539m = 6;
        this.f22541n = 8;
        this.f22543o = 11;
        this.f22545p = 13;
        this.f22547q = 14;
        this.f22549r = 15;
        this.f22551s = 20;
        this.f22553t = 21;
        this.f22555u = 23;
        this.f22557v = 24;
        this.f22559w = 30;
        this.f22561x = 32;
        this.f22563y = 34;
        this.f22564z = 35;
        this.A = 36;
        this.B = 37;
        this.C = 38;
        this.D = 40;
        this.E = 46;
        this.F = 48;
        this.G = 50;
        this.H = 51;
        this.I = 52;
        this.f22514J = 53;
        this.K = 54;
        this.L = 55;
        this.M = 56;
        this.N = 57;
        this.O = 60;
        this.P = 61;
        this.Q = 62;
        this.R = 63;
        this.S = 64;
        this.T = 66;
        this.U = 67;
        this.V = 68;
        this.W = 69;
        this.X = 70;
        this.Y = 71;
        this.Z = 72;
        this.f22516a0 = 73;
        this.f22518b0 = 74;
        this.f22520c0 = 75;
        this.f22522d0 = 76;
        this.f22524e0 = 77;
        this.f22526f0 = 78;
        this.f22528g0 = 79;
        this.f22530h0 = 1000;
        this.f22532i0 = 1001;
        this.f22534j0 = 1002;
        this.f22536k0 = 1003;
        this.f22538l0 = 1004;
        this.f22540m0 = 1008;
        this.f22542n0 = 1009;
        this.f22544o0 = 1010;
        this.f22546p0 = 1011;
        this.f22548q0 = 1012;
        this.f22550r0 = 1013;
        this.f22552s0 = 1014;
        this.f22554t0 = 1015;
        this.f22556u0 = 1016;
        this.f22558v0 = 1017;
        this.f22560w0 = TXLiveConstants.PUSH_EVT_ROOM_OUT;
        this.f22562x0 = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
        this.f22517b = controller.getStore().getLiveRoomData();
        this.f22521d = activity;
        kc kcVar = controller.f208501e;
        kotlin.jvm.internal.o.e(kcVar, "null cannot be cast to non-null type com.tencent.mm.live.plugin.ILiveStatus");
        aj0.c cVar = (aj0.c) kcVar;
        this.f22523e = cVar;
        this.f22519c = cVar.getLiveRole();
        this.f22525f = new e8(this, new m8(controller));
    }

    public static SpannableString b(p8 p8Var, String str, String str2, int i16, int i17, Object obj) throws Resources.NotFoundException {
        if ((i17 & 4) != 0) {
            i16 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_0_Alpha_0_3);
        }
        return p8Var.a(str, str2, i16);
    }

    public final SpannableString a(String title, String subTitle, int i16) {
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(subTitle, "subTitle");
        boolean z16 = subTitle.length() == 0;
        String str = this.f22515a;
        if (z16 || !wk5.n0.y(title, subTitle, false)) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "assembleMenuItemTitleSpan title:" + title + ",subTitle:" + subTitle, null);
            return new SpannableString(title);
        }
        SpannableString spannableString = new SpannableString(title);
        int I = wk5.n0.I(title, subTitle, 0, false, 6, null);
        try {
            spannableString.setSpan(new ForegroundColorSpan(i16), I, subTitle.length() + I, 33);
        } catch (Exception e16) {
            j42.c.a(e16, str + "-assembleMenuItemTitleSpan");
        }
        return spannableString;
    }

    public final androidx.lifecycle.c1 c(Class bu5) {
        kotlin.jvm.internal.o.g(bu5, "bu");
        return this.f22517b.a(bu5);
    }

    public final void d(List list) {
        Collection<? extends String> arrayList;
        if (com.tencent.mm.plugin.finder.assist.p0.f96971a.a(this.f22517b)) {
            ArrayList<String> arrayList2 = new ArrayList<>();
            if (list != null) {
                arrayList = new ArrayList<>();
                for (Object obj : list) {
                    if (wk5.i0.m((String) obj, "@chatroom", false, 2, null)) {
                        arrayList.add(obj);
                    }
                }
            } else {
                arrayList = ph5.p0.f327427d;
            }
            arrayList2.addAll(arrayList);
            if (!arrayList2.isEmpty()) {
                aj0.b bVar = aj0.b.K4;
                Bundle bundle = new Bundle();
                bundle.putInt("requestCode", 16);
                bundle.putBoolean("is_share_success", true);
                bundle.putStringArrayList("current_group_select", arrayList2);
                j(bVar, bundle);
            }
        }
    }

    public final LiveRoomController e(Class ctrl) {
        kotlin.jvm.internal.o.g(ctrl, "ctrl");
        aj0.c cVar = this.f22523e;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = cVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) cVar : null;
        if (k0Var != null) {
            return k0Var.getController(ctrl);
        }
        return null;
    }

    public final dd f() {
        return nc.f334681a.k(this.f22517b);
    }

    public final LoadingSwitchBtn g(View rootView, int i16, boolean z16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        LoadingSwitchBtn loadingSwitchBtn = (LoadingSwitchBtn) rootView.findViewById(i16);
        loadingSwitchBtn.setCheck(z16);
        String string = this.f22521d.getResources().getString(R.string.f9y);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        Context context = loadingSwitchBtn.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        final cq cqVar = cq.f123954d;
        DialogInterface.OnCancelListener onCancelListener = new DialogInterface.OnCancelListener(cqVar) { // from class: com.tencent.mm.plugin.finder.view.bq

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.l f123897d;

            {
                kotlin.jvm.internal.o.g(cqVar, "function");
                this.f123897d = cqVar;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final /* synthetic */ void onCancel(DialogInterface dialogInterface) {
                this.f123897d.invoke(dialogInterface);
            }
        };
        qp2.f fVar = new qp2.f();
        fVar.f338743c = 500L;
        new WeakReference(context);
        qp2.q qVar = new qp2.q();
        qVar.f338764c = string;
        qVar.f338765d = onCancelListener;
        qVar.f338767a = new WeakReference(context);
        fVar.f338742b = qVar;
        loadingSwitchBtn.loadingComponent = fVar;
        loadingSwitchBtn.setEnabled(false);
        return loadingSwitchBtn;
    }

    public final boolean h() {
        return this.f22521d.getResources().getConfiguration().orientation == 2;
    }

    public final void i(int i16, boolean z16, boolean z17, di5.p pVar) {
        int i17 = ((zd2.v0) c(zd2.v0.class)).f444195p;
        com.tencent.mm.sdk.platformtools.m2.j(this.f22515a, "commonAnchorFlagClick anchorStatusFlag: " + i17 + " enable:" + z16, null);
        if (z16) {
            zd2.v0 v0Var = (zd2.v0) c(zd2.v0.class);
            Pattern pattern = ah0.v.f3296a;
            v0Var.n5(i17 | i16);
        } else {
            zd2.v0 v0Var2 = (zd2.v0) c(zd2.v0.class);
            Pattern pattern2 = ah0.v.f3296a;
            v0Var2.n5((~i16) & i17);
        }
        if (!z17) {
            if (pVar != null) {
                pVar.invoke(Boolean.TRUE, null);
            }
        } else {
            n8 n8Var = new n8(this, i16, pVar, z16, i17);
            dd ddVarF = f();
            if (ddVarF != null) {
                dd.a(ddVarF, ((zd2.x0) c(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) c(zd2.x0.class)).f444313m, ((zd2.v0) c(zd2.v0.class)).f444195p, i16, 0, n8Var, 16, null);
            }
        }
    }

    public final void j(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        this.f22523e.statusChange(status, bundle);
    }

    public final void k(FinderObject sourceObject, jp1 destLiveInfo) {
        kotlin.jvm.internal.o.g(sourceObject, "sourceObject");
        kotlin.jvm.internal.o.g(destLiveInfo, "destLiveInfo");
        jp1 liveInfo = sourceObject.getLiveInfo();
        boolean z16 = false;
        if (liveInfo != null && liveInfo.getLong(0) == destLiveInfo.getLong(0)) {
            z16 = true;
        }
        if (z16) {
            StringBuilder sb6 = new StringBuilder("source object:");
            qd2.a aVar = qd2.a.f335566a;
            sb6.append(aVar.y(sourceObject.getLiveInfo()));
            sb6.append(",dest live info's purchase info:");
            sb6.append(aVar.l((ay1) destLiveInfo.getCustom(28)));
            com.tencent.mm.sdk.platformtools.m2.j(this.f22515a, sb6.toString(), null);
            sourceObject.setLiveInfo(destLiveInfo);
        }
    }

    public p8(com.tencent.mm.plugin.finder.live.viewmodel.t5 moreActionUIC, MMActivity context, kotlinx.coroutines.x0 mainScope, aj0.c statusMonitor, tb2.e buContext) {
        kotlin.jvm.internal.o.g(moreActionUIC, "moreActionUIC");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(mainScope, "mainScope");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(buContext, "buContext");
        this.f22515a = "Finder.MoreActionHelper";
        this.f22533j = 1;
        this.f22535k = 2;
        this.f22537l = 5;
        this.f22539m = 6;
        this.f22541n = 8;
        this.f22543o = 11;
        this.f22545p = 13;
        this.f22547q = 14;
        this.f22549r = 15;
        this.f22551s = 20;
        this.f22553t = 21;
        this.f22555u = 23;
        this.f22557v = 24;
        this.f22559w = 30;
        this.f22561x = 32;
        this.f22563y = 34;
        this.f22564z = 35;
        this.A = 36;
        this.B = 37;
        this.C = 38;
        this.D = 40;
        this.E = 46;
        this.F = 48;
        this.G = 50;
        this.H = 51;
        this.I = 52;
        this.f22514J = 53;
        this.K = 54;
        this.L = 55;
        this.M = 56;
        this.N = 57;
        this.O = 60;
        this.P = 61;
        this.Q = 62;
        this.R = 63;
        this.S = 64;
        this.T = 66;
        this.U = 67;
        this.V = 68;
        this.W = 69;
        this.X = 70;
        this.Y = 71;
        this.Z = 72;
        this.f22516a0 = 73;
        this.f22518b0 = 74;
        this.f22520c0 = 75;
        this.f22522d0 = 76;
        this.f22524e0 = 77;
        this.f22526f0 = 78;
        this.f22528g0 = 79;
        this.f22530h0 = 1000;
        this.f22532i0 = 1001;
        this.f22534j0 = 1002;
        this.f22536k0 = 1003;
        this.f22538l0 = 1004;
        this.f22540m0 = 1008;
        this.f22542n0 = 1009;
        this.f22544o0 = 1010;
        this.f22546p0 = 1011;
        this.f22548q0 = 1012;
        this.f22550r0 = 1013;
        this.f22552s0 = 1014;
        this.f22554t0 = 1015;
        this.f22556u0 = 1016;
        this.f22558v0 = 1017;
        this.f22560w0 = TXLiveConstants.PUSH_EVT_ROOM_OUT;
        this.f22562x0 = TXLiveConstants.PUSH_EVT_ROOM_USERLIST;
        this.f22521d = context;
        this.f22517b = buContext;
        this.f22523e = statusMonitor;
        this.f22519c = statusMonitor.getLiveRole();
        this.f22527g = new l8(this, new o8(moreActionUIC), mainScope);
    }
}
