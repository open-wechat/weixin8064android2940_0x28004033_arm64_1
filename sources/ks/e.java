package ks;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class e extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f293820d;

    /* renamed from: e, reason: collision with root package name */
    public Object f293821e;

    /* renamed from: f, reason: collision with root package name */
    public Object f293822f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f293823g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ i f293824h;

    /* renamed from: i, reason: collision with root package name */
    public int f293825i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(i iVar, Continuation continuation) {
        super(continuation);
        this.f293824h = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293823g = obj;
        this.f293825i |= Integer.MIN_VALUE;
        return this.f293824h.b(null, null, null, this);
    }
}
