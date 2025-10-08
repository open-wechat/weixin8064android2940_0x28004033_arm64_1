package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import com.tencent.mm.R;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class fq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f106663d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq(nr nrVar) {
        super(0);
        this.f106663d = nrVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        nr nrVar = this.f106663d;
        nrVar.getClass();
        if (!((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.LOCAION, yt4.g0.f439604o, new mp())) {
            long jA = nt0.kc.a();
            if (jA - nrVar.f107611l1 > nr.A1 || nrVar.f107634y1) {
                nrVar.f107611l1 = jA;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "checkIfCanSendLocationMsg: check permission and cache, currentTime:" + jA, null);
                np npVar = new np(nrVar);
                pp ppVar = new pp(nrVar);
                qp qpVar = new qp(nrVar);
                to2.c0 c0Var = (to2.c0) ((b32.i1) d05.u.f207372a.e(pp2.f5.class).c(b32.i1.class));
                if (!c0Var.A3()) {
                    npVar.invoke();
                } else if (nt0.kc.a() - c0Var.D3() < 300000) {
                    qpVar.invoke();
                } else {
                    ppVar.invoke();
                }
                if (nrVar.f107614p1 != null) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("finder_live_room_fastcomment_event", nrVar.K, null, 25561);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "checkIfCanSendLocationMsg: too fast, currentTime:" + jA + ", lastPoiSendTime:" + nrVar.f107611l1, null);
                Context context = nrVar.T;
                tw4.u7.g(context, context.getString(R.string.dlf));
            }
        }
        if (((zd2.e0) nrVar.P0(zd2.e0.class)).D3()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveInputPlugin", "inBox, keep show keyboard", null);
        } else {
            nrVar.C1(true);
        }
        return oh5.f0.f319900a;
    }
}
