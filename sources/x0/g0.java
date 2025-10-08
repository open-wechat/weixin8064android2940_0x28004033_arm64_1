package x0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g0 extends vh5.k implements di5.p {

    /* renamed from: e, reason: collision with root package name */
    public Object f418718e;

    /* renamed from: f, reason: collision with root package name */
    public Object f418719f;

    /* renamed from: g, reason: collision with root package name */
    public int f418720g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f418721h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f418722i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.p f418723m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.a f418724n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.a f418725o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(di5.l lVar, di5.p pVar, di5.a aVar, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f418722i = lVar;
        this.f418723m = pVar;
        this.f418724n = aVar;
        this.f418725o = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g0 g0Var = new g0(this.f418722i, this.f418723m, this.f418724n, this.f418725o, continuation);
        g0Var.f418721h = obj;
        return g0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((l2.c) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0076 -> B:20:0x0079). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.g0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
