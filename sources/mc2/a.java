package mc2;

import kotlin.coroutines.Continuation;
import vh5.d;

/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: d */
    public Object f303836d;

    /* renamed from: e */
    public /* synthetic */ Object f303837e;

    /* renamed from: f */
    public final /* synthetic */ b f303838f;

    /* renamed from: g */
    public int f303839g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(continuation);
        this.f303838f = bVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f303837e = obj;
        this.f303839g |= Integer.MIN_VALUE;
        return this.f303838f.b(this);
    }
}
