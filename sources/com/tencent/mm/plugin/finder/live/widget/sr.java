package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sr extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f113149d;

    /* renamed from: e, reason: collision with root package name */
    public Object f113150e;

    /* renamed from: f, reason: collision with root package name */
    public Object f113151f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f113152g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zs f113153h;

    /* renamed from: i, reason: collision with root package name */
    public int f113154i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr(zs zsVar, Continuation continuation) {
        super(continuation);
        this.f113153h = zsVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f113152g = obj;
        this.f113154i |= Integer.MIN_VALUE;
        return zs.Q(this.f113153h, null, this);
    }
}
