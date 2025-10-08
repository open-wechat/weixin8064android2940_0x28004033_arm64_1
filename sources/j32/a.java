package j32;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public long f276511d;

    /* renamed from: e */
    public Object f276512e;

    /* renamed from: f */
    public /* synthetic */ Object f276513f;

    /* renamed from: g */
    public final /* synthetic */ b f276514g;

    /* renamed from: h */
    public int f276515h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f276514g = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f276513f = obj;
        this.f276515h |= Integer.MIN_VALUE;
        return this.f276514g.b(this);
    }
}
