package c94;

import gf5.uu;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import u01.g0;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f21072d;

    /* renamed from: e, reason: collision with root package name */
    public Object f21073e;

    /* renamed from: f, reason: collision with root package name */
    public int f21074f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f21075g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ uu f21076h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f21077i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f21078m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Class f21079n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Integer f21080o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ di5.p f21081p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ g0 f21082q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, uu uuVar, Map map, boolean z16, Class cls, Integer num, di5.p pVar, g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f21075g = qVar;
        this.f21076h = uuVar;
        this.f21077i = map;
        this.f21078m = z16;
        this.f21079n = cls;
        this.f21080o = num;
        this.f21081p = pVar;
        this.f21082q = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f21075g, this.f21076h, this.f21077i, this.f21078m, this.f21079n, this.f21080o, this.f21081p, this.f21082q, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0116  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c94.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
