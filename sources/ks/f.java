package ks;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class f extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public Object f293826d;

    /* renamed from: e, reason: collision with root package name */
    public Object f293827e;

    /* renamed from: f, reason: collision with root package name */
    public Object f293828f;

    /* renamed from: g, reason: collision with root package name */
    public Object f293829g;

    /* renamed from: h, reason: collision with root package name */
    public Object f293830h;

    /* renamed from: i, reason: collision with root package name */
    public Object f293831i;

    /* renamed from: m, reason: collision with root package name */
    public /* synthetic */ Object f293832m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ i f293833n;

    /* renamed from: o, reason: collision with root package name */
    public int f293834o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar, Continuation continuation) {
        super(continuation);
        this.f293833n = iVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f293832m = obj;
        this.f293834o |= Integer.MIN_VALUE;
        return this.f293833n.d(null, null, null, this);
    }
}
