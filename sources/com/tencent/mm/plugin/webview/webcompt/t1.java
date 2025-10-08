package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import qo4.i2;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f177739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f177740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i2 f177741f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f177742g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f177743h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f177744i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(LinkedList linkedList, y1 y1Var, i2 i2Var, String str, String str2, kotlin.jvm.internal.c0 c0Var) {
        super(0);
        this.f177739d = linkedList;
        this.f177740e = y1Var;
        this.f177741f = i2Var;
        this.f177742g = str;
        this.f177743h = str2;
        this.f177744i = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        try {
            LinkedList<zr3> linkedList = this.f177739d;
            y1 y1Var = this.f177740e;
            i2 performanceHelper = this.f177741f;
            String str = this.f177742g;
            String str2 = this.f177743h;
            kotlin.jvm.internal.c0 c0Var = this.f177744i;
            for (zr3 zr3Var : linkedList) {
                if (y1Var.f177765e.containsKey(zr3Var.f416346d)) {
                    f1 f1VarC = y1Var.c();
                    f1VarC.getClass();
                    kotlin.jvm.internal.o.g(performanceHelper, "performanceHelper");
                    k0 k0Var = (k0) f1VarC.k().get(zr3Var.f416346d);
                    if (k0Var != null) {
                        f1VarC.c(k0Var.a(), zr3Var, performanceHelper.f338522a, false);
                    }
                } else {
                    HashMap map = y1Var.f177765e;
                    String name = zr3Var.f416346d;
                    kotlin.jvm.internal.o.f(name, "name");
                    map.put(name, zr3Var);
                    y1Var.c().d(str, str2, zr3Var, performanceHelper, c0Var.f292771d);
                    y1Var.c().f177623b.f177722a.add(Long.valueOf(zr3Var.f416350h));
                }
            }
        } catch (Exception e16) {
            h0 h0Var = f1.f177608e;
            m2.n("MicroMsg.WebComponent", e16, "config webcompt", new Object[0]);
        }
        return oh5.f0.f319900a;
    }
}
