package f74;

import android.content.Context;
import android.os.Bundle;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f226998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u7 f226999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f227000g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f227001h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ bd0.p1 f227002i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f227003m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f227004n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Long f227005o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(Bundle bundle, u7 u7Var, boolean z16, boolean z17, bd0.p1 p1Var, Context context, boolean z18, Long l16, Continuation continuation) {
        super(2, continuation);
        this.f226998e = bundle;
        this.f226999f = u7Var;
        this.f227000g = z16;
        this.f227001h = z17;
        this.f227002i = p1Var;
        this.f227003m = context;
        this.f227004n = z18;
        this.f227005o = l16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f226998e, this.f226999f, this.f227000g, this.f227001h, this.f227002i, this.f227003m, this.f227004n, this.f227005o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.t7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
