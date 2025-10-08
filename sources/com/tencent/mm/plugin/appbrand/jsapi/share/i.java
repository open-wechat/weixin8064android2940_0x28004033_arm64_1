package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.zr5;

/* loaded from: classes6.dex */
public class i implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ Intent f78254a;

    /* renamed from: b */
    public final /* synthetic */ q f78255b;

    /* renamed from: c */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78256c;

    /* renamed from: d */
    public final /* synthetic */ int f78257d;

    /* renamed from: e */
    public final /* synthetic */ y f78258e;

    public i(y yVar, Intent intent, q qVar, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f78258e = yVar;
        this.f78254a = intent;
        this.f78255b = qVar;
        this.f78256c = c0Var;
        this.f78257d = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        com.tencent.mm.protobuf.f fVar;
        y yVar = this.f78258e;
        int i18 = this.f78257d;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78256c;
        if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof zr5)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", "shareTransId fail, convert openId to username fail", null);
            c0Var.a(i18, yVar.o("fail:convert openId to username fail"));
            return;
        }
        zr5 zr5Var = (zr5) fVar;
        if (zr5Var.f416353d.f414596d == 0 && !x8.K0(zr5Var.f416354e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareAppMessageBase", "shareTransId success, username:%s", zr5Var.f416354e);
            String str2 = zr5Var.f416354e;
            Intent intent = this.f78254a;
            intent.putExtra("Select_Conv_User", str2);
            intent.putExtra("KSendWording", this.f78255b.f78319a.getResources().getString(R.string.a4x));
            this.f78258e.M(this.f78256c, this.f78257d, this.f78255b, this.f78254a, true);
            return;
        }
        if (x8.K0(zr5Var.f416353d.f414597e)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", "shareTransId fail, response username is null", null);
            c0Var.a(i18, yVar.o("fail:response username is null"));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShareAppMessageBase", "shareTransId fail, response error msg:%s", zr5Var.f416353d.f414597e);
            c0Var.a(i18, yVar.o("fail:" + zr5Var.f416353d.f414597e));
        }
    }
}
