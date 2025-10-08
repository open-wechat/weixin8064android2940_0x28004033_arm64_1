package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.luggage.ipc.JsApiMMTask;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public abstract class r5 extends zc.c {
    @Override // zc.c
    public void a(zc.b bVar) {
        String name = getClass().getName();
        int i16 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j(name, "gamelog.jsapi, webview, invoke", null);
        if (c() == 1) {
            JsApiMMTask jsApiMMTask = new JsApiMMTask();
            jsApiMMTask.f172198f = bVar;
            jsApiMMTask.f172200h = getClass().getName();
            jsApiMMTask.f172199g = bVar.f443392b.f380908c.toString();
            jsApiMMTask.d();
            return;
        }
        if (c() != 2) {
            e(bVar);
            return;
        }
        Bundle bundle = new Bundle();
        p5 p5Var = new p5(this, bVar);
        bundle.putString("jsapi_name", getClass().getName());
        bundle.putString("data", bVar.f443392b.f380908c.toString());
        if (bVar.f443392b.f380908c.optLong("liteCallbackId", 0L) != 0) {
            new lj4.k().a(((zc.a) bVar.f443391a).getContext(), bundle, p5Var);
        } else {
            lj4.g.a((MMActivity) ((zc.a) bVar.f443391a).getContext(), bundle, lj4.k.class, p5Var);
        }
    }

    public abstract int c();

    public abstract void d(Context context, String str, q5 q5Var);

    public abstract void e(zc.b bVar);
}
