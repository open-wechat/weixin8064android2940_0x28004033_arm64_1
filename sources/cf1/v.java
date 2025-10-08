package cf1;

import android.content.Context;
import android.os.Bundle;
import gf5.vc0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes9.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f23364d;

    /* renamed from: e, reason: collision with root package name */
    public int f23365e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a0 f23366f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vc0 f23367g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Boolean f23368h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ vj.a f23369i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ Context f23370m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ Bundle f23371n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.a f23372o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(a0 a0Var, vc0 vc0Var, Boolean bool, vj.a aVar, Context context, Bundle bundle, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f23366f = a0Var;
        this.f23367g = vc0Var;
        this.f23368h = bool;
        this.f23369i = aVar;
        this.f23370m = context;
        this.f23371n = bundle;
        this.f23372o = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f23366f, this.f23367g, this.f23368h, this.f23369i, this.f23370m, this.f23371n, this.f23372o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cf1.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
