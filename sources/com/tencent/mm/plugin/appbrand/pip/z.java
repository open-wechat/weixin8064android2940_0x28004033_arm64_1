package com.tencent.mm.plugin.appbrand.pip;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.o4;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.page.qd;
import com.tencent.mm.plugin.appbrand.page.r4;
import com.tencent.mm.plugin.appbrand.page.u2;
import java.util.concurrent.Callable;

/* loaded from: classes8.dex */
public class z implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f82473d;

    public z(b0 b0Var) {
        this.f82473d = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public p5 a(g3 g3Var, String str) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean b(String str, qd qdVar, g3 g3Var, r4 r4Var) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean c(p5 p5Var, String str) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public u2 d(String str, qd qdVar, g3 g3Var, Callable callable) {
        b0 b0Var = this.f82473d;
        if (b0.a(b0Var, str, qdVar)) {
            return b0Var.f82332a.f82435n;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.o4
    public boolean e(String str) {
        return false;
    }
}
