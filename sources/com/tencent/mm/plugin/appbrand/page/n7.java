package com.tencent.mm.plugin.appbrand.page;

/* loaded from: classes8.dex */
public class n7 extends qe1.w {
    public n7(h7 h7Var) {
    }

    @Override // qe1.w
    public void a(String str, qe1.y yVar) {
        super.a(str, yVar);
        com.tencent.mm.sdk.platformtools.m2.e("IconLoadErrorHandler ", "load icon fail: " + str, null);
    }
}
