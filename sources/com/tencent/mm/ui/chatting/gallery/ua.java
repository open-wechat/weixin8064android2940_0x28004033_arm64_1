package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ua extends vh5.d {

    /* renamed from: d */
    public Object f189411d;

    /* renamed from: e */
    public /* synthetic */ Object f189412e;

    /* renamed from: f */
    public final /* synthetic */ wa f189413f;

    /* renamed from: g */
    public int f189414g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua(wa waVar, Continuation continuation) {
        super(continuation);
        this.f189413f = waVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f189412e = obj;
        this.f189414g |= Integer.MIN_VALUE;
        return this.f189413f.emit(null, this);
    }
}
