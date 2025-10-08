package com.tencent.mm.plugin.websearch;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.x1;
import yb0.g3;

/* loaded from: classes9.dex */
public class x implements mh4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f171691a;

    public x(d0 d0Var) {
        this.f171691a = d0Var;
    }

    @Override // mh4.d1
    public void a(x1 x1Var) {
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "handleCallback %s", x1Var);
        if (x1Var == null) {
            return;
        }
        int iIntValue = ((Integer) x1Var.f305320d).intValue();
        z zVar = (z) x1Var.f305321e;
        if (zVar == null) {
            return;
        }
        m2.j("MicroMsg.WebSearch.FTSWebSearchLogic", "calling back to webview, id %d, reqId %s,  %s", Integer.valueOf(iIntValue), zVar.f171707d, this.f171691a.f171497h);
        g3 g3Var = (g3) bv4.n0.c(g3.class);
        String str = zVar.f171705b;
        boolean z16 = zVar.f171706c;
        String str2 = zVar.f171707d;
        Bundle bundle = zVar.f171708e;
        ((cj4.e) g3Var).getClass();
        ik4.x xVarA = ik4.x.f270687h.a(iIntValue);
        if (xVarA != null) {
            ah0.v.V(new ik4.q(bundle, str, xVarA, str2, z16));
            return;
        }
        com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(iIntValue);
        y0VarA.getClass();
        Bundle bundle2 = new Bundle();
        bundle2.putString("fts_key_req_id", str2);
        bundle2.putString("fts_key_json_data", str);
        bundle2.putBoolean("fts_key_new_query", z16);
        if (bundle != null) {
            bundle2.putBundle("fts_key_data", bundle);
        }
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
            if (z0Var != null) {
                z0Var.callback(119, bundle2);
            }
        } catch (RemoteException e16) {
            m2.s("MicroMsg.MsgHandler", "onSearchDataReady exception" + e16.getMessage(), null);
        }
    }
}
