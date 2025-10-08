package u70;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370534d;

    /* renamed from: e, reason: collision with root package name */
    public Object f370535e;

    /* renamed from: f, reason: collision with root package name */
    public int f370536f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k2 f370537g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f370538h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f370539i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f370540m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.l f370541n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(k2 k2Var, String str, di5.a aVar, List list, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f370537g = k2Var;
        this.f370538h = str;
        this.f370539i = aVar;
        this.f370540m = list;
        this.f370541n = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f370537g, this.f370538h, this.f370539i, this.f370540m, this.f370541n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0126 A[PHI: r10
  0x0126: PHI (r10v2 int) = (r10v1 int), (r10v3 int), (r10v3 int), (r10v3 int) binds: [B:49:0x0128, B:34:0x00c2, B:44:0x0111, B:46:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x013b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u70.m1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
