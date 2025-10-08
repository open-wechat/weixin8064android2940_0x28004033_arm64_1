package com.tencent.mm.plugin.finder.feed;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class s3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f103108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b7 f103109e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f103110f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(LinkedList linkedList, b7 b7Var, sf2.y0 y0Var) {
        super(1);
        this.f103108d = linkedList;
        this.f103109e = b7Var;
        this.f103110f = y0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        pj0.r task = (pj0.r) obj;
        kotlin.jvm.internal.o.g(task, "task");
        ah0.v.V(new r3(this.f103108d, this.f103109e, task, this.f103110f));
        return oh5.f0.f319900a;
    }
}
