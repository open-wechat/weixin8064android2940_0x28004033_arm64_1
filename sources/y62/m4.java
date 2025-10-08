package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431237d;

    /* renamed from: e, reason: collision with root package name */
    public int f431238e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n4 f431239f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f431240g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(n4 n4Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f431239f = n4Var;
        this.f431240g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m4(this.f431239f, this.f431240g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0121 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0119 -> B:27:0x011d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x011c -> B:27:0x011d). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.m4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
