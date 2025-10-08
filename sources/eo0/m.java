package eo0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class m extends vh5.d {

    /* renamed from: d */
    public Object f222399d;

    /* renamed from: e */
    public Object f222400e;

    /* renamed from: f */
    public long f222401f;

    /* renamed from: g */
    public float f222402g;

    /* renamed from: h */
    public /* synthetic */ Object f222403h;

    /* renamed from: i */
    public final /* synthetic */ r f222404i;

    /* renamed from: m */
    public int f222405m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, Continuation continuation) {
        super(continuation);
        this.f222404i = rVar;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f222403h = obj;
        this.f222405m |= Integer.MIN_VALUE;
        return this.f222404i.c(null, null, 0L, 0.0f, this);
    }
}
