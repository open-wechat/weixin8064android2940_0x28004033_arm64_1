package com.tencent.mm.plugin.finder.feed;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class uf extends vh5.d {

    /* renamed from: d */
    public Object f103311d;

    /* renamed from: e */
    public Object f103312e;

    /* renamed from: f */
    public Object f103313f;

    /* renamed from: g */
    public Object f103314g;

    /* renamed from: h */
    public /* synthetic */ Object f103315h;

    /* renamed from: i */
    public final /* synthetic */ wf f103316i;

    /* renamed from: m */
    public int f103317m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uf(wf wfVar, Continuation continuation) {
        super(continuation);
        this.f103316i = wfVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f103315h = obj;
        this.f103317m |= Integer.MIN_VALUE;
        return this.f103316i.b(null, null, this);
    }
}
