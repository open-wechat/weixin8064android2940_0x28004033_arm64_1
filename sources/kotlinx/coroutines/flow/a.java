package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public Object f292836d;

    /* renamed from: e */
    public /* synthetic */ Object f292837e;

    /* renamed from: f */
    public final /* synthetic */ b f292838f;

    /* renamed from: g */
    public int f292839g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f292838f = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f292837e = obj;
        this.f292839g |= Integer.MIN_VALUE;
        return this.f292838f.a(null, this);
    }
}
