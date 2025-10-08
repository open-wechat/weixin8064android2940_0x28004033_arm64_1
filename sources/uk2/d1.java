package uk2;

import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f373637d;

    /* renamed from: e, reason: collision with root package name */
    public int f373638e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f373639f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f373640g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f373641h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Bundle f373642i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f373643m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(h1 h1Var, int i16, boolean z16, Bundle bundle, boolean z17, Continuation continuation) {
        super(2, continuation);
        this.f373639f = h1Var;
        this.f373640g = i16;
        this.f373641h = z16;
        this.f373642i = bundle;
        this.f373643m = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f373639f, this.f373640g, this.f373641h, this.f373642i, this.f373643m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x010c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.d1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
