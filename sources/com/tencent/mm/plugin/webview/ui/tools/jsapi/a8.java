package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.os.Bundle;
import android.os.RemoteException;
import wq4.hu6;

/* loaded from: classes.dex */
public class a8 implements com.tencent.mm.modelbase.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f174865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f174866e;

    public a8(y0 y0Var, long j16) {
        this.f174866e = y0Var;
        this.f174865d = j16;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUxSearchOpLog rsp errType %d,errCode %d,errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        hu6 hu6Var = (hu6) oVar.f66621b.f66604a;
        Bundle bundle = new Bundle();
        bundle.putLong("reqId", this.f174865d);
        bundle.putInt("ret", i17);
        com.tencent.mm.protobuf.g gVar = hu6Var.f401076d;
        if (gVar != null) {
            gVar.i();
            bundle.putString("json", hu6Var.f401076d.i());
        }
        try {
            com.tencent.mm.plugin.webview.stub.z0 z0Var = this.f174866e.f175455x;
            if (z0Var != null) {
                z0Var.callback(147, bundle);
            }
        } catch (RemoteException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MsgHandler", e16, "", new Object[0]);
        }
        return 0;
    }
}
