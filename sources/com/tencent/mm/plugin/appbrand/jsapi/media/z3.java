package com.tencent.mm.plugin.appbrand.jsapi.media;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class z3 implements ln.j {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.c0 f77318a;

    /* renamed from: b */
    public final /* synthetic */ int f77319b;

    /* renamed from: c */
    public final /* synthetic */ a4 f77320c;

    public z3(a4 a4Var, com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var, int i16) {
        this.f77320c = a4Var;
        this.f77318a = c0Var;
        this.f77319b = i16;
    }

    @Override // ln.j
    public void a(int i16, String str, ArrayList arrayList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMessageFile", "resultCode:%d filePaths:%s", Integer.valueOf(i16), arrayList);
        if (i16 == -1) {
            zc1.k0.a().postToWorker(new y3(this, arrayList));
            return;
        }
        a4 a4Var = this.f77320c;
        int i17 = this.f77319b;
        com.tencent.mm.plugin.appbrand.jsapi.c0 c0Var = this.f77318a;
        if (i16 == 0) {
            c0Var.a(i17, a4Var.o("fail:cancel"));
            return;
        }
        if (i16 != 1) {
            return;
        }
        if (x8.K0(str)) {
            c0Var.a(i17, a4Var.o("fail"));
            return;
        }
        c0Var.a(i17, a4Var.o("fail:" + str));
    }
}
