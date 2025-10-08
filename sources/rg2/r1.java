package rg2;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class r1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f345796d;

    /* renamed from: e, reason: collision with root package name */
    public Object f345797e;

    /* renamed from: f, reason: collision with root package name */
    public Object f345798f;

    /* renamed from: g, reason: collision with root package name */
    public Object f345799g;

    /* renamed from: h, reason: collision with root package name */
    public int f345800h;

    /* renamed from: i, reason: collision with root package name */
    public int f345801i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ z1 f345802m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f345803n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(z1 z1Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f345802m = z1Var;
        this.f345803n = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r1(this.f345802m, this.f345803n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e7, code lost:
    
        if (r13 >= r10.f345887m.size()) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e9, code lost:
    
        r8 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ea, code lost:
    
        rg2.z1.c(r10, r8);
        r2.f345797e = r10;
        r2.f345798f = r9;
        r2.f345799g = r14;
        r2.f345796d = r6;
        r2.f345800h = r13;
        r2.f345801i = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ff, code lost:
    
        if (kotlinx.coroutines.j1.b(500, r2) != r1) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0101, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0102, code lost:
    
        r8 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0131  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x008c -> B:62:0x0123). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00af -> B:62:0x0123). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00b3 -> B:62:0x0123). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00be -> B:62:0x0123). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x0102 -> B:58:0x0103). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rg2.r1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
