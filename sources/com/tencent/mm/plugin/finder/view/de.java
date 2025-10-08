package com.tencent.mm.plugin.finder.view;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class de extends vh5.d {

    /* renamed from: d */
    public Object f124044d;

    /* renamed from: e */
    public Object f124045e;

    /* renamed from: f */
    public boolean f124046f;

    /* renamed from: g */
    public /* synthetic */ Object f124047g;

    /* renamed from: h */
    public final /* synthetic */ FinderNPSFrameLayout f124048h;

    /* renamed from: i */
    public int f124049i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de(FinderNPSFrameLayout finderNPSFrameLayout, Continuation continuation) {
        super(continuation);
        this.f124048h = finderNPSFrameLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f124047g = obj;
        this.f124049i |= Integer.MIN_VALUE;
        return FinderNPSFrameLayout.a(this.f124048h, null, false, this);
    }
}
