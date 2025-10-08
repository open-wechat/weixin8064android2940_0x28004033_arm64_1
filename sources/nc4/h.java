package nc4;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f309938d;

    /* renamed from: e */
    public Object f309939e;

    /* renamed from: f */
    public int f309940f;

    /* renamed from: g */
    public final /* synthetic */ j f309941g;

    /* renamed from: h */
    public final /* synthetic */ l53.d f309942h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(j jVar, l53.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f309941g = jVar;
        this.f309942h = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f309941g, this.f309942h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0188 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nc4.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
