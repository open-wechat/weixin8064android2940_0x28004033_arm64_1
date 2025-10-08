package oo;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes4.dex */
public final class a extends d {

    /* renamed from: d, reason: collision with root package name */
    public Object f321156d;

    /* renamed from: e, reason: collision with root package name */
    public long f321157e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f321158f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f321159g;

    /* renamed from: h, reason: collision with root package name */
    public int f321160h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f321159g = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f321158f = obj;
        this.f321160h |= Integer.MIN_VALUE;
        return this.f321159g.a(null, null, this);
    }
}
