package vq;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes3.dex */
public final class a extends d {

    /* renamed from: d, reason: collision with root package name */
    public Object f385383d;

    /* renamed from: e, reason: collision with root package name */
    public Object f385384e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f385385f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b f385386g;

    /* renamed from: h, reason: collision with root package name */
    public int f385387h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f385386g = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f385385f = obj;
        this.f385387h |= Integer.MIN_VALUE;
        return b.c(this.f385386g, null, this);
    }
}
