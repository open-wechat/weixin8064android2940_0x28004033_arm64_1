package dt;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.ting.widget.MusicView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import f74.b6;
import f74.w4;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import java.util.Map;
import vj.g9;
import vj.o6;
import vr.s1;
import xp4.e4;
import xp4.f4;

/* loaded from: classes7.dex */
public final class e1 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) throws Exception {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MusicView musicView = (MusicView) containerView.findViewById(R.id.tr_);
        if (musicView == null) {
            return;
        }
        rs.f fVar = this.f215885e;
        String strD = ct.a.d(item, fVar.t(), fVar.p(), fVar.s());
        xn4.h hVar = item.f348870e;
        kotlin.jvm.internal.o.g(hVar, "<this>");
        bn4.b bVar = new bn4.b();
        String strZ = hVar.Z();
        int i18 = bVar.f437858d;
        bVar.set(i18 + 9, strZ);
        String strX = hVar.X();
        int i19 = bVar.f17155e;
        bVar.set(i19 + 2, strX);
        bVar.set(i19 + 0, hVar.Y());
        bVar.set(i19 + 3, hVar.Y());
        bVar.set(i19 + 45, hVar.O());
        bVar.set(i19 + 46, hVar.P());
        int i26 = hVar.f329097d;
        bVar.set(i18 + 2, hVar.getString(i26 + 0));
        bVar.set(i18 + 3, hVar.getString(i26 + 1));
        bVar.set(i19 + 10, 3);
        bVar.set(i19 + 14, hVar.getString(i26 + 12));
        bVar.set(i18 + 0, hVar.getAppId());
        int i27 = i26 + 2;
        if (hVar.getInteger(i27) == 32) {
            bVar.set(i18 + 6, 92);
        } else if (hVar.getInteger(i27) == 21) {
            bVar.set(i18 + 6, 76);
        }
        qn4.c cVar = new qn4.c();
        cVar.r(bVar);
        qa0.y yVar = (qa0.y) bv4.n0.c(qa0.y.class);
        bn4.b bVarM = cVar.m();
        ((f4) yVar).getClass();
        musicView.c(e4.a(strD, bVarM));
        musicView.setOnClickListener(new d1(this, item));
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        q(view, item);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MusicView musicView = new MusicView(context);
        musicView.setId(R.id.tr_);
        containerView.addView(musicView, is4.a.h(containerView.getContext(), R.dimen.f36420am2), -2);
    }

    public final void q(View view, rs.b bVar) {
        kb0 kb0Var;
        String string;
        int iM;
        bv4.m mVarC = bv4.n0.c(s1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = view.getContext();
        xn4.h hVar = bVar.f348870e;
        if (hVar == null) {
            kb0Var = null;
        } else {
            xn4.f0 f0VarB0 = hVar.b0();
            kb0Var = new kb0();
            kb0Var.j(new fz());
            StringBuilder sb6 = new StringBuilder();
            int i16 = hVar.f329097d;
            sb6.append(hVar.getString(i16 + 3));
            sb6.append("_record");
            kb0Var.g(sb6.toString());
            if ((f0VarB0 != null ? f0VarB0.m() : 0) > 0) {
                kb0Var.j(w4.b(f0VarB0 != null ? f0VarB0.k() : null));
                if (kb0Var.d() == null) {
                    m2.e("MicroMsg.ChattingMusicPlayHelper", "getTingItem listenItem parse failed", null);
                    kb0Var = null;
                }
            } else {
                xn4.f0 f0VarB02 = hVar.b0();
                if ((f0VarB02 != null ? f0VarB02.m() : 0) == 0) {
                    iM = 1;
                } else {
                    xn4.f0 f0VarB03 = hVar.b0();
                    iM = f0VarB03 != null ? f0VarB03.m() : 0;
                }
                fz fzVarD = kb0Var.d();
                fzVarD.A(iM);
                d10 d10Var = new d10();
                int i17 = i16 + 0;
                if (!wk5.n0.K(hVar.getString(i17))) {
                    d10Var.D(hVar.getString(i17));
                }
                int i18 = i16 + 1;
                if (!wk5.n0.K(hVar.getString(i18))) {
                    d10Var.C(hVar.getString(i18));
                }
                if (!wk5.n0.K(hVar.Z())) {
                    d10Var.B(hVar.Z());
                }
                if (!wk5.n0.K(hVar.X())) {
                    d10Var.z(hVar.X());
                }
                if (!wk5.n0.K(hVar.getAppId())) {
                    d10Var.y(hVar.getAppId());
                }
                if (!wk5.n0.K(hVar.O())) {
                    d10Var.t(hVar.O());
                }
                if (!wk5.n0.K(hVar.P())) {
                    d10Var.x(hVar.P());
                }
                xn4.z zVarK = hVar.K();
                String strU = zVarK != null ? zVarK.u() : null;
                if (!(strU == null || wk5.n0.K(strU))) {
                    xn4.z zVarK2 = hVar.K();
                    d10Var.C(zVarK2 != null ? zVarK2.u() : null);
                }
                xn4.z zVarK3 = hVar.K();
                String strM = zVarK3 != null ? zVarK3.m() : null;
                if (!(strM == null || wk5.n0.K(strM))) {
                    xn4.z zVarK4 = hVar.K();
                    d10Var.A(zVarK4 != null ? zVarK4.m() : null);
                }
                xn4.z zVarK5 = hVar.K();
                String strS = zVarK5 != null ? zVarK5.s() : null;
                if (!(strS == null || wk5.n0.K(strS))) {
                    xn4.z zVarK6 = hVar.K();
                    d10Var.w(zVarK6 != null ? zVarK6.s() : null);
                }
                xn4.z zVarK7 = hVar.K();
                String strP = zVarK7 != null ? zVarK7.p() : null;
                if (!(strP == null || wk5.n0.K(strP))) {
                    xn4.z zVarK8 = hVar.K();
                    d10Var.s(zVarK8 != null ? zVarK8.p() : null);
                }
                xn4.z zVarK9 = hVar.K();
                if (!((zVarK9 != null ? Integer.valueOf(zVarK9.o()) : null) == null)) {
                    xn4.z zVarK10 = hVar.K();
                    d10Var.u(zVarK10 != null ? zVarK10.o() : 0);
                }
                xn4.z zVarK11 = hVar.K();
                String strT = zVarK11 != null ? zVarK11.t() : null;
                boolean z16 = strT == null || wk5.n0.K(strT);
                boolean[] zArr = d10Var.f239162p0;
                if (!z16) {
                    xn4.z zVarK12 = hVar.K();
                    d10Var.f239161p = zVarK12 != null ? zVarK12.t() : null;
                    zArr[10] = true;
                }
                xn4.z zVarK13 = hVar.K();
                String strR = zVarK13 != null ? zVarK13.r() : null;
                if (!(strR == null || wk5.n0.K(strR))) {
                    xn4.z zVarK14 = hVar.K();
                    d10Var.f239165s = zVarK14 != null ? zVarK14.r() : null;
                    zArr[13] = true;
                }
                fzVarD.y(d10Var);
                fzVarD.r(fzVarD.j().m());
                fzVarD.z(fzVarD.j().p());
                fzVarD.s(fzVarD.j().c());
                fzVarD.t(fzVarD.j().f239167u);
                fzVarD.w(true);
                kb0Var.j(fzVarD);
            }
        }
        if (kb0Var == null) {
            return;
        }
        String sourceName = hVar != null ? hVar.getSourceName() : null;
        bv4.m mVarC2 = bv4.n0.c(o6.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        o6 o6Var = (o6) mVarC2;
        if (context == null) {
            context = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        vc0 vc0Var = vc0.TingScene_ChatHistory;
        x74.e eVar = new x74.e(null, 0, com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX, false, null, null, 0, 0, false, false, sourceName, null, null, null, null, null, false, false, null, null, false, null, false, 8387571, null);
        Map map = eVar.f421313s.f421321d;
        String str = eVar.f421305k;
        if (str != null) {
            map.put("chat", str);
        }
        if (sourceName != null) {
            map.put("sourceuser", sourceName);
        }
        if (hVar == null || (string = Long.valueOf(hVar.D()).toString()) == null) {
            string = "";
        }
        map.put("msgid", string);
        String appId = hVar != null ? hVar.getAppId() : null;
        if (!(appId == null || wk5.n0.K(appId))) {
            map.put("baseidissharedfrom3rd", 1);
        }
        o6.y7(o6Var, context, true, kb0Var, eVar, null, null, vc0Var, null, null, null, null, 1968, null);
        ((b6) ((g9) bv4.n0.c(g9.class))).ma(kb0Var, vc0Var);
    }
}
