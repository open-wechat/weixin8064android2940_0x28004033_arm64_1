package f74;

import android.content.Context;
import gf5.vc0;
import java.util.List;
import kotlin.coroutines.Continuation;
import vj.z9;

/* loaded from: classes9.dex */
public final class g6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226699d;

    /* renamed from: e, reason: collision with root package name */
    public int f226700e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226701f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vc0 f226702g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z9 f226703h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f226704i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f226705m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ di5.p f226706n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(u7 u7Var, vc0 vc0Var, z9 z9Var, List list, Context context, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f226701f = u7Var;
        this.f226702g = vc0Var;
        this.f226703h = z9Var;
        this.f226704i = list;
        this.f226705m = context;
        this.f226706n = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g6(this.f226701f, this.f226702g, this.f226703h, this.f226704i, this.f226705m, this.f226706n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x010d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x010e A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.g6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
