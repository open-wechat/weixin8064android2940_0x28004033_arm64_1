package fe2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f228050d;

    /* renamed from: e, reason: collision with root package name */
    public Object f228051e;

    /* renamed from: f, reason: collision with root package name */
    public int f228052f;

    /* renamed from: g, reason: collision with root package name */
    public int f228053g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f228054h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ l5 f228055i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f228056m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f228057n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f228058o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f228059p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ di5.l f228060q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c5(kotlin.jvm.internal.f0 f0Var, l5 l5Var, int i16, String str, String str2, boolean z16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f228054h = f0Var;
        this.f228055i = l5Var;
        this.f228056m = i16;
        this.f228057n = str;
        this.f228058o = str2;
        this.f228059p = z16;
        this.f228060q = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c5(this.f228054h, this.f228055i, this.f228056m, this.f228057n, this.f228058o, this.f228059p, this.f228060q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d3 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0087 -> B:22:0x0088). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.c5.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
