package com.tencent.mm.plugin.websearch;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.TPOptionalID;
import org.json.JSONObject;
import yb0.g3;

/* loaded from: classes.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ p0 f171519d;

    /* renamed from: e */
    public final /* synthetic */ JSONObject f171520e;

    public f0(g0 g0Var, p0 p0Var, JSONObject jSONObject) {
        this.f171519d = p0Var;
        this.f171520e = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        p0 p0Var = this.f171519d;
        int i16 = p0Var.f171584s;
        if (i16 != 0) {
            m2.j("MicroMsg.WebSearch.FTSWebViewLogic", "historySearchResultListener callback\uff0c id %d", Integer.valueOf(i16));
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            int i17 = p0Var.f171584s;
            String string = this.f171520e.toString();
            ((cj4.e) g3Var).getClass();
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i17);
            y0VarA.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("data", string);
            try {
                com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
                if (z0Var != null) {
                    z0Var.callback(TPOptionalID.OPTION_ID_BEFORE_BOOL_ENABLE_ORIGINAL_VIDEO_INFO_CALLBACK_FROM_SURFACE_LISTENER, bundle);
                } else {
                    m2.j("MicroMsg.MsgHandler", "callbacker is null", null);
                }
            } catch (RemoteException e16) {
                m2.s("MicroMsg.MsgHandler", "onGetSearchHistory exception" + e16.getMessage(), null);
            }
        }
    }
}
