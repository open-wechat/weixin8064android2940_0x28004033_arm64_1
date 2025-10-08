package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ny extends vh5.d {

    /* renamed from: d */
    public Object f112648d;

    /* renamed from: e */
    public /* synthetic */ Object f112649e;

    /* renamed from: f */
    public final /* synthetic */ qy f112650f;

    /* renamed from: g */
    public int f112651g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny(qy qyVar, Continuation continuation) {
        super(continuation);
        this.f112650f = qyVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f112649e = obj;
        this.f112651g |= Integer.MIN_VALUE;
        return qy.Q(this.f112650f, this);
    }
}
