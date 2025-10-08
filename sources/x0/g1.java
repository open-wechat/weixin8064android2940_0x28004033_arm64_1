package x0;

import j1.d5;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f418726d;

    /* renamed from: e, reason: collision with root package name */
    public Object f418727e;

    /* renamed from: f, reason: collision with root package name */
    public int f418728f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f418729g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ zk5.w f418730h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e2 f418731i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d5 f418732m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(zk5.w wVar, e2 e2Var, d5 d5Var, Continuation continuation) {
        super(2, continuation);
        this.f418730h = wVar;
        this.f418731i = e2Var;
        this.f418732m = d5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g1 g1Var = new g1(this.f418730h, this.f418731i, this.f418732m, continuation);
        g1Var.f418729g = obj;
        return g1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:35|13|59|36|(2:41|(2:43|(1:45)))(2:38|(1:40))|20|(2:51|52)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d7 A[Catch: CancellationException -> 0x00fc, TryCatch #2 {CancellationException -> 0x00fc, blocks: (B:36:0x00c9, B:38:0x00d7, B:41:0x00e7, B:43:0x00eb), top: B:59:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7 A[Catch: CancellationException -> 0x00fc, TryCatch #2 {CancellationException -> 0x00fc, blocks: (B:36:0x00c9, B:38:0x00d7, B:41:0x00e7, B:43:0x00eb), top: B:59:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0111 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0117  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x00e4 -> B:20:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00e9 -> B:20:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f6 -> B:20:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x010f -> B:20:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0112 -> B:20:0x0063). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: x0.g1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
