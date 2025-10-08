package androidx.compose.ui.platform;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class e0 extends vh5.d {

    /* renamed from: d */
    public Object f6226d;

    /* renamed from: e */
    public Object f6227e;

    /* renamed from: f */
    public Object f6228f;

    /* renamed from: g */
    public /* synthetic */ Object f6229g;

    /* renamed from: h */
    public final /* synthetic */ x f6230h;

    /* renamed from: i */
    public int f6231i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(x xVar, Continuation continuation) {
        super(continuation);
        this.f6230h = xVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f6229g = obj;
        this.f6231i |= Integer.MIN_VALUE;
        return this.f6230h.a(this);
    }
}
