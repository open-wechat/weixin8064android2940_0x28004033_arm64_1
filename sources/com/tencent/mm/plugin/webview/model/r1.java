package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import android.os.Bundle;
import wq4.sl4;

/* loaded from: classes6.dex */
public class r1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.webview.stub.v0 f173009a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q1 f173010b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f173011c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f173012d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f173013e;

    public r1(com.tencent.mm.plugin.webview.stub.v0 v0Var, q1 q1Var, boolean z16, Context context, h2 h2Var) {
        this.f173009a = v0Var;
        this.f173010b = q1Var;
        this.f173011c = z16;
        this.f173012d = context;
        this.f173013e = h2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OauthAuthorizeLogic", "onSceneEnd doOauthAuthorizeConfirm errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (this.f173009a == null || this.f173010b == null || !this.f173011c) {
            return;
        }
        Bundle bundle = new Bundle();
        if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof sl4)) {
            g2.b(false, str, bundle, this.f173012d, this.f173013e, this.f173010b);
        } else {
            bundle.putString("redirect_url", ((sl4) fVar).f410002d);
            g2.b(true, str, bundle, this.f173012d, this.f173013e, this.f173010b);
        }
    }
}
