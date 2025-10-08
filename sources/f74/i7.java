package f74;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class i7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226756d;

    /* renamed from: e, reason: collision with root package name */
    public int f226757e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226758f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f226759g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Integer f226760h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f226761i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f226762m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(u7 u7Var, int i16, Integer num, String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f226758f = u7Var;
        this.f226759g = i16;
        this.f226760h = num;
        this.f226761i = str;
        this.f226762m = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i7(this.f226758f, this.f226759g, this.f226760h, this.f226761i, this.f226762m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 194
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.i7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
