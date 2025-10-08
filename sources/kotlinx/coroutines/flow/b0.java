package kotlinx.coroutines.flow;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public Object f292849d;

    /* renamed from: e, reason: collision with root package name */
    public Object f292850e;

    /* renamed from: f, reason: collision with root package name */
    public int f292851f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f292852g;

    /* renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f292853h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.l f292854i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ j f292855m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(di5.l lVar, j jVar, Continuation continuation) {
        super(3, continuation);
        this.f292854i = lVar;
        this.f292855m = jVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        b0 b0Var = new b0(this.f292854i, this.f292855m, (Continuation) obj3);
        b0Var.f292852g = (kotlinx.coroutines.x0) obj;
        b0Var.f292853h = (k) obj2;
        return b0Var.invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:9|31|32|35|58|36|(1:38)|39|52|(1:54)(3:55|12|(10:14|(5:16|(1:18)|19|(1:21)(1:22)|(2:33|34)(1:(5:25|(1:27)|28|(1:30)|31)))|32|35|58|36|(0)|39|52|(0)(0))(2:56|57))) */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f9, code lost:
    
        if (r12.B() == false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fb, code lost:
    
        r11 = kotlin.Result.INSTANCE;
        r12.resumeWith(kotlin.Result.m311constructorimpl(kotlin.ResultKt.createFailure(r0)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x010b, code lost:
    
        if ((r0 instanceof java.util.concurrent.CancellationException) == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010d, code lost:
    
        r11 = r12.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0113, code lost:
    
        if ((r11 instanceof kotlinx.coroutines.d0) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x011b, code lost:
    
        kotlinx.coroutines.t0.a(r12.getContext(), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd A[Catch: all -> 0x00f4, TryCatch #0 {all -> 0x00f4, blocks: (B:36:0x00d9, B:38:0x00dd, B:39:0x00e7), top: B:58:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0132  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x012b -> B:12:0x0073). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.b0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
