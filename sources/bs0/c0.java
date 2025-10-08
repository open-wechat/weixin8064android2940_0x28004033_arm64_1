package bs0;

import com.tencent.mm.mj_template.sns.compose.widget.l5;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f17595d;

    /* renamed from: e, reason: collision with root package name */
    public int f17596e;

    /* renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f17597f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f17598g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, Continuation continuation) {
        super(2, continuation);
        this.f17598g = d0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c0 c0Var = new c0(this.f17598g, continuation);
        c0Var.f17597f = obj;
        return c0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((l5) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0109  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 308
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bs0.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
