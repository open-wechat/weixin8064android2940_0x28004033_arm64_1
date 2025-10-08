package i72;

import java.util.HashMap;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class l0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f267823d;

    /* renamed from: e, reason: collision with root package name */
    public int f267824e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f267825f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ HashMap f267826g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(r0 r0Var, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.f267825f = r0Var;
        this.f267826g = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l0(this.f267825f, this.f267826g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00f2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: i72.l0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
