package com.tencent.mm.plugin.websearch;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.uk5;
import yb0.g3;

/* loaded from: classes.dex */
public class u implements h3 {

    /* renamed from: d */
    public final /* synthetic */ int f171619d;

    /* renamed from: e */
    public final /* synthetic */ String f171620e;

    /* renamed from: f */
    public final /* synthetic */ String f171621f;

    public u(d0 d0Var, int i16, String str, String str2) {
        this.f171619d = i16;
        this.f171620e = str;
        this.f171621f = str2;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        if (n1Var.getType() != 2608) {
            return 0;
        }
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.WebSearch.FTSWebSearchLogic", "getPoiInfo onSceneEnd errType:" + i16 + " errCode:" + i17 + " will retry", null);
            return 0;
        }
        if (oVar != null) {
            uk5 uk5Var = (uk5) oVar.f66621b.f66604a;
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            String str2 = uk5Var.f411708d;
            ((cj4.e) g3Var).getClass();
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(this.f171619d);
            y0VarA.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("searchId", this.f171620e);
            bundle.putString("poiId", this.f171621f);
            bundle.putString("json", str2);
            try {
                com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
                if (z0Var != null) {
                    z0Var.callback(145, bundle);
                }
            } catch (RemoteException e16) {
                m2.s("MicroMsg.MsgHandler", "onGetPoiReady exception" + e16.getMessage(), null);
            }
        }
        return 0;
    }
}
