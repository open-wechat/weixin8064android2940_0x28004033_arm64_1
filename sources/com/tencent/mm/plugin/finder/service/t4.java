package com.tencent.mm.plugin.finder.service;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t4 extends vh5.d {

    /* renamed from: d */
    public Object f118775d;

    /* renamed from: e */
    public Object f118776e;

    /* renamed from: f */
    public Object f118777f;

    /* renamed from: g */
    public Object f118778g;

    /* renamed from: h */
    public Object f118779h;

    /* renamed from: i */
    public /* synthetic */ Object f118780i;

    /* renamed from: m */
    public final /* synthetic */ v4 f118781m;

    /* renamed from: n */
    public int f118782n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(v4 v4Var, Continuation continuation) {
        super(continuation);
        this.f118781m = v4Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f118780i = obj;
        this.f118782n |= Integer.MIN_VALUE;
        return this.f118781m.aa(null, null, null, null, null, null, this);
    }
}
