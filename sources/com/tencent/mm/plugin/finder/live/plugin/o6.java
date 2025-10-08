package com.tencent.mm.plugin.finder.live.plugin;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class o6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f107687d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o6(q7 q7Var) {
        super(1);
        this.f107687d = q7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            q7 q7Var = this.f107687d;
            aj0.c.e(q7Var.f107932p, aj0.b.f3831w3, null, 2, null);
            Iterator it = q7Var.M.f318653d.iterator();
            while (it.hasNext()) {
                ((com.tencent.mm.plugin.finder.live.view.j2) it.next()).f();
            }
            q7Var.f107942z.c();
        }
        return oh5.f0.f319900a;
    }
}
