package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.sl4;

/* loaded from: classes6.dex */
public final class w2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f173095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f173096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.o f173097f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b3 f173098g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a3 f173099h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f173100i;

    public w2(int i16, int i17, com.tencent.mm.modelbase.o oVar, b3 b3Var, a3 a3Var, String str) {
        this.f173095d = i16;
        this.f173096e = i17;
        this.f173097f = oVar;
        this.f173098g = b3Var;
        this.f173099h = a3Var;
        this.f173100i = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f173095d;
        b3 b3Var = this.f173098g;
        if (i16 != 0 || this.f173096e != 0) {
            try {
                tw4.e1.s((Context) this.f173099h.f172728a.get(), this.f173100i, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.l8b), new v2(b3Var));
                return;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OauthMultiAccountMgr", "showAlert ex " + e16.getMessage(), null);
                return;
            }
        }
        com.tencent.mm.protobuf.f fVar = this.f173097f.f66621b.f66604a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.OauthAuthorizeConfirmResp");
        sl4 sl4Var = (sl4) fVar;
        if (x8.K0(sl4Var.f410002d)) {
            b3Var.c();
            return;
        }
        String redirect_url = sl4Var.f410002d;
        kotlin.jvm.internal.o.f(redirect_url, "redirect_url");
        b3.b(b3Var, redirect_url);
    }
}
