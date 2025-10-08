package er0;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f223262d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f223263e;

    /* renamed from: f, reason: collision with root package name */
    public int f223264f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, Continuation continuation) {
        super(continuation);
        this.f223263e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f223262d = obj;
        this.f223264f |= Integer.MIN_VALUE;
        Object objA = k.a(this.f223263e, 0.0d, 0.0d, this);
        return objA == uh5.a.f373049d ? objA : Result.m310boximpl(objA);
    }
}
