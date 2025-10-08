package bh2;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f15901d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f15902e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f15903f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f15904g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ fc5.e f15905h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f0 f15906i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ dc5.h f15907m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ float f15908n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f15909o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c0 f15910p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(boolean z16, String str, fc5.e eVar, f0 f0Var, dc5.h hVar, float f16, boolean z17, c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f15903f = z16;
        this.f15904g = str;
        this.f15905h = eVar;
        this.f15906i = f0Var;
        this.f15907m = hVar;
        this.f15908n = f16;
        this.f15909o = z17;
        this.f15910p = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f fVar = new f(this.f15903f, this.f15904g, this.f15905h, this.f15906i, this.f15907m, this.f15908n, this.f15909o, this.f15910p, continuation);
        fVar.f15902e = obj;
        return fVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bh2.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
