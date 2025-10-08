package cf1;

import gf5.nb0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f23387d;

    /* renamed from: e, reason: collision with root package name */
    public int f23388e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f23389f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f23390g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ nb0 f23391h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, String str, nb0 nb0Var, Continuation continuation) {
        super(2, continuation);
        this.f23389f = a0Var;
        this.f23390g = str;
        this.f23391h = nb0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f23389f, this.f23390g, this.f23391h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c8 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 201
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cf1.x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
