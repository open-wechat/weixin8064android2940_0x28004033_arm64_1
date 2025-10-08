package com.tencent.mm.plugin.websearch;

import android.os.Bundle;
import android.os.RemoteException;
import com.tencent.mm.plugin.webview.ui.tools.jsapi.h8;
import com.tencent.mm.sdk.platformtools.m2;
import mh4.x1;
import yb0.g3;

/* loaded from: classes.dex */
public final class r implements mh4.d1 {

    /* renamed from: a */
    public static final r f171590a = new r();

    @Override // mh4.d1
    public final void a(x1 x1Var) {
        Object obj = x1Var.f305320d;
        if ((obj instanceof mh4.l1) && (x1Var.f305321e instanceof String)) {
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.websearch.api.NetSceneRequestModel");
            mh4.l1 l1Var = (mh4.l1) obj;
            g3 g3Var = (g3) bv4.n0.c(g3.class);
            int i16 = l1Var.f305210q;
            Object obj2 = x1Var.f305321e;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = l1Var.f305218y;
            ((cj4.e) g3Var).getClass();
            com.tencent.mm.plugin.webview.ui.tools.jsapi.y0 y0VarA = h8.a(i16);
            y0VarA.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("fts_key_json_data", (String) obj2);
            bundle.putString("fts_key_req_id", str);
            try {
                com.tencent.mm.plugin.webview.stub.z0 z0Var = y0VarA.f175455x;
                if (z0Var != null) {
                    z0Var.callback(127, bundle);
                }
            } catch (RemoteException e16) {
                m2.s("MicroMsg.MsgHandler", "onChatSearchDataReady exception" + e16.getMessage(), null);
            }
        }
    }
}
