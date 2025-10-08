package com.tencent.mm.plugin.finder.uniComments;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class v2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f122657d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f122658e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ fm2.i f122659f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(LinkedList linkedList, q3 q3Var, fm2.i iVar) {
        super(1);
        this.f122657d = linkedList;
        this.f122658e = q3Var;
        this.f122659f = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        ah0.v.V(new u2(this.f122657d, this.f122658e, task, this.f122659f));
        return oh5.f0.f319900a;
    }
}
