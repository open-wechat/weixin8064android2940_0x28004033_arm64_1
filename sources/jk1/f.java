package jk1;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public Object f280500d;

    /* renamed from: e, reason: collision with root package name */
    public Object f280501e;

    /* renamed from: f, reason: collision with root package name */
    public int f280502f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb3.c f280503g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g f280504h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f280505i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(qb3.c cVar, g gVar, h2 h2Var, Continuation continuation) {
        super(2, continuation);
        this.f280503g = cVar;
        this.f280504h = gVar;
        this.f280505i = h2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f280503g, this.f280504h, this.f280505i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d3 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jk1.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
