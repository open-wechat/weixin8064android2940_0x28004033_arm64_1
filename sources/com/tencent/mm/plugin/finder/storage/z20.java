package com.tencent.mm.plugin.finder.storage;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public final class z20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f120734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f120735e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z20(LinkedList linkedList, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f120734d = linkedList;
        this.f120735e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        return "[checkOldConv] status, total:" + this.f120734d.size() + ", failed:" + this.f120735e.f292775d;
    }
}
