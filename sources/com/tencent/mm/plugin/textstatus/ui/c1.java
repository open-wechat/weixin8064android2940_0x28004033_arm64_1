package com.tencent.mm.plugin.textstatus.ui;

import java.util.Map;

/* loaded from: classes10.dex */
public final class c1 implements oq1.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f163815a;

    public c1(e1 e1Var) {
        this.f163815a = e1Var;
    }

    @Override // oq1.b
    public final void a(long j16, String str, Map map) {
        e1 e1Var = this.f163815a;
        String str2 = e1Var.f163892f;
        f64.o oVar = f64.o.f226133a;
        String str3 = e1Var.U;
        if (str3 == null) {
            str3 = "";
        }
        f64.o.f(oVar, 31L, str3, null, 0L, null, 0L, 60, null);
        e1Var.r();
    }
}
