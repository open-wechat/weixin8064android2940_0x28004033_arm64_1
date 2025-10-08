package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import gf5.fz;
import gf5.tc0;
import gf5.vc0;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.ui.tools.media.e1 f176134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f176136f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ fz f176137g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(com.tencent.mm.plugin.webview.ui.tools.media.e1 e1Var, gj4.j jVar, Activity activity, fz fzVar) {
        super(0);
        this.f176134d = e1Var;
        this.f176135e = jVar;
        this.f176136f = activity;
        this.f176137g = fzVar;
    }

    @Override // di5.a
    public Object invoke() {
        String strI;
        String strA0;
        vc0 vc0Var = vc0.TingScene_MpAudio;
        b94.l3 l3VarIa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ia();
        if (l3VarIa != null) {
            ((b94.n3) l3VarIa).j0(tc0.TingReportAction_AddToListenLaterList, vc0Var, this.f176134d.f175710a, null, null);
        }
        gj4.j jVar = this.f176135e;
        yb0.m2 m2VarA = jVar.a();
        String str = "";
        if (m2VarA == null || (strI = m2VarA.i()) == null) {
            strI = "";
        }
        yb0.m2 m2VarA2 = jVar.a();
        if (m2VarA2 != null && (strA0 = ((com.tencent.mm.plugin.webview.core.q0) m2VarA2).a0()) != null) {
            str = strA0;
        }
        if (!(str.length() == 0)) {
            strI = str;
        }
        HashMap map = new HashMap();
        map.put("view_id", "tyt_listen_later");
        map.put("currscene", 1101);
        map.put("which_button", 22);
        map.put("actionbizinfo", f74.u4.f(strI));
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Qb("view_clk", null, map, 5, false);
        bv4.m mVarC = bv4.n0.c(vj.d8.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Activity activity = this.f176136f;
        fz listenItem = this.f176137g;
        kotlin.jvm.internal.o.f(listenItem, "$listenItem");
        vj.d8.F7((vj.d8) mVarC, activity, vc0Var, listenItem, new i0(), 0, 0, null, null, null, com.tencent.mm.plugin.appbrand.jsapi.storage.e0.CTRL_INDEX, null);
        return oh5.f0.f319900a;
    }
}
