package fj4;

import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.h0;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.sz2;

/* loaded from: classes6.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f229855d;

    /* renamed from: e */
    public Object f229856e;

    /* renamed from: f */
    public int f229857f;

    /* renamed from: g */
    public final /* synthetic */ sz2 f229858g;

    /* renamed from: h */
    public final /* synthetic */ p f229859h;

    /* renamed from: i */
    public final /* synthetic */ String f229860i;

    /* renamed from: m */
    public final /* synthetic */ h0 f229861m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(sz2 sz2Var, p pVar, String str, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f229858g = sz2Var;
        this.f229859h = pVar;
        this.f229860i = str;
        this.f229861m = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f229858g, this.f229859h, this.f229860i, this.f229861m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: fj4.o.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
