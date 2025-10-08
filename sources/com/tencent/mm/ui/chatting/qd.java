package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.mm.opensdk.modelmsg.ShowMessageFromWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;

/* loaded from: classes7.dex */
public class qd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f190071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f190072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f190073f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f190074g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.t4 f190075h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ rd f190076i;

    public qd(rd rdVar, String str, String str2, WXMediaMessage wXMediaMessage, String str3, com.tencent.mm.pluginsdk.model.app.t4 t4Var) {
        this.f190076i = rdVar;
        this.f190071d = str;
        this.f190072e = str2;
        this.f190073f = wXMediaMessage;
        this.f190074g = str3;
        this.f190075h = t4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strD = this.f190071d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).getClass();
            strD = qd3.p.ya().d(this.f190072e);
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        rd rdVar = this.f190076i;
        Context context = rdVar.f190101a;
        ((cs.c) i0Var).getClass();
        ShowMessageFromWX.Req reqB = com.tencent.mm.pluginsdk.model.app.w.b(context, this.f190073f, strD);
        ds.i0 i0Var2 = (ds.i0) bv4.n0.c(ds.i0.class);
        Context context2 = rdVar.f190101a;
        String str = this.f190074g;
        String str2 = this.f190072e;
        pd pdVar = new pd(this, reqB);
        ((cs.c) i0Var2).getClass();
        com.tencent.mm.pluginsdk.model.app.w.w(context2, str, str2, reqB, 0, pdVar, null);
    }
}
