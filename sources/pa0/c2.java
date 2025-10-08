package pa0;

import gf5.vz;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class c2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f325927d;

    /* renamed from: e, reason: collision with root package name */
    public int f325928e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f325929f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f2 f325930g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ vz f325931h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x74.e f325932i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(f2 f2Var, vz vzVar, x74.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f325930g = f2Var;
        this.f325931h = vzVar;
        this.f325932i = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c2 c2Var = new c2(this.f325930g, this.f325931h, this.f325932i, continuation);
        c2Var.f325929f = obj;
        return c2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a6  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pa0.c2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
