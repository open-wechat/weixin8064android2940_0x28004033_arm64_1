package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes6.dex */
public class yc implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ zc f79014d;

    public yc(zc zcVar) {
        this.f79014d = zcVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        if (iPCInteger == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "fav ipc callback data null", null);
            return;
        }
        int i16 = iPCInteger.f64404d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowImageOperateSheet", "fav result:%d", Integer.valueOf(i16));
        Context context = this.f79014d.f79041a.f78794c.getContext();
        if (i16 == 0 && (context instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.x3.h(new xc(this, context));
        }
    }
}
