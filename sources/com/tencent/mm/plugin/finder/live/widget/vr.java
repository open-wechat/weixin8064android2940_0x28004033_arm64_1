package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class vr extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f113463d;

    /* renamed from: e, reason: collision with root package name */
    public Object f113464e;

    /* renamed from: f, reason: collision with root package name */
    public Object f113465f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f113466g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zs f113467h;

    /* renamed from: i, reason: collision with root package name */
    public int f113468i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr(zs zsVar, Continuation continuation) {
        super(continuation);
        this.f113467h = zsVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f113466g = obj;
        this.f113468i |= Integer.MIN_VALUE;
        return zs.R(this.f113467h, 0, this);
    }
}
