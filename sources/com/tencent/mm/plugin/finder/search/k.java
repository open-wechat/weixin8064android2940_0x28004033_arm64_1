package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderContactSearchIncludeFollowUI f118301d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(FinderContactSearchIncludeFollowUI finderContactSearchIncludeFollowUI) {
        super(1);
        this.f118301d = finderContactSearchIncludeFollowUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((q32.a) ((oh5.n) a20.Ka).getValue()).p()).booleanValue()) {
            ah0.v.V(new j(this.f118301d));
        }
        return oh5.f0.f319900a;
    }
}
