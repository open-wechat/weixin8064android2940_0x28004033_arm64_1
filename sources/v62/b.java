package v62;

import ah0.v;
import com.tencent.mm.plugin.finder.assist.p0;
import com.tencent.mm.sdk.platformtools.m2;
import ld2.g2;
import qb2.dd;
import qb2.nc;
import qe2.z2;
import r62.q;
import wq4.g21;
import zd2.d4;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class b extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379298a;

    /* renamed from: b, reason: collision with root package name */
    public final String f379299b;

    public b(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379298a = liveContext;
        this.f379299b = "LiveMsgExtFlagInterceptor";
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        tb2.e eVar;
        nc ncVar;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var != null && (eVar = this.f379298a) != null) {
            if (((v0) eVar.a(v0.class)).G1 != g21Var.getInteger(11)) {
                StringBuilder sb6 = new StringBuilder("[heartbeat] checkAnchorAlive isAnchor:");
                sb6.append(nc.f334689e);
                sb6.append(" localLiveExtFlag:");
                sb6.append(((v0) eVar.a(v0.class)).G1);
                sb6.append(" liveExtFlag:");
                sb6.append(g21Var.getInteger(11));
                sb6.append(", filterAnchorExtFlag:");
                boolean z16 = nc.N;
                sb6.append(z16);
                m2.j("Finder.FinderLiveService", sb6.toString(), null);
                if (!z16 && !nc.f334689e) {
                    if (!d(((v0) eVar.a(v0.class)).G1) && d(g21Var.getInteger(11))) {
                        m2.j("Finder.FinderLiveService", "[heartbeat] checkAnchorAlive anchor alive expired:true", null);
                        xi0.g gVar = xi0.k.f423962a;
                        if (gVar != null) {
                            gVar.onAnchorConnectionChange(false);
                        }
                    } else if (d(((v0) eVar.a(v0.class)).G1) && !d(g21Var.getInteger(11))) {
                        m2.j(this.f379299b, "[heartbeat] checkAnchorAlive anchor alive expired:false", null);
                        xi0.g gVar2 = xi0.k.f423962a;
                        if (gVar2 != null) {
                            gVar2.onAnchorConnectionChange(true);
                        }
                    }
                }
                StringBuilder sb7 = new StringBuilder("[heartbeat] checkLinkMicEnable isAnchor:");
                nc ncVar2 = nc.f334681a;
                sb7.append(nc.f334689e);
                sb7.append(" localLiveExtFlag:");
                sb7.append(((v0) eVar.a(v0.class)).G1);
                sb7.append(" liveExtFlag:");
                sb7.append(g21Var.getInteger(11));
                sb7.append(" localEnableLinkMicFun:");
                sb7.append(((d4) eVar.a(d4.class)).H);
                sb7.append(" localEnableLinkMic:");
                sb7.append(((d4) eVar.a(d4.class)).U3());
                sb7.append(" localEnableLinkMicAntispam:");
                sb7.append(((d4) eVar.a(d4.class)).I);
                m2.j("Finder.FinderLiveService", sb7.toString(), null);
                boolean z17 = nc.f334689e;
                g2 g2Var = g2.f297647a;
                if (!z17) {
                    ncVar = ncVar2;
                    if (!v.y(g21Var.getInteger(11), 4)) {
                        m2.j("Finder.FinderLiveService", "[heartbeat] checkLinkMicEnable disableLinkMic", null);
                        ((d4) eVar.a(d4.class)).H = false;
                        ((v0) eVar.a(v0.class)).n5(((v0) eVar.a(v0.class)).f444195p & (-65));
                        ((d4) eVar.a(d4.class)).E = 0;
                        g2Var.f("checkLinkMicEnable2", ((v0) eVar.a(v0.class)).f444195p);
                    }
                } else if (v.y(g21Var.getInteger(11), 4)) {
                    ncVar = ncVar2;
                    ((d4) eVar.a(d4.class)).I = true;
                } else {
                    m2.j("Finder.FinderLiveService", "[heartbeat] checkLinkMicEnable disableLinkMic", null);
                    ((d4) eVar.a(d4.class)).I = false;
                    ((d4) eVar.a(d4.class)).E = 0;
                    ((v0) eVar.a(v0.class)).n5(((v0) eVar.a(v0.class)).f444195p & (-65));
                    g2Var.f("checkLinkMicEnable", ((v0) eVar.a(v0.class)).f444195p);
                    dd ddVarK = ncVar2.k(eVar);
                    if (ddVarK != null) {
                        ncVar = ncVar2;
                        dd.a(ddVarK, ((x0) eVar.a(x0.class)).f444317q.getLong(0), ((x0) eVar.a(x0.class)).f444313m, ((v0) eVar.a(v0.class)).f444195p, 64L, 0, null, 48, null);
                    } else {
                        ncVar = ncVar2;
                    }
                }
                m2.j("Finder.FinderLiveService", "[heartbeat] checkGiftEnable isAnchor:" + nc.f334689e + " localLiveExtFlag:" + ((v0) eVar.a(v0.class)).G1 + " liveExtFlag:" + g21Var.getInteger(11) + " localEnableGiftFun:" + ((v0) eVar.a(v0.class)).f444145f3 + " localEnableGift:" + ((v0) eVar.a(v0.class)).a4() + " localEnableGiftAntispam:" + ((v0) eVar.a(v0.class)).f444157h3, null);
                if (nc.f334689e) {
                    if (v.y(g21Var.getInteger(11), 2)) {
                        ((v0) eVar.a(v0.class)).f444157h3 = true;
                    } else {
                        m2.j("Finder.FinderLiveService", "[heartbeat] checkGiftEnable disableGift", null);
                        ((v0) eVar.a(v0.class)).f444157h3 = false;
                        ((v0) eVar.a(v0.class)).f444139e3 = 0;
                        ((v0) eVar.a(v0.class)).n5(((v0) eVar.a(v0.class)).f444195p & (-129));
                        g2Var.f("checkGiftEnable", ((v0) eVar.a(v0.class)).f444195p);
                        dd ddVarK2 = ncVar.k(eVar);
                        if (ddVarK2 != null) {
                            dd.a(ddVarK2, ((x0) eVar.a(x0.class)).f444317q.getLong(0), ((x0) eVar.a(x0.class)).f444313m, ((v0) eVar.a(v0.class)).f444195p, 128L, 0, null, 48, null);
                        }
                    }
                } else if (!((v0) eVar.a(v0.class)).Q && !v.y(g21Var.getInteger(11), 2)) {
                    m2.j("Finder.FinderLiveService", "[heartbeat] checkGiftEnable disableGift", null);
                    ((v0) eVar.a(v0.class)).f444145f3 = false;
                    ((v0) eVar.a(v0.class)).n5(((v0) eVar.a(v0.class)).f444195p & (-129));
                    ((v0) eVar.a(v0.class)).f444139e3 = 0;
                    g2Var.f("checkGiftEnable", ((v0) eVar.a(v0.class)).f444195p);
                }
                if (!nc.f334689e) {
                    p0.f96971a.e("getlivemsg", g21Var.getInteger(11), eVar);
                }
                ((v0) eVar.a(v0.class)).J3("getlivemsg", g21Var.getInteger(11));
                ((v0) eVar.a(v0.class)).K3("getlivemsg", g21Var.getInteger(11));
                ((v0) eVar.a(v0.class)).G3("getlivemsg", g21Var.getInteger(11));
                v.y(g21Var.getInteger(11), 8);
                ((v0) eVar.a(v0.class)).G1 = g21Var.getInteger(11);
                ((z2) eVar.a(z2.class)).T3();
            }
            ((v0) eVar.a(v0.class)).L3(g21Var.getInteger(11));
        }
        return true;
    }

    public final boolean d(int i16) {
        return i16 != -1 && v.y(i16, 1);
    }
}
