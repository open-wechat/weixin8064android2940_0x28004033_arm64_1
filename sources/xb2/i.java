package xb2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f422182d;

    /* renamed from: e, reason: collision with root package name */
    public int f422183e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p f422184f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f422185g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p pVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f422184f = pVar;
        this.f422185g = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f422184f, this.f422185g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x01bc  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xb2.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
