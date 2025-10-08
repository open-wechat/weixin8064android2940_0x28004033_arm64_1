package ho0;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes6.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f263488d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f263489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ do0.d f263490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ko0.t f263491g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, do0.d dVar, ko0.t tVar, Continuation continuation) {
        super(2, continuation);
        this.f263489e = bVar;
        this.f263490f = dVar;
        this.f263491g = tVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f263489e, this.f263490f, this.f263491g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ho0.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
