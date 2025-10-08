package com.tencent.mm.plugin.finder.uniComments;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f122623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o0 f122624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122625f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(LinkedList linkedList, o0 o0Var, fm2.d dVar) {
        super(1);
        this.f122623d = linkedList;
        this.f122624e = o0Var;
        this.f122625f = dVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        ah0.v.V(new r(this.f122623d, this.f122624e, task, this.f122625f));
        return oh5.f0.f319900a;
    }
}
