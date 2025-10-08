package cb1;

import android.widget.LinearLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f21620d;

    /* renamed from: e, reason: collision with root package name */
    public Object f21621e;

    /* renamed from: f, reason: collision with root package name */
    public Object f21622f;

    /* renamed from: g, reason: collision with root package name */
    public int f21623g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ q1 f21624h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r1 f21625i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f21626m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(q1 q1Var, r1 r1Var, LinearLayout linearLayout, Continuation continuation) {
        super(2, continuation);
        this.f21624h = q1Var;
        this.f21625i = r1Var;
        this.f21626m = linearLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f21624h, this.f21625i, this.f21626m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0111 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.m1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
