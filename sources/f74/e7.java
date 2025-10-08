package f74;

import android.content.Context;
import android.os.Bundle;
import gf5.vc0;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class e7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f226666d;

    /* renamed from: e, reason: collision with root package name */
    public Object f226667e;

    /* renamed from: f, reason: collision with root package name */
    public Object f226668f;

    /* renamed from: g, reason: collision with root package name */
    public Object f226669g;

    /* renamed from: h, reason: collision with root package name */
    public Object f226670h;

    /* renamed from: i, reason: collision with root package name */
    public Object f226671i;

    /* renamed from: m, reason: collision with root package name */
    public int f226672m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ u7 f226673n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ vc0 f226674o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Bundle f226675p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f226676q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Context f226677r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ di5.a f226678s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7(u7 u7Var, vc0 vc0Var, Bundle bundle, kotlin.jvm.internal.h0 h0Var, Context context, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f226673n = u7Var;
        this.f226674o = vc0Var;
        this.f226675p = bundle;
        this.f226676q = h0Var;
        this.f226677r = context;
        this.f226678s = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e7(this.f226673n, this.f226674o, this.f226675p, this.f226676q, this.f226677r, this.f226678s, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 530
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.e7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
