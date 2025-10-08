package com.tencent.mm.plugin.appbrand.jsapi.contact;

import tw4.g4;
import tw4.o4;

/* loaded from: classes8.dex */
public class e implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String[] f75822d;

    public e(j jVar, String[] strArr) {
        this.f75822d = strArr;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        String[] strArr = this.f75822d;
        g4Var.f(0, strArr[0]);
        g4Var.f(1, strArr[1]);
    }
}
