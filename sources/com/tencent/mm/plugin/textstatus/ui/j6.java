package com.tencent.mm.plugin.textstatus.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j6 extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f164080d;

    /* renamed from: e, reason: collision with root package name */
    public int f164081e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k6 f164082f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(k6 k6Var, Continuation continuation) {
        super(continuation);
        this.f164082f = k6Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f164080d = obj;
        this.f164081e |= Integer.MIN_VALUE;
        return this.f164082f.emit(null, this);
    }
}
