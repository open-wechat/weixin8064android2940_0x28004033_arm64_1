package de2;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f210336d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f210337e;

    /* renamed from: f, reason: collision with root package name */
    public Object f210338f;

    /* renamed from: g, reason: collision with root package name */
    public Object f210339g;

    /* renamed from: h, reason: collision with root package name */
    public Object f210340h;

    /* renamed from: i, reason: collision with root package name */
    public Object f210341i;

    /* renamed from: m, reason: collision with root package name */
    public Object f210342m;

    /* renamed from: n, reason: collision with root package name */
    public Object f210343n;

    /* renamed from: o, reason: collision with root package name */
    public int f210344o;

    /* renamed from: p, reason: collision with root package name */
    public int f210345p;

    /* renamed from: q, reason: collision with root package name */
    public int f210346q;

    /* renamed from: r, reason: collision with root package name */
    public int f210347r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210348s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ boolean f210349t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ k4 f210350u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ int f210351v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ boolean f210352w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ di5.l f210353x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b4(xd2.p pVar, boolean z16, k4 k4Var, int i16, boolean z17, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f210348s = pVar;
        this.f210349t = z16;
        this.f210350u = k4Var;
        this.f210351v = i16;
        this.f210352w = z17;
        this.f210353x = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b4(this.f210348s, this.f210349t, this.f210350u, this.f210351v, this.f210352w, this.f210353x, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0187 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x011d -> B:35:0x0124). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.b4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
