package j12;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f276004d;

    /* renamed from: e */
    public final /* synthetic */ t f276005e;

    /* renamed from: f */
    public int f276006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(t tVar, Continuation continuation) {
        super(continuation);
        this.f276005e = tVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f276004d = obj;
        this.f276006f |= Integer.MIN_VALUE;
        Object objY = this.f276005e.Y(null, this);
        return objY == uh5.a.f373049d ? objY : Result.m310boximpl(objY);
    }
}
