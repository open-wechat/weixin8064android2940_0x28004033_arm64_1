package v64;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f379469d;

    /* renamed from: e */
    public Object f379470e;

    /* renamed from: f */
    public int f379471f;

    /* renamed from: g */
    public final /* synthetic */ n f379472g;

    /* renamed from: h */
    public final /* synthetic */ di5.a f379473h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(n nVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f379472g = nVar;
        this.f379473h = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f379472g, this.f379473h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x009a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v64.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
