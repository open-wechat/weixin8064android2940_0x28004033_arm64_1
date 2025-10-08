package com.tencent.mm.plugin.finder.assist;

import java.util.LinkedList;
import wq4.lx3;
import wq4.yl;

/* loaded from: classes3.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f96950d = new o0();

    public o0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lx3 lx3Var = (lx3) obj;
        StringBuilder sb6 = new StringBuilder("liveId:");
        sb6.append(lx3Var.f404492d);
        sb6.append(", boxContext: ");
        LinkedList boxContextList = lx3Var.f404493e;
        kotlin.jvm.internal.o.f(boxContextList, "boxContextList");
        yl ylVar = (yl) ph5.n0.X(boxContextList);
        sb6.append(ylVar != null ? p0.f96971a.b(ylVar) : null);
        return sb6.toString();
    }
}
