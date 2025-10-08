package com.tencent.mm.plugin.webview.webcompt;

import wq4.dx6;

/* loaded from: classes6.dex */
public final class n1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ r1 f177677a;

    /* renamed from: b */
    public final /* synthetic */ String f177678b;

    public n1(r1 r1Var, String str) {
        this.f177677a = r1Var;
        this.f177678b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        String strC;
        String str2 = this.f177678b;
        r1 r1Var = this.f177677a;
        if (i16 == 0 && i17 == 0) {
            StringBuilder sb6 = new StringBuilder("WeixinWebCompt._callback(");
            sb6.append(a.c(str2));
            sb6.append(", ");
            com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.WebComptCommCgiResp");
            sb6.append(((dx6) fVar).f397750d);
            sb6.append(')');
            r1.a(r1Var, sb6.toString());
            return;
        }
        StringBuilder sb7 = new StringBuilder("WeixinWebCompt._callback(");
        sb7.append(a.c(str2));
        sb7.append(", {errType:");
        sb7.append(i16);
        sb7.append(", errCode:");
        sb7.append(i17);
        sb7.append(", errMsg:");
        if (str == null || (strC = a.c(str)) == null) {
            strC = "";
        }
        sb7.append(strC);
        sb7.append("})");
        r1.a(r1Var, sb7.toString());
        s1 s1Var = r1Var.f177705a.f177623b;
        if (s1Var != null) {
            s1Var.a(b.K);
        }
    }
}
