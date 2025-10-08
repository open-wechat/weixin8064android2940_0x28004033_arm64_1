package xh1;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class a extends vh5.d {

    /* renamed from: d */
    public /* synthetic */ Object f423716d;

    /* renamed from: e */
    public final /* synthetic */ k f423717e;

    /* renamed from: f */
    public int f423718f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(k kVar, Continuation continuation) {
        super(continuation);
        this.f423717e = kVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f423716d = obj;
        this.f423718f |= Integer.MIN_VALUE;
        k.a(this.f423717e, null, null, this);
        return f0.f319900a;
    }
}
