package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class db extends vh5.d {

    /* renamed from: d */
    public Object f111555d;

    /* renamed from: e */
    public Object f111556e;

    /* renamed from: f */
    public Object f111557f;

    /* renamed from: g */
    public int f111558g;

    /* renamed from: h */
    public /* synthetic */ Object f111559h;

    /* renamed from: i */
    public final /* synthetic */ jb f111560i;

    /* renamed from: m */
    public int f111561m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(jb jbVar, Continuation continuation) {
        super(continuation);
        this.f111560i = jbVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f111559h = obj;
        this.f111561m |= Integer.MIN_VALUE;
        return jb.R(this.f111560i, 0, this);
    }
}
