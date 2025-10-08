package de2;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f210321d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f210322e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k4 f210323f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210324g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f210325h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ xd2.p f210326i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.l f210327m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(kotlin.jvm.internal.h0 h0Var, k4 k4Var, xd2.p pVar, boolean z16, xd2.p pVar2, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f210322e = h0Var;
        this.f210323f = k4Var;
        this.f210324g = pVar;
        this.f210325h = z16;
        this.f210326i = pVar2;
        this.f210327m = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a4 a4Var = new a4(this.f210322e, this.f210323f, this.f210324g, this.f210325h, this.f210326i, this.f210327m, continuation);
        a4Var.f210321d = obj;
        return a4Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        a4 a4Var = (a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: de2.a4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
