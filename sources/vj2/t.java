package vj2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f383458d;

    /* renamed from: e */
    public /* synthetic */ Object f383459e;

    /* renamed from: f */
    public final /* synthetic */ int f383460f;

    /* renamed from: g */
    public final /* synthetic */ int f383461g;

    /* renamed from: h */
    public final /* synthetic */ boolean f383462h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, int i17, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f383460f = i16;
        this.f383461g = i17;
        this.f383462h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t tVar = new t(this.f383460f, this.f383461g, this.f383462h, continuation);
        tVar.f383459e = obj;
        return tVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00e1  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj2.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
