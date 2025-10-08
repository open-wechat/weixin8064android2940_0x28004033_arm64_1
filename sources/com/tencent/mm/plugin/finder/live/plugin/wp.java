package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import com.tencent.mm.R;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class wp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f108909d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f108910e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nr f108911f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f108912g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f108913h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f108914i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(int i16, int i17, nr nrVar, String str, String str2, di5.a aVar) {
        super(0);
        this.f108909d = i16;
        this.f108910e = i17;
        this.f108911f = nrVar;
        this.f108912g = str;
        this.f108913h = str2;
        this.f108914i = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        di5.a aVar;
        fe2.l5 startUIC;
        int i16 = this.f108910e;
        nr nrVar = this.f108911f;
        int i17 = this.f108909d;
        if (i17 == 0 && i16 == 0) {
            jp1 jp1Var = ((zd2.x0) nrVar.P0(zd2.x0.class)).f444317q;
            if (jp1Var != null) {
                qb2.rc.b(qb2.rc.f334874a, nrVar.f107612p, jp1Var.getLong(0), qb2.qc.f334837n, false, 8, null);
            }
        } else {
            String str = this.f108912g;
            if (i16 == -200016) {
                nrVar.X = str;
                Bundle bundle = new Bundle();
                String str2 = this.f108913h;
                bundle.putString("PARAM_FINDER_LIVE_URL", str2);
                bundle.putString("PARAM_FINDER_LIVE_COMMENT", str);
                nrVar.f107612p.statusChange(aj0.b.Q2, bundle);
                if (!(str2 == null || str2.length() == 0)) {
                    if (nrVar.v0()) {
                        nrVar.R0().forceScreenToPortrait();
                        nrVar.R0().post(new vp(nrVar, str2));
                    } else {
                        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = nrVar.R0();
                        td2.c cVar = k0VarR0 instanceof td2.c ? (td2.c) k0VarR0 : null;
                        if (cVar != null && (startUIC = cVar.getStartUIC()) != null) {
                            startUIC.X(str2);
                        }
                    }
                }
            } else if (i16 == -200014) {
                ((zd2.v0) nrVar.P0(zd2.v0.class)).f444214s = false;
                Bundle bundle2 = new Bundle();
                bundle2.putString("PARAM_FINDER_LIVE_COMMENT", str);
                nrVar.f107612p.statusChange(aj0.b.R2, bundle2);
                tw4.u7.makeText(nrVar.f3734d.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ebz), 0).show();
            } else if (i16 == -200031) {
                ((zd2.v0) nrVar.P0(zd2.v0.class)).f444232v = false;
            } else if (i16 == -200015 || i16 == -200018) {
                Bundle bundle3 = new Bundle();
                bundle3.putString("PARAM_FINDER_LIVE_COMMENT", str);
                nrVar.f107612p.statusChange(aj0.b.R2, bundle3);
            } else if (i16 == -200251) {
                y62.se seVar = (y62.se) nrVar.T0(y62.se.class);
                if (seVar != null) {
                    seVar.N3("dealWithErrCode");
                }
            } else if (i16 == -100075) {
                tw4.u7.makeText(nrVar.f3734d.getContext(), R.string.lom, 0).show();
            } else if (i17 != 0 && (aVar = this.f108914i) != null) {
                aVar.invoke();
            }
        }
        return oh5.f0.f319900a;
    }
}
