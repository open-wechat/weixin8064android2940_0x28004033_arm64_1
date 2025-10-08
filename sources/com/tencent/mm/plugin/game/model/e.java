package com.tencent.mm.plugin.game.model;

import android.content.Context;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.pluginsdk.model.app.t4;

/* loaded from: classes4.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f131836d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.m f131837e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f131838f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ t4 f131839g;

    public e(Context context, com.tencent.mm.pluginsdk.model.app.m mVar, WXMediaMessage wXMediaMessage, t4 t4Var) {
        this.f131836d = context;
        this.f131837e = mVar;
        this.f131838f = wXMediaMessage;
        this.f131839g = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        Context context = this.f131836d;
        com.tencent.mm.pluginsdk.model.app.m mVar = this.f131837e;
        String str = mVar.field_packageName;
        WXMediaMessage wXMediaMessage = this.f131838f;
        String str2 = mVar.field_appId;
        String str3 = mVar.field_openId;
        t4 t4Var = this.f131839g;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.w.v(context, str, wXMediaMessage, str2, str3, 0, t4Var, null);
    }
}
