package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.o4;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.r4;
import com.tencent.mm.plugin.appbrand.page.u2;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class a0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o4 f82329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f82330e;

    public a0(b0 b0Var, o4 o4Var) {
        this.f82330e = b0Var;
        this.f82329d = o4Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public p5 a(g3 g3Var, String str) {
        return this.f82329d.a(g3Var, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean b(String str, qd qdVar, g3 g3Var, r4 r4Var) {
        return this.f82329d.b(str, qdVar, g3Var, r4Var);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean c(p5 p5Var, String str) {
        return this.f82329d.c(p5Var, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public u2 d(String str, qd qdVar, g3 g3Var, Callable callable) {
        b0 b0Var = this.f82330e;
        return b0.a(b0Var, str, qdVar) ? b0Var.f82332a.f82435n : this.f82329d.d(str, qdVar, g3Var, callable);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean e(String str) {
        return this.f82329d.e(str);
    }
}
