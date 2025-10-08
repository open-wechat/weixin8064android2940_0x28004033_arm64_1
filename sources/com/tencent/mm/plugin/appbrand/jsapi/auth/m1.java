package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.ArrayList;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class m1 implements kb1.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f75170a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f75171b;

    public m1(y yVar, kotlinx.coroutines.q qVar) {
        this.f75170a = yVar;
        this.f75171b = qVar;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList resultData, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(resultData, "resultData");
        y yVar = this.f75170a;
        if (i16 == 1) {
            yVar.a(z16, 0);
        } else if (i16 == 2) {
            yVar.a(z16, 1);
        } else if (i16 == 3) {
            yVar.a(z16, 2);
        }
        kotlinx.coroutines.q qVar = this.f75171b;
        if (((kotlinx.coroutines.r) qVar).m()) {
            qVar.resumeWith(Result.m311constructorimpl(new i1(i16, null, resultData, z16, 2, null)));
        }
    }
}
