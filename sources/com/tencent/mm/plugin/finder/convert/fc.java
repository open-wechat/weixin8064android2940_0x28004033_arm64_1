package com.tencent.mm.plugin.finder.convert;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class fc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f97763d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f97764e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f97765f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f97766g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fc(od odVar, List list, List list2, float f16) {
        super(1);
        this.f97763d = odVar;
        this.f97764e = list;
        this.f97765f = list2;
        this.f97766g = f16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList curLikeList = (LinkedList) obj;
        kotlin.jvm.internal.o.g(curLikeList, "curLikeList");
        w7 w7Var = od.N;
        this.f97763d.z0(curLikeList, this.f97764e, this.f97765f, this.f97766g);
        return oh5.f0.f319900a;
    }
}
