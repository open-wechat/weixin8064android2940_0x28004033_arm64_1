package com.tencent.mm.plugin.finder.live.plugin;

import java.util.LinkedList;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f107348d;

    /* renamed from: e, reason: collision with root package name */
    public int f107349e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ mk0 f107350f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ LinkedList f107351g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lk0(mk0 mk0Var, LinkedList linkedList, Continuation continuation) {
        super(2, continuation);
        this.f107350f = mk0Var;
        this.f107351g = linkedList;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lk0(this.f107350f, this.f107351g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((lk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0131  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.lk0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
