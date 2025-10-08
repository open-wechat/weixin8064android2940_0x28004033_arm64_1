package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import wq4.th1;

/* loaded from: classes3.dex */
public final class i7 implements com.tencent.mm.plugin.finder.live.view.a2 {

    /* renamed from: a */
    public final /* synthetic */ q7 f106970a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.finder.live.view.d2 f106971b;

    public i7(q7 q7Var, com.tencent.mm.plugin.finder.live.view.d2 d2Var) {
        this.f106970a = q7Var;
        this.f106971b = d2Var;
    }

    public void a() {
        qa2.j jVar = qa2.j.f334069a;
        q7 q7Var = this.f106970a;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = q7Var.P;
        Context context = q7Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q7Var.P = jVar.c(i1Var, context, new h7(q7Var));
    }

    public void b(xd2.p linkUser) {
        Object next;
        kotlin.jvm.internal.o.g(linkUser, "linkUser");
        q7 q7Var = this.f106970a;
        String str = linkUser.f422721c;
        List list = ((zd2.d4) q7Var.P0(zd2.d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list, "<get-anchorPkMicUserList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (com.tencent.mm.sdk.platformtools.x8.D0(((xd2.p) next).f422721c, str)) {
                        break;
                    }
                }
            }
        }
        if (next != null) {
            aj0.c cVar = this.f106970a.f107932p;
            aj0.b bVar = aj0.b.f3843y3;
            Bundle bundle = new Bundle();
            String str2 = linkUser.f422721c;
            if (str2 == null) {
                str2 = "";
            }
            bundle.putString("PARAM_FINDER_LIVE_MIC_USER_NAME", str2);
            cVar.statusChange(bVar, bundle);
            return;
        }
        th1 th1Var = linkUser.f422736r;
        if (th1Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f106970a.f107933q, "onAcceptItemClick user is null", null);
            return;
        }
        q7 q7Var2 = this.f106970a;
        Bundle bundle2 = new Bundle();
        bundle2.putByteArray("PARAM_FINDER_LIVE_BYTES_DATA", th1Var.toByteArray());
        q7Var2.f107932p.statusChange(aj0.b.J3, bundle2);
    }

    public void c(th1 th1Var, com.tencent.mm.plugin.finder.live.view.z1 z1Var) {
        FinderContact finderContact;
        q7 q7Var = this.f106970a;
        String str = q7Var.f107933q;
        StringBuilder sb6 = new StringBuilder("onApplyItemClick userNickName: ");
        sb6.append((th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getNickname());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (th1Var != null) {
            Bundle bundle = new Bundle();
            bundle.putByteArray("PARAM_FINDER_LIVE_BYTES_DATA", th1Var.toByteArray());
            if (z1Var != null) {
                bundle.putInt("PARAM_FINDER_LIVE_ANCHOR_APPLY_SCENE", z1Var.f110436a);
                bundle.putByteArray("PARAM_FINDER_LIVE_ANCHOR_APPLY_SCENE_BUFFER ", z1Var.f110437b);
            }
            q7Var.f107932p.statusChange(aj0.b.I3, bundle);
        }
    }

    public void d(th1 th1Var) {
        String username;
        FinderContact finderContact;
        aj0.c cVar = this.f106970a.f107932p;
        aj0.b bVar = aj0.b.f3843y3;
        Bundle bundle = new Bundle();
        if (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        bundle.putString("PARAM_FINDER_LIVE_MIC_USER_NAME", username);
        bundle.putBoolean("PARAM_FINDER_LIVE_IS_NEED_TOAST_MIC", true);
        cVar.statusChange(bVar, bundle);
    }

    public void e() throws JSONException {
        com.tencent.mm.plugin.finder.live.view.d2 d2Var = this.f106971b;
        boolean zD3 = ((zd2.p2) d2Var.getLiveData().a(zd2.p2.class)).D3(true);
        q7 q7Var = this.f106970a;
        if (!zD3) {
            com.tencent.mm.sdk.platformtools.m2.j(q7Var.f107933q, "onInviteAnchorClick invalid", null);
            return;
        }
        qa2.s.d(qa2.s.f334078a, yc2.m2.H, d2Var.getAiAssistantId(), null, null, 12, null);
        com.tencent.mm.plugin.finder.live.widget.kl klVar = q7Var.f107942z;
        com.tencent.mm.plugin.finder.live.view.d2 d2Var2 = q7Var.S;
        if (d2Var2 == null) {
            kotlin.jvm.internal.o.o("finderLiveApplyLinkAnchorView");
            throw null;
        }
        klVar.f112328g = d2Var2.getAiAssistantId();
        com.tencent.mm.plugin.finder.live.widget.kl klVar2 = q7Var.f107942z;
        com.tencent.mm.plugin.finder.live.widget.un unVar = klVar2.f112339u;
        unVar.getClass();
        qb2.dd ddVarK = qb2.nc.f334681a.k(unVar.f113324a);
        if (ddVarK != null) {
            qb2.e4 e4Var = (qb2.e4) ddVarK;
            new rb2.g0(g32.i4.f235504a.a(6845), np2.c.f(e4Var.f334292c), null, null, ((zd2.x0) e4Var.l(zd2.x0.class)).f444314n, new com.tencent.mm.plugin.finder.live.widget.tn(unVar)).j();
        }
        unVar.f113333j.clear();
        ViewGroup viewGroup = klVar2.f112325d;
        viewGroup.setVisibility(0);
        viewGroup.animate().translationX(0.0f).setListener(null).start();
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).rd(yc2.m2.f434110p, "", -1, -1);
    }

    public void f() throws JSONException {
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.h1 h1Var = yc2.h1.f433922e;
        yc2.h4 h4Var = yc2.h0.f433913i;
        ((yc2.h0) mVarC).Rb(12, null);
        q7 q7Var = this.f106970a;
        ((zd2.d4) q7Var.P0(zd2.d4.class)).Q = 1;
        q7.s1(q7Var);
    }
}
