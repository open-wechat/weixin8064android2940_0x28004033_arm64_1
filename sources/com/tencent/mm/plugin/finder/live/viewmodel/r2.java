package com.tencent.mm.plugin.finder.live.viewmodel;

import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.dt1;
import wq4.ns0;

/* loaded from: classes.dex */
public final class r2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f110904d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110905e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f110906f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(m82.h hVar, Continuation continuation, kotlin.jvm.internal.c0 c0Var, z2 z2Var) {
        super(2, continuation);
        this.f110904d = hVar;
        this.f110905e = c0Var;
        this.f110906f = z2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r2(this.f110904d, continuation, this.f110905e, this.f110906f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r2 r2Var = (r2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        dt1 dt1Var = (dt1) ((m82.i) this.f110904d).f303345b;
        this.f110905e.f292771d = true;
        z2 z2Var = this.f110906f;
        com.tencent.mm.sdk.platformtools.m2.j(z2Var.f111084d, "modify visible info success", null);
        LinkedList list = dt1Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getRet_list(...)");
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            boolean z16 = false;
            if (((ns0) next).getInteger(0) == 20) {
                z16 = true;
            }
            if (z16) {
                break;
            }
        }
        ns0 ns0Var = (ns0) next;
        if (ns0Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j(z2Var.f111084d, "modify visible info result: " + ns0Var.getInteger(1) + " msg: " + ns0Var.getString(2), null);
        }
        return oh5.f0.f319900a;
    }
}
